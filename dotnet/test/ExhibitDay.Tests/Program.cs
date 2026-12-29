using System;
using System.Collections.Generic;
using System.Linq;
using System.Net;
using System.Net.Http;
using System.Text;
using System.Threading;
using System.Threading.Tasks;
using ExhibitDay;

// Small test program with no test framework, so it runs the same way on .NET and .NET Framework.
internal static class Program
{
    private static int failed;

    private static async Task<int> Main(string[] args)
    {
        if (args.Length > 0 && args[0] == "live") return await Live.RunAsync(args[1], args[2]);
        await Test("sends the key and reads a record", async () =>
        {
            var s = new Server(Json(200, "{\"id\":5,\"name\":\"Expo\",\"something_new\":1}"));
            var found = await s.Client().Events.GetAsync(5);
            Equal("Expo", found.Name);
            Equal(true, found.AdditionalProperties!.ContainsKey("something_new"));
            Equal("https://api.exhibitday.com/v1/events/info?id=5", s.Calls[0].Url);
            Equal("Bearer test-key", s.Calls[0].Authorization);
        });
        await Test("needs a key", () => Throws<ExhibitDayException>(() => { new ExhibitDayClient(" "); return Task.CompletedTask; }));
        await Test("left out and null are different", async () =>
        {
            var s = new Server(Json(200, "{}"));
            await s.Client().Tasks.UpdateAsync(new TasksUpdateRequest { Id = 1, DueDate = null, Name = "Carpet" });
            Equal("{\"id\":1,\"due_date\":null,\"name\":\"Carpet\"}", s.Calls[0].Body);
        });
        await Test("required values are checked first", async () =>
        {
            var s = new Server();
            await Throws<ArgumentException>(() => s.Client().Events.CreateAsync(new EventsCreateRequest { Name = "x" }));
            Equal(0, s.Calls.Count);
        });
        await Test("dates, costs, lists and custom fields", async () =>
        {
            var s = new Server(Json(200, "{}"), Json(200, "{}"), Json(200, "{}"), Json(200, "{\"list_data\":[]}"));
            await s.Client().Tasks.UpdateAsync(new TasksUpdateRequest { Id = 1, DueDate = new DateTime(2027, 5, 1), ContributorUserIds = new[] { "a", "b" } });
            Equal("{\"id\":1,\"due_date\":\"2027-05-01\",\"contributor_user_ids\":[\"a\",\"b\"]}", s.Calls[0].Body);
            await s.Client().Events.Giveaways.UpdateAsync(new EventsGiveawaysUpdateRequest { Id = 1, Cost = 12.5m });
            Equal("{\"id\":1,\"cost\":{\"amount\":12.5}}", s.Calls[1].Body);
            await s.Client().Assets.UpdateAsync(new AssetsUpdateRequest { Id = 1 }.SetCustomField(77, "Blue"));
            Equal("{\"id\":1,\"custom_77\":\"Blue\"}", s.Calls[2].Body);
            await s.Client().Events.Staff.ListAsync(new EventsStaffListRequest { FilterByAttendeeUserIds = new[] { "a", "b" }, Limit = 2 });
            Equal("?filter_by_attendee_user_ids=%5B%22a%22%2C%22b%22%5D&%24limit=2", new Uri(s.Calls[3].Url).Query);
        });
        await Test("reads every page and stops", async () =>
        {
            var s = new Server(Json(200, "{\"has_more\":true,\"list_data\":[{\"id\":1},{\"id\":2}]}"), Json(200, "{\"has_more\":false,\"list_data\":[{\"id\":3}]}"), Json(200, "{\"has_more\":true,\"list_data\":[]}"));
            var ids = new List<long>();
            await foreach (var task in s.Client().Tasks.ListAllAsync(pageSize: 2)) ids.Add(task.Id);
            Equal("1,2,3", string.Join(",", ids));
            Equal("?%24limit=2&%24offset=2", new Uri(s.Calls[1].Url).Query);
            await foreach (var task in s.Client().Tasks.ListAllAsync()) throw new Exception("There should be none.");
        });
        await Test("a create repeats with the same key", async () =>
        {
            var s = new Server(Json(503, "{}"), new HttpRequestException("network"), Json(200, "{\"id\":9}"), Json(200, "{\"id\":9}"));
            Equal(9L, (await s.Client().Tasks.CreateAsync(new TasksCreateRequest { Name = "Carpet" })).Id);
            Equal(1, s.Calls.Select(c => c.IdempotencyKey).Distinct().Count());
            await s.Client().Tasks.CreateAsync(new TasksCreateRequest { Name = "Carpet" }, "mine");
            Equal("mine", s.Calls[3].IdempotencyKey);
        });
        await Test("an unsafe change is never repeated after a failure", async () =>
        {
            foreach (var answer in new object[] { Json(500, "{}"), new HttpRequestException("network") })
            {
                var s = new Server(answer);
                await Throws<ExhibitDayException>(() => s.Client().Tasks.UpdateAsync(new TasksUpdateRequest { Id = 1 }));
                Equal(1, s.Calls.Count);
            }
        });
        await Test("a key in use is repeated, other conflicts are not", async () =>
        {
            var s = new Server(Json(409, "{\"error_code\":\"idempotency_key_in_use\"}"), Json(200, "{\"id\":9}"));
            await s.Client().Tasks.CreateAsync(new TasksCreateRequest { Name = "Carpet" });
            s = new Server(Json(409, "{\"error_code\":\"record_changed\"}"));
            var error = await Throws<ConflictException>(() => s.Client().Events.Dates.UpdateAsync(new EventsDatesUpdateRequest { EventId = 1, DateTypeId = 1 }));
            Equal("record_changed", error.ErrorCode);
            Equal(1, s.Calls.Count);
        });
        await Test("a rate limit waits as told", async () =>
        {
            var limited = Json(429, "{}");
            limited.Headers.Add("Retry-After", "1");
            var s = new Server(limited, Json(200, "{}"));
            var start = DateTime.UtcNow;
            await s.Client().Tasks.UpdateAsync(new TasksUpdateRequest { Id = 1 });
            Equal(true, DateTime.UtcNow - start >= TimeSpan.FromSeconds(1));
            var long_ = Json(429, "{}");
            long_.Headers.Add("Retry-After", "3600");
            s = new Server(long_);
            Equal(TimeSpan.FromHours(1), (await Throws<RateLimitException>(() => s.Client().Tasks.GetAsync(1))).RetryAfter);
            Equal(1, s.Calls.Count);
        });
        await Test("error details, and an answer that is not JSON", async () =>
        {
            var missing = Json(404, "{\"message\":\"Task not found.\",\"error_code\":\"not_found\"}");
            missing.Headers.Add("X-Request-Id", "abc");
            Equal("404 not_found: Task not found. (request abc)", (await Throws<NotFoundException>(() => new Server(missing).Client().Tasks.GetAsync(1))).Message);
            Equal("<html>", (await Throws<ServerException>(() => new Server(Json(500, "<html>")).Client(0).Tasks.GetAsync(1))).Body);
            await Throws<ExhibitDayException>(() => new Server(Json(200, "<html>")).Client(0).Tasks.GetAsync(1));
        });
        await Test("time limit and cancelling", async () =>
        {
            await Throws<ExhibitDayConnectionException>(() => new Server("never").Client(0, 50).Tasks.GetAsync(1));
            using var stop = new CancellationTokenSource(50);
            await Throws<OperationCanceledException>(() => new Server("never").Client().Tasks.GetAsync(1, cancellationToken: stop.Token));
        });
        await Test("upload and download", async () =>
        {
            var pdf = new HttpResponseMessage(HttpStatusCode.OK) { Content = new ByteArrayContent(Encoding.UTF8.GetBytes("%PDF")) };
            pdf.Content.Headers.TryAddWithoutValidation("Content-Disposition", "attachment; filename=\"x.pdf\"; filename*=UTF-8''..%2FCaf%C3%A9.pdf");
            var s = new Server(Json(200, "{}"), pdf);
            await s.Client().Events.Attachments.UploadAsync(new EventsAttachmentsUploadRequest { EventId = 1, Description = "Floor plan", File = new FileUpload("plan.pdf", Encoding.UTF8.GetBytes("data")) });
            Equal(true, s.Calls[0].Body.Contains("name=\"file\"; filename=\"plan.pdf\"") && s.Calls[0].Body.Contains("Floor plan"));
            var file = await s.Client().Events.Attachments.DownloadAsync(1);
            Equal("Caf\u00e9.pdf", file.FileName);
            Equal("%PDF", Encoding.UTF8.GetString(file.Content));
        });
        await Test("several files in one call", async () =>
        {
            var s = new Server(Json(200, "{\"list_data\":[]}"));
            await s.Client().Tasks.Attachments.UploadAsync(new TasksAttachmentsUploadRequest { TaskId = 1, File = new[] { new FileUpload("one.txt", new byte[] { 1 }), new FileUpload("two.txt", new byte[] { 2 }) } });
            Equal(true, s.Calls[0].Body.Contains("filename=\"one.txt\"") && s.Calls[0].Body.Contains("filename=\"two.txt\""));
        });
        Console.WriteLine(failed == 0 ? "All tests passed." : $"{failed} failed.");
        return failed;
    }

    private static HttpResponseMessage Json(int status, string body) => new HttpResponseMessage((HttpStatusCode)status) { Content = new StringContent(body, Encoding.UTF8, "application/json") };

    private static async Task Test(string name, Func<Task> body)
    {
        try { await body(); Console.WriteLine("ok   " + name); }
        catch (Exception error) { failed++; Console.WriteLine($"FAIL {name}: {error}"); }
    }

    private static void Equal<T>(T expected, T actual)
    {
        if (!EqualityComparer<T>.Default.Equals(expected, actual)) throw new Exception($"Expected {expected}, got {actual}");
    }

    private static async Task<T> Throws<T>(Func<Task> body) where T : Exception
    {
        try { await body(); }
        catch (T error) { return error; }
        throw new Exception($"Expected {typeof(T).Name}");
    }

    private sealed class Seen { public string Url = "", Body = ""; public string? Authorization, IdempotencyKey; }

    /// <summary>Answers each call with the next prepared answer and remembers what was asked.</summary>
    private sealed class Server : HttpMessageHandler
    {
        private readonly Queue<object> answers;
        public readonly List<Seen> Calls = new List<Seen>();
        public Server(params object[] answers) => this.answers = new Queue<object>(answers);

        public ExhibitDayClient Client(int maxRetries = 2, int timeout = 60000) => new ExhibitDayClient(new ExhibitDayOptions
        {
            ApiKey = "test-key", MaxRetries = maxRetries, Timeout = TimeSpan.FromMilliseconds(timeout), HttpClient = new HttpClient(this, false),
        });

        protected override async Task<HttpResponseMessage> SendAsync(HttpRequestMessage request, CancellationToken cancellationToken)
        {
            Calls.Add(new Seen
            {
                Url = request.RequestUri!.AbsoluteUri,
                Body = request.Content == null ? "" : await request.Content.ReadAsStringAsync(),
                Authorization = request.Headers.Authorization?.ToString(),
                IdempotencyKey = request.Headers.TryGetValues("Idempotency-Key", out var keys) ? keys.Single() : null,
            });
            var answer = answers.Dequeue();
            if (answer is Exception error) throw error;
            if (answer is string) await Task.Delay(Timeout.Infinite, cancellationToken);
            return (HttpResponseMessage)answer;
        }
    }
}
