using System;
using System.Collections.Generic;
using System.Text.Json;

namespace ExhibitDay
{
    /// <summary>Base class for every error this library throws.</summary>
    public class ExhibitDayException : Exception
    {
        public ExhibitDayException(string message, Exception? innerException = null) : base(message, innerException) { }
    }

    /// <summary>
    /// The API could not be reached, or the answer did not arrive in time. After a change (create, update or delete),
    /// check the record before sending it again: the change may have been made.
    /// </summary>
    public class ExhibitDayConnectionException : ExhibitDayException
    {
        public ExhibitDayConnectionException(string message, Exception? innerException = null) : base(message, innerException) { }
    }

    /// <summary>The API answered with an error. Decide what to do from <see cref="ErrorCode"/>; message text can change.</summary>
    public class ApiException : ExhibitDayException
    {
        internal ApiException(ApiErrorDetails details) : base(details.Text)
        {
            StatusCode = details.StatusCode;
            ErrorCode = details.ErrorCode;
            Errors = details.Errors;
            ErrorParams = details.ErrorParams;
            RequestId = details.RequestId;
            RetryAfter = details.RetryAfter;
            Body = details.Body;
        }

        public int StatusCode { get; }
        public string? ErrorCode { get; }
        public IReadOnlyList<string> Errors { get; }
        public IReadOnlyList<string> ErrorParams { get; }
        /// <summary>Quote this when you contact support.</summary>
        public string? RequestId { get; }
        /// <summary>How long to wait before trying again, when the API says.</summary>
        public TimeSpan? RetryAfter { get; }
        /// <summary>The answer as it was received.</summary>
        public string Body { get; }
    }

    /// <summary>400: something in the request is missing, invalid or not allowed.</summary>
    public sealed class BadRequestException : ApiException { internal BadRequestException(ApiErrorDetails d) : base(d) { } }
    /// <summary>401: the API key is missing or not valid.</summary>
    public sealed class AuthenticationException : ApiException { internal AuthenticationException(ApiErrorDetails d) : base(d) { } }
    /// <summary>404: the record does not exist in this workspace.</summary>
    public sealed class NotFoundException : ApiException { internal NotFoundException(ApiErrorDetails d) : base(d) { } }
    /// <summary>409: the record changed, or an earlier request with the same idempotency key is unresolved.</summary>
    public sealed class ConflictException : ApiException { internal ConflictException(ApiErrorDetails d) : base(d) { } }
    /// <summary>429: too many calls. Wait for <see cref="ApiException.RetryAfter"/>.</summary>
    public sealed class RateLimitException : ApiException { internal RateLimitException(ApiErrorDetails d) : base(d) { } }
    /// <summary>5xx: something went wrong at ExhibitDay.</summary>
    public sealed class ServerException : ApiException { internal ServerException(ApiErrorDetails d) : base(d) { } }

    internal sealed class ApiErrorDetails
    {
        public int StatusCode;
        public string? ErrorCode;
        public string? Message;
        public string? RequestId;
        public TimeSpan? RetryAfter;
        public string Body = "";
        public List<string> Errors = new List<string>();
        public List<string> ErrorParams = new List<string>();

        public string Text
        {
            get
            {
                var code = ErrorCode == null ? "" : " " + ErrorCode;
                var id = RequestId == null ? "" : $" (request {RequestId})";
                return $"{StatusCode}{code}: {Message ?? $"The API answered with HTTP {StatusCode}."}{id}";
            }
        }

        public static ApiErrorDetails Read(int status, string body, string? requestId, TimeSpan? retryAfter)
        {
            var details = new ApiErrorDetails { StatusCode = status, Body = body, RequestId = requestId, RetryAfter = retryAfter };
            try
            {
                using var json = JsonDocument.Parse(body);
                if (json.RootElement.ValueKind == JsonValueKind.Object)
                {
                    details.ErrorCode = String(json.RootElement, "error_code");
                    details.Message = String(json.RootElement, "message");
                    details.RequestId ??= String(json.RootElement, "request_id");
                    details.Errors = Strings(json.RootElement, "errors");
                    details.ErrorParams = Strings(json.RootElement, "error_params");
                }
            }
            catch (JsonException) { /* Not JSON: Body keeps the text. */ }
            return details;
        }

        public ApiException ToException()
        {
            switch (StatusCode)
            {
                case 400: return new BadRequestException(this);
                case 401: return new AuthenticationException(this);
                case 404: return new NotFoundException(this);
                case 409: return new ConflictException(this);
                case 429: return new RateLimitException(this);
                default: return StatusCode >= 500 ? new ServerException(this) : new ApiException(this);
            }
        }

        private static string? String(JsonElement parent, string name) =>
            parent.TryGetProperty(name, out var value) && value.ValueKind == JsonValueKind.String && value.GetString() is { Length: > 0 } text ? text : null;

        private static List<string> Strings(JsonElement parent, string name)
        {
            var found = new List<string>();
            if (parent.TryGetProperty(name, out var list) && list.ValueKind == JsonValueKind.Array)
                foreach (var item in list.EnumerateArray())
                    if (item.ValueKind == JsonValueKind.String) found.Add(item.GetString()!);
            return found;
        }
    }
}
