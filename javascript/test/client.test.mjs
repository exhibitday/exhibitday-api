import assert from "node:assert/strict";
import { test } from "node:test";
import { inspect } from "node:util";
import { ConflictError, ExhibitDay, ExhibitDayConnectionError, ExhibitDayError, NotFoundError, RateLimitError } from "../dist/index.js";

const json = (status, body, headers = {}) => new Response(typeof body === "string" ? body : JSON.stringify(body), { status, headers });
const OK = { status_code: 200, status: "OK", message: "Done", errors: [] };

/** Answers each call with the next prepared answer and remembers what was asked. */
function server(...answers) {
  const calls = [];
  const fetch = async (url, init) => {
    calls.push({ url: new URL(url), ...init });
    const answer = answers.shift();
    if (answer instanceof Error) throw answer;
    return typeof answer === "function" ? answer(init) : answer;
  };
  return { calls, client: (options = {}) => new ExhibitDay({ apiKey: "test-key", fetch, ...options }) };
}

test("sends the key and reads a record", async () => {
  const s = server(json(200, { id: 5, name: "Expo" }));
  assert.equal((await s.client().events.get(5)).name, "Expo");
  assert.equal(s.calls[0].url.href, "https://api.exhibitday.com/v1/events/info?id=5");
  assert.equal(s.calls[0].headers.Authorization, "Bearer test-key");
  assert.equal(s.calls[0].redirect, "manual");
});

test("needs a key and never shows it", async () => {
  delete process.env.EXHIBITDAY_API_KEY;
  assert.throws(() => new ExhibitDay(), ExhibitDayError);
  process.env.EXHIBITDAY_API_KEY = " from-env ";
  const client = new ExhibitDay();
  assert.ok(!inspect(client, { depth: 9, showHidden: true }).includes("from-env"));
  assert.ok(!JSON.stringify(client).includes("from-env"));
  delete process.env.EXHIBITDAY_API_KEY;
});

test("undefined is left out and null is sent", async () => {
  const s = server(json(200, OK));
  await s.client().tasks.update({ id: 1, due_date: null, name: undefined });
  assert.deepEqual(JSON.parse(s.calls[0].body), { id: 1, due_date: null });
});

test("options, flags and lists in queries", async () => {
  const s = server(json(200, { list_data: [] }), json(200, { list_data: [] }));
  await s.client().events.listLites({ limit: 2, filter_by_event_name_contains_text: "a&b" });
  assert.equal(s.calls[0].url.search, "?filter_by_event_name_contains_text=a%26b&%24limit=2&%24return_event_lites=true");
  await s.client().events.staff.list({ filter_by_attendee_user_ids: ["a", "b"] });
  assert.equal(s.calls[1].url.searchParams.get("filter_by_attendee_user_ids"), '["a","b"]');
});

test("custom fields on assets", async () => {
  const s = server(json(200, OK));
  await s.client().assets.update({ id: 1, custom_fields: { 77: "Blue" } });
  assert.deepEqual(JSON.parse(s.calls[0].body), { id: 1, custom_77: "Blue" });
});

test("listAll reads every page and stops", async () => {
  const s = server(json(200, { has_more: true, list_data: [{ id: 1 }, { id: 2 }] }), json(200, { has_more: false, list_data: [{ id: 3 }] }), json(200, { has_more: true, list_data: [] }));
  const ids = [];
  for await (const task of s.client().tasks.listAll({ pageSize: 2 })) ids.push(task.id);
  assert.deepEqual(ids, [1, 2, 3]);
  assert.deepEqual(s.calls.map((c) => c.url.searchParams.get("$offset")), ["0", "2"]);
  for await (const _ of s.client().tasks.listAll()) assert.fail();
});

test("a create repeats with the same key", async () => {
  const s = server(json(503, {}), new TypeError("network"), json(200, { id: 9 }), json(200, { id: 9 }));
  assert.equal((await s.client().tasks.create({ name: "Carpet" })).id, 9);
  assert.equal(new Set(s.calls.map((c) => c.headers["Idempotency-Key"])).size, 1);
  await s.client().tasks.create({ name: "Carpet" }, { idempotencyKey: "mine" });
  assert.equal(s.calls[3].headers["Idempotency-Key"], "mine");
});

test("an unsafe change is never repeated after a failure", async () => {
  for (const answer of [json(500, {}), new TypeError("network")]) {
    const s = server(answer);
    await assert.rejects(s.client().tasks.update({ id: 1, name: "x" }), ExhibitDayError);
    assert.equal(s.calls.length, 1);
  }
});

test("a key in use is repeated, other conflicts are not", async () => {
  let s = server(json(409, { error_code: "idempotency_key_in_use" }), json(200, { id: 9 }));
  await s.client().tasks.create({ name: "Carpet" });
  s = server(json(409, { error_code: "record_changed" }));
  await assert.rejects(s.client().events.dates.update({ event_id: 1, date_type_id: 1 }), (e) => e instanceof ConflictError && e.errorCode === "record_changed");
  assert.equal(s.calls.length, 1);
});

test("a rate limit waits as told", async () => {
  let s = server(json(429, {}, { "Retry-After": "1" }), json(200, OK));
  const start = Date.now();
  await s.client().tasks.update({ id: 1, name: "x" });
  assert.ok(Date.now() - start >= 1000);
  s = server(json(429, {}, { "Retry-After": "3600" }));
  await assert.rejects(s.client().tasks.get(1), (e) => e instanceof RateLimitError && e.retryAfter === 3600);
  assert.equal(s.calls.length, 1);
});

test("error details, and an answer that is not JSON", async () => {
  let s = server(json(404, { message: "Task not found.", error_code: "not_found", errors: ["Task not found."] }, { "X-Request-Id": "abc" }));
  await assert.rejects(s.client().tasks.get(1), (e) => e instanceof NotFoundError && e.message === "404 not_found: Task not found. (request abc)" && e.name === "NotFoundError");
  s = server(json(500, "<html>"));
  await assert.rejects(s.client({ maxRetries: 0 }).tasks.get(1), (e) => e.statusCode === 500 && e.body === "<html>");
});

test("time limit and cancelling", async () => {
  const never = (init) => new Promise((_, reject) => init.signal.addEventListener("abort", () => reject(init.signal.reason)));
  await assert.rejects(server(never).client({ timeout: 50, maxRetries: 0 }).tasks.get(1), ExhibitDayConnectionError);
  const stop = new AbortController();
  setTimeout(() => stop.abort(), 50);
  await assert.rejects(server(never).client().tasks.get(1, {}, { signal: stop.signal }), { name: "AbortError" });
});

test("upload and download", async () => {
  const s = server(json(200, { id: 1 }), new Response("%PDF", { headers: { "Content-Disposition": "attachment; filename=\"x.pdf\"; filename*=UTF-8''..%2FCaf%C3%A9.pdf", "Content-Type": "application/pdf" } }));
  await s.client().events.attachments.upload({ event_id: 1, description: "Floor plan", file: { filename: "plan.pdf", content: new TextEncoder().encode("data") } });
  const form = s.calls[0].body;
  assert.equal(form.get("file").name, "plan.pdf");
  assert.equal(await form.get("file").text(), "data");
  assert.equal(form.get("description"), "Floor plan");
  assert.equal(s.calls[0].headers["Content-Type"], undefined);
  const file = await s.client().events.attachments.download(1);
  assert.equal(file.filename, "Café.pdf");
  assert.equal(new TextDecoder().decode(file.content), "%PDF");
});

test("several files in one call", async () => {
  const s = server(json(200, { list_data: [] }));
  const content = new Uint8Array([1]);
  await s.client().tasks.attachments.upload({ task_id: 1, file: [{ filename: "one.txt", content }, new File([content], "two.txt")] });
  assert.deepEqual(s.calls[0].body.getAll("file").map((f) => f.name), ["one.txt", "two.txt"]);
});
