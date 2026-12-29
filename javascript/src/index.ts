import { Transport, type ClientOptions } from "./core.js";
import { RootResource } from "./resources.js";

/**
 * The ExhibitDay API client.
 *
 * Use it on a server or in a script, never in a web page: anyone with the key can read and change your workspace's data.
 */
export class ExhibitDay extends RootResource {
  constructor(options: ClientOptions = {}) {
    super(new Transport(options));
  }
}

export default ExhibitDay;
export type { ClientOptions, CreateOptions, DownloadedFile, FileInput, Page, RequestOptions } from "./core.js";
export * from "./errors.js";
export type * from "./types.js";
export type * from "./params.js";
export { VERSION } from "./version.js";
