/** Base class for every error this library throws. */
export class ExhibitDayError extends Error {
  constructor(message: string, options?: ErrorOptions) {
    super(message, options);
    this.name = new.target.name;
  }
}

/**
 * The API could not be reached, or the answer did not arrive in time.
 * After a change (create, update or delete), check the record before sending it again: the change may have been made.
 */
export class ExhibitDayConnectionError extends ExhibitDayError {}

/** The API answered with an error. Decide what to do from `errorCode`; message text can change. */
export class APIError extends ExhibitDayError {
  readonly statusCode: number;
  readonly errorCode: string | null;
  readonly errors: string[];
  readonly errorParams: string[];
  readonly requestId: string | null;
  /** Seconds to wait before trying again, when the API says. */
  readonly retryAfter: number | null;
  readonly body: unknown;

  constructor(statusCode: number, body: unknown, requestId: string | null, retryAfter: number | null) {
    const details = (body && typeof body === "object" ? body : {}) as Record<string, any>;
    const code = details.error_code ?? null;
    const id = requestId ?? details.request_id ?? null;
    const message = details.message || `The API answered with HTTP ${statusCode}.`;
    super(`${statusCode}${code ? ` ${code}` : ""}: ${message}${id ? ` (request ${id})` : ""}`);
    this.statusCode = statusCode;
    this.errorCode = code;
    this.errors = details.errors ?? [];
    this.errorParams = details.error_params ?? [];
    this.requestId = id;
    this.retryAfter = retryAfter;
    this.body = body;
  }
}

/** 400: something in the request is missing, invalid or not allowed. */
export class BadRequestError extends APIError {}
/** 401: the API key is missing or not valid. */
export class AuthenticationError extends APIError {}
/** 404: the record does not exist in this workspace. */
export class NotFoundError extends APIError {}
/** 409: the record changed, or an earlier request with the same idempotency key is unresolved. */
export class ConflictError extends APIError {}
/** 429: too many calls. `retryAfter` is the number of seconds to wait. */
export class RateLimitError extends APIError {}
/** 5xx: something went wrong at ExhibitDay. */
export class ServerError extends APIError {}

export function errorFor(status: number, body: unknown, requestId: string | null, retryAfter: number | null): APIError {
  const kinds: Record<number, typeof APIError> = {
    400: BadRequestError, 401: AuthenticationError, 404: NotFoundError, 409: ConflictError, 429: RateLimitError,
  };
  const Kind = kinds[status] ?? (status >= 500 ? ServerError : APIError);
  return new Kind(status, body, requestId, retryAfter);
}
