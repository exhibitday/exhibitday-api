// A round trip against a test workspace: node test/live.mjs KEY_FILE BASE_URL
import assert from "node:assert/strict";
import { readFileSync } from "node:fs";
import { ExhibitDay, NotFoundError } from "../dist/index.js";

const [keyFile, baseUrl] = process.argv.slice(2);
const client = new ExhibitDay({ apiKey: readFileSync(keyFile, "utf8"), baseUrl });
const event = await client.events.create({ name: "SDK test (JavaScript) Café", start_date: "2027-05-10", end_date: "2027-05-12" });
try {
  const task = await client.tasks.create({ name: "Order carpet", event_id: event.id, due_date: "2027-05-01" });
  await client.tasks.update({ id: task.id, due_date: null });
  assert.ok(!(await client.tasks.get(task.id)).due_date);
  const gift = await client.events.giveaways.create({ event_id: event.id, name: "Pens", cost: 12.5 });
  assert.equal((await client.events.giveaways.get(gift.id)).cost?.amount, 12.5);
  const content = new TextEncoder().encode("hello");
  await client.events.attachments.upload({ event_id: event.id, description: "Plan", file: { filename: "Café plan.txt", content } });
  const [saved] = (await client.events.attachments.list(event.id)).list_data;
  const back = await client.events.attachments.download(saved.id);
  assert.equal(back.filename, "Café plan.txt");
  assert.deepEqual(back.content, content);
  const two = await client.tasks.attachments.upload({ task_id: task.id, file: ["one", "two"].map((n) => ({ filename: `${n}.txt`, content: new TextEncoder().encode(n) })) });
  assert.equal(two.list_data.length, 2);
  let read = 0;
  for await (const _ of client.events.listAll({ pageSize: 40 })) read++;
  assert.equal(read, (await client.events.list({ limit: 1 })).total_records);
} finally {
  await client.events.delete(event.id);
}
await assert.rejects(client.events.get(event.id), NotFoundError);
console.log("ok");
