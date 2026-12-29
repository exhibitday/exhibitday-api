import { ExhibitDayConnectionError, ExhibitDayError, errorFor } from "./errors.js";
import { VERSION } from "./version.js";

const MAX_WAIT_SECONDS = 60;

export interface ClientOptions {
  /** Your workspace's API key. Left out, it is read from the EXHIBITDAY_API_KEY environment variable. */
  apiKey?: string;
  /** Milliseconds to wait for each answer. Default: 60000. */
  timeout?: number;
  /** How many times to repeat a call that failed and is safe to repeat. Default: 2. */
  maxRetries?: number;
  /** Only for testing against another address. */
  baseUrl?: string;
  /** Your own fetch function, for example to use a proxy. */
  fetch?: typeof fetch;
}

export interface RequestOptions {
  /** Cancels the call. */
  signal?: AbortSignal;
}

export interface CreateOptions extends RequestOptions {
  /** Your own key for this create. Send the same one if you repeat the call later. Left out, the library makes one. */
  idempotencyKey?: string;
}

/** One page of results. */
export interface Page<T> {
  /** How many records are on this page. */
  records_found: number;
  /** How many records match in all, when the API says. */
  total_records?: number;
  /** Whether there are more records after this page. */
  has_more?: boolean;
  list_type?: string | null;
  list_data: T[];
}

/** A file to send: a File, or its name and contents. */
export type FileInput = File | { filename: string; content: Blob | Uint8Array | ArrayBuffer };

/** A file from ExhibitDay. */
export interface DownloadedFile {
  content: Uint8Array;
  filename: string | null;
  contentType: string | null;
}

export type Retry = "safe" | "safe_with_idempotency_key" | "not_safe";

export interface Call {
  retry: Retry;
  query?: object;
  body?: object;
  form?: object;
  binary?: boolean;
  options?: CreateOptions;
}

/** How a value is written in a query string or a form. */
function text(value: unknown): string {
  if (value === null) return "";
  return typeof value === "object" ? JSON.stringify(value) : String(value);
}

function given(values: object | undefined): [string, unknown][] {
  return Object.entries(values ?? {}).filter(([, value]) => value !== undefined);
}

function toFormData(values: object): FormData {
  const form = new FormData();
  for (const [name, value] of given(values)) {
    if (name !== "file") {
      form.append(name, text(value));
      continue;
    }
    for (const file of (Array.isArray(value) ? value : [value]) as FileInput[]) {
      if (file instanceof Blob) {
        form.append(name, file, file.name || "file");
      } else {
        form.append(name, file.content instanceof Blob ? file.content : new Blob([file.content as BlobPart]), file.filename);
      }
    }
  }
  return form;
}

function fileName(header: string | null): string | null {
  if (!header) return null;
  let name: string | undefined;
  const encoded = /filename\*\s*=\s*UTF-8''([^;]+)/i.exec(header);
  if (encoded) {
    try { name = decodeURIComponent(encoded[1]!); } catch { /* fall back to the plain name */ }
  }
  if (name === undefined) {
    const plain = /filename\s*=\s*(?:"((?:[^"\\]|\\.)*)"|([^;]+))/i.exec(header);
    name = plain?.[1]?.replace(/\\(.)/g, "$1") ?? plain?.[2];
  }
  return name?.trim().split(/[/\\]/).pop() || null;
}

/** Sends requests: adds the key, waits when asked to, and retries only what is safe to repeat. */
export class Transport {
  readonly #key: string;
  readonly #baseUrl: string;
  readonly #timeout: number;
  readonly #maxRetries: number;
  readonly #fetch: typeof fetch;

  constructor(options: ClientOptions) {
    const environment = (globalThis as { process?: { env?: Record<string, string | undefined> } }).process?.env;
    const key = (options.apiKey ?? environment?.EXHIBITDAY_API_KEY ?? "").trim();
    if (!key) throw new ExhibitDayError("Pass apiKey, or set the EXHIBITDAY_API_KEY environment variable.");
    this.#key = key;
    this.#baseUrl = (options.baseUrl ?? "https://api.exhibitday.com").replace(/\/+$/, "");
    this.#timeout = options.timeout ?? 60_000;
    this.#maxRetries = options.maxRetries ?? 2;
    this.#fetch = options.fetch ?? ((input, init) => fetch(input, init));
  }

  async request<T>(method: string, path: string, call: Call): Promise<T> {
    const query = new URLSearchParams(given(call.query).map(([name, value]) => [name, text(value)]));
    const url = `${this.#baseUrl}${path}${query.size ? `?${query}` : ""}`;
    const headers: Record<string, string> = {
      Authorization: `Bearer ${this.#key}`,
      "User-Agent": `exhibitday-js/${VERSION}`,
      Accept: call.binary ? "*/*" : "application/json",
    };
    // The key is chosen once, so every retry of this call repeats the same request.
    if (call.retry === "safe_with_idempotency_key") {
      headers["Idempotency-Key"] = call.options?.idempotencyKey || crypto.randomUUID();
    }
    let body: string | FormData | undefined;
    if (call.body) {
      body = JSON.stringify(call.body);
      headers["Content-Type"] = "application/json";
    } else if (call.form) {
      body = toFormData(call.form);
    }
    const signal = call.options?.signal;
    const repeatable = call.retry !== "not_safe";

    for (let attempt = 0; ; attempt++) {
      signal?.throwIfAborted();
      const timeout = AbortSignal.timeout(this.#timeout);
      let response: Response;
      let content: Uint8Array;
      try {
        response = await this.#fetch(url, {
          method, headers, body, redirect: "manual", signal: signal ? AbortSignal.any([signal, timeout]) : timeout,
        });
        content = new Uint8Array(await response.arrayBuffer());
      } catch (error) {
        signal?.throwIfAborted();
        if (repeatable && attempt < this.#maxRetries) {
          await wait(attempt, null, signal);
          continue;
        }
        throw new ExhibitDayConnectionError(`No answer from ExhibitDay for ${method} ${path}.`, { cause: error });
      }
      if (response.ok) {
        if (call.binary) {
          return {
            content,
            filename: fileName(response.headers.get("Content-Disposition")),
            contentType: response.headers.get("Content-Type"),
          } as T;
        }
        try {
          return JSON.parse(new TextDecoder().decode(content)) as T;
        } catch (error) {
          throw new ExhibitDayError("The API sent an answer that is not valid JSON.", { cause: error });
        }
      }
      const raw = new TextDecoder().decode(content);
      let details: unknown = raw;
      try { details = JSON.parse(raw); } catch { /* keep the text */ }
      const header = response.headers.get("Retry-After");
      const seconds = header !== null && header.trim() !== "" && Number.isFinite(Number(header)) ? Math.max(0, Number(header)) : null;
      if (attempt < this.#maxRetries && mayRetry(response.status, details, repeatable) && (seconds ?? 0) <= MAX_WAIT_SECONDS) {
        await wait(attempt, seconds, signal);
        continue;
      }
      throw errorFor(response.status, details, response.headers.get("X-Request-Id"), seconds);
    }
  }
}

function mayRetry(status: number, details: unknown, repeatable: boolean): boolean {
  if (status === 429) return true; // Refused before any work was done.
  if (!repeatable) return false;
  if (status === 409) return (details as { error_code?: string } | null)?.error_code === "idempotency_key_in_use";
  return [500, 502, 503, 504].includes(status);
}

function wait(attempt: number, retryAfter: number | null, signal?: AbortSignal): Promise<void> {
  const backoff = Math.min(8, 0.5 * 2 ** attempt) * (0.5 + Math.random() / 2);
  return new Promise((resolve, reject) => {
    const stop = () => { clearTimeout(timer); reject(signal!.reason); };
    const timer = setTimeout(() => { signal?.removeEventListener("abort", stop); resolve(); }, ((retryAfter ?? 0) + backoff) * 1000);
    signal?.addEventListener("abort", stop, { once: true });
  });
}

/** Read page after page until the API says there are no more. */
export async function* pages<T>(fetchPage: (offset: number) => Promise<Page<T>>): AsyncGenerator<T, void, undefined> {
  let offset = 0;
  while (true) {
    const page = await fetchPage(offset);
    const records = page.list_data ?? [];
    yield* records;
    if (!page.has_more || records.length === 0) return;
    offset += records.length;
  }
}
