using System;
using System.Collections.Generic;
using System.Globalization;
using System.IO;
using System.Linq;
using System.Net.Http;
using System.Net.Http.Headers;
using System.Runtime.CompilerServices;
using System.Text;
using System.Text.Json;
using System.Threading;
using System.Threading.Tasks;

namespace ExhibitDay
{
    internal enum Retry { Safe, WithIdempotencyKey, NotSafe }

    internal sealed class Call
    {
        public Call(string method, string path, Retry retry)
        {
            Method = method;
            Path = path;
            Retry = retry;
        }

        public string Method { get; }
        public string Path { get; }
        public Retry Retry { get; }
        public Dictionary<string, object?>? Query { get; set; }
        public Dictionary<string, object?>? Body { get; set; }
        public Dictionary<string, object?>? Form { get; set; }
        public string? IdempotencyKey { get; set; }
    }

    /// <summary>Sends requests: adds the key, waits when asked to, and retries only what is safe to repeat.</summary>
    internal sealed class Transport : IDisposable
    {
        private static readonly TimeSpan MaxWait = TimeSpan.FromSeconds(60);
        private static readonly string UserAgent = "exhibitday-dotnet/" + typeof(Transport).Assembly.GetName().Version!.ToString(3);
        private static readonly Encoding Latin1 = Encoding.GetEncoding("iso-8859-1");
        private static readonly Random Jitter = new Random();

        private readonly string key;
        private readonly string baseUrl;
        private readonly TimeSpan timeout;
        private readonly int maxRetries;
        private readonly HttpClient http;
        private readonly bool ownsHttp;

        public Transport(ExhibitDayOptions options)
        {
            key = (options.ApiKey ?? Environment.GetEnvironmentVariable("EXHIBITDAY_API_KEY") ?? "").Trim();
            if (key.Length == 0) throw new ExhibitDayException("Pass an API key, or set the EXHIBITDAY_API_KEY environment variable.");
            baseUrl = options.BaseUrl.TrimEnd('/');
            timeout = options.Timeout;
            maxRetries = options.MaxRetries;
            ownsHttp = options.HttpClient == null;
            http = options.HttpClient ?? CreateHttpClient();
        }

        private static HttpClient CreateHttpClient()
        {
#if NET6_0_OR_GREATER
            var handler = new SocketsHttpHandler { AllowAutoRedirect = false, PooledConnectionLifetime = TimeSpan.FromMinutes(5) };
#else
            var handler = new HttpClientHandler { AllowAutoRedirect = false };
#endif
            return new HttpClient(handler) { Timeout = System.Threading.Timeout.InfiniteTimeSpan };
        }

        public void Dispose()
        {
            if (ownsHttp) http.Dispose();
        }

        public async Task<T> SendAsync<T>(Call call, CancellationToken cancellationToken)
        {
            var answer = await SendAsync(call, "application/json", cancellationToken).ConfigureAwait(false);
            try
            {
                return JsonSerializer.Deserialize<T>(answer.Content, Wire.Json) ?? throw new JsonException("The answer is empty.");
            }
            catch (JsonException error)
            {
                throw new ExhibitDayException($"The answer to {call.Method} {call.Path} could not be read: {error.Message}", error);
            }
        }

        public Task<DownloadedFile> DownloadAsync(Call call, CancellationToken cancellationToken) => SendAsync(call, "*/*", cancellationToken);

        /// <summary>Reads page after page until the API says there are no more.</summary>
        public async IAsyncEnumerable<T> PagesAsync<T>(Func<Dictionary<string, object?>, Call> call, Dictionary<string, object?> query, int pageSize,
            [EnumeratorCancellation] CancellationToken cancellationToken)
        {
            var offset = 0;
            while (true)
            {
                var values = new Dictionary<string, object?>(query) { ["$limit"] = pageSize, ["$offset"] = offset };
                var page = await SendAsync<Page<T>>(call(values), cancellationToken).ConfigureAwait(false);
                var records = page.ListData ?? new List<T>();
                foreach (var record in records) yield return record;
                if (page.HasMore != true || records.Count == 0) yield break;
                offset += records.Count;
            }
        }

        private async Task<DownloadedFile> SendAsync(Call call, string accept, CancellationToken cancellationToken)
        {
            var url = baseUrl + call.Path;
            if (call.Query is { Count: > 0 })
                url += "?" + string.Join("&", call.Query.Select(p => Uri.EscapeDataString(p.Key) + "=" + Uri.EscapeDataString(Wire.Text(p.Value))));
            // The key is chosen once, so every retry of this call repeats the same request.
            var idempotencyKey = call.Retry != Retry.WithIdempotencyKey ? null
                : string.IsNullOrEmpty(call.IdempotencyKey) ? Guid.NewGuid().ToString() : call.IdempotencyKey;
            var json = call.Body == null ? null : JsonSerializer.SerializeToUtf8Bytes(call.Body, Wire.Json);
            var repeatable = call.Retry != Retry.NotSafe;

            for (var attempt = 0; ; attempt++)
            {
                ApiErrorDetails details;
                using (var request = new HttpRequestMessage(new HttpMethod(call.Method), url))
                using (var limit = CancellationTokenSource.CreateLinkedTokenSource(cancellationToken))
                {
                    request.Headers.Authorization = new AuthenticationHeaderValue("Bearer", key);
                    request.Headers.TryAddWithoutValidation("User-Agent", UserAgent);
                    request.Headers.Accept.ParseAdd(accept);
                    if (idempotencyKey != null) request.Headers.Add("Idempotency-Key", idempotencyKey);
                    request.Content = json != null ? JsonContent(json) : call.Form != null ? FormContent(call.Form) : null;
                    limit.CancelAfter(timeout);
                    try
                    {
                        using var response = await http.SendAsync(request, HttpCompletionOption.ResponseHeadersRead, limit.Token).ConfigureAwait(false);
                        var content = await ReadAsync(response, limit.Token).ConfigureAwait(false);
                        if (response.IsSuccessStatusCode)
                            return new DownloadedFile(content, FileName(response.Content.Headers.ContentDisposition), response.Content.Headers.ContentType?.ToString());
                        var requestId = response.Headers.TryGetValues("X-Request-Id", out var ids) ? ids.FirstOrDefault() : null;
                        details = ApiErrorDetails.Read((int)response.StatusCode, Encoding.UTF8.GetString(content), requestId, response.Headers.RetryAfter?.Delta);
                    }
                    catch (Exception error) when (error is HttpRequestException || error is IOException || error is OperationCanceledException)
                    {
                        cancellationToken.ThrowIfCancellationRequested();
                        if (!repeatable || attempt >= maxRetries)
                            throw new ExhibitDayConnectionException($"No answer from ExhibitDay for {call.Method} {call.Path}.", error);
                        details = new ApiErrorDetails();
                    }
                }
                if (details.StatusCode != 0 && (attempt >= maxRetries || !MayRetry(details, repeatable) || details.RetryAfter > MaxWait))
                    throw details.ToException();
                await Task.Delay((details.RetryAfter ?? TimeSpan.Zero) + Backoff(attempt), cancellationToken).ConfigureAwait(false);
            }
        }

        private static bool MayRetry(ApiErrorDetails details, bool repeatable)
        {
            if (details.StatusCode == 429) return true; // Refused before any work was done.
            if (!repeatable) return false;
            if (details.StatusCode == 409) return details.ErrorCode == "idempotency_key_in_use";
            return details.StatusCode == 500 || details.StatusCode == 502 || details.StatusCode == 503 || details.StatusCode == 504;
        }

        private static TimeSpan Backoff(int attempt)
        {
            double part;
            lock (Jitter) part = Jitter.NextDouble();
            return TimeSpan.FromSeconds(Math.Min(8, 0.5 * Math.Pow(2, attempt)) * (0.5 + part / 2));
        }

        private static async Task<byte[]> ReadAsync(HttpResponseMessage response, CancellationToken cancellationToken)
        {
#if NET6_0_OR_GREATER
            return await response.Content.ReadAsByteArrayAsync(cancellationToken).ConfigureAwait(false);
#else
            using var stream = await response.Content.ReadAsStreamAsync().ConfigureAwait(false);
            using var memory = new MemoryStream();
            // Older stream types ignore the token while they wait, so closing the answer is what stops a stalled read.
            using (cancellationToken.Register(response.Dispose))
            {
                try
                {
                    await stream.CopyToAsync(memory, 81920, cancellationToken).ConfigureAwait(false);
                }
                catch (Exception) when (cancellationToken.IsCancellationRequested)
                {
                    throw new OperationCanceledException(cancellationToken);
                }
            }
            return memory.ToArray();
#endif
        }

        private static HttpContent JsonContent(byte[] json)
        {
            var content = new ByteArrayContent(json);
            content.Headers.ContentType = new MediaTypeHeaderValue("application/json") { CharSet = "utf-8" };
            return content;
        }

        private static HttpContent FormContent(Dictionary<string, object?> values)
        {
            var form = new MultipartFormDataContent();
            foreach (var pair in values)
            {
                if (pair.Value is IEnumerable<FileUpload> files)
                    foreach (var file in files) form.Add(Part(pair.Key, file));
                else
                    form.Add(Part(pair.Key, pair.Value));
            }
            return form;
        }

        private static HttpContent Part(string name, object? value)
        {
            var file = value as FileUpload;
            var part = new ByteArrayContent(file?.Content ?? Encoding.UTF8.GetBytes(Wire.Text(value)));
            if (file != null) part.Headers.ContentType = new MediaTypeHeaderValue("application/octet-stream");
            // Written by hand because .NET encodes accented file names in a way that servers do not read.
            part.Headers.TryAddWithoutValidation("Content-Disposition",
                $"form-data; name={Quote(name)}" + (file == null ? "" : $"; filename={Quote(file.FileName)}"));
            return part;
        }

        /// <summary>
        /// Quotes a name the way browsers do. Part headers are written one byte per character (Latin-1), so each UTF-8 byte
        /// is passed on as one character and the name arrives as UTF-8.
        /// </summary>
        private static string Quote(string text)
        {
            var safe = text.Replace("\"", "%22").Replace("\r", "%0D").Replace("\n", "%0A");
            return "\"" + Latin1.GetString(Encoding.UTF8.GetBytes(safe)) + "\"";
        }

        private static string? FileName(ContentDispositionHeaderValue? header)
        {
            var name = header?.FileNameStar ?? header?.FileName?.Trim('"');
            name = name?.Split('/', '\\').Last().Trim();
            return string.IsNullOrEmpty(name) ? null : name;
        }
    }
}
