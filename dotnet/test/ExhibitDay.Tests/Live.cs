using System;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using ExhibitDay;

/// <summary>A round trip against a test workspace: dotnet run -- live KEY_FILE BASE_URL</summary>
internal static class Live
{
    public static async Task<int> RunAsync(string keyFile, string baseUrl)
    {
        using var client = new ExhibitDayClient(new ExhibitDayOptions { ApiKey = File.ReadAllText(keyFile), BaseUrl = baseUrl });
        var made = await client.Events.CreateAsync(new EventsCreateRequest { Name = "SDK test (.NET) Caf\u00e9", StartDate = new DateTime(2027, 5, 10), EndDate = "2027-05-12" });
        try
        {
            var task = await client.Tasks.CreateAsync(new TasksCreateRequest { Name = "Order carpet", EventId = made.Id, DueDate = "2027-05-01" });
            await client.Tasks.UpdateAsync(new TasksUpdateRequest { Id = task.Id, DueDate = null });
            Check("clear a due date", string.IsNullOrEmpty((await client.Tasks.GetAsync(task.Id)).DueDate));
            var gift = await client.Events.Giveaways.CreateAsync(new EventsGiveawaysCreateRequest { EventId = made.Id, Name = "Pens", Cost = 12.5m });
            Check("a cost", (await client.Events.Giveaways.GetAsync(gift.Id)).Cost!.Amount == 12.5m);
            var content = Encoding.UTF8.GetBytes("hello");
            await client.Events.Attachments.UploadAsync(new EventsAttachmentsUploadRequest { EventId = made.Id, Description = "Plan", File = new FileUpload("Caf\u00e9 plan.txt", content) });
            var saved = (await client.Events.Attachments.ListAsync(made.Id)).ListData.Single();
            var back = await client.Events.Attachments.DownloadAsync(saved.Id);
            Check("a file round trip", back.Content.SequenceEqual(content) && back.FileName == "Caf\u00e9 plan.txt");
            var two = await client.Tasks.Attachments.UploadAsync(new TasksAttachmentsUploadRequest { TaskId = task.Id, File = new[] { new FileUpload("one.txt", new byte[] { 49 }), new FileUpload("two.txt", new byte[] { 50 }) } });
            Check("two files in one call", two.ListData.Count == 2);
            var read = 0;
            await foreach (var item in client.Events.ListAllAsync(pageSize: 40)) read++;
            Check("every page", read == (await client.Events.ListAsync(new EventsListRequest { Limit = 1 })).TotalRecords);
        }
        finally
        {
            await client.Events.DeleteAsync(made.Id);
        }
        try { await client.Events.GetAsync(made.Id); Check("cleaned up", false); }
        catch (NotFoundException) { Check("cleaned up", true); }
        return Environment.ExitCode;
    }

    private static void Check(string name, bool passed)
    {
        Console.WriteLine((passed ? "ok   " : "FAIL ") + name);
        if (!passed) Environment.ExitCode = 1;
    }
}
