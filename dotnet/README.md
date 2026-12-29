# ExhibitDay API client for .NET

[ExhibitDay](https://www.exhibitday.com/) is trade show planning, project management, and event team collaboration software for exhibitors.

This is the official .NET library for the [ExhibitDay API](https://api.exhibitday.com/). Use it to read and change trade shows and other events, tasks, booth services, staff, travel, shipments, giveaways, sponsorships, budgets, costs, assets, asset reservations, users and workspace settings. You can also search events, tasks, assets and people, and read the change logs.

## Install

Needs .NET 8 or later, or .NET Framework 4.6.2 or later.

```
dotnet add package ExhibitDay
```

## Connect to ExhibitDay with an API key

1. In ExhibitDay, go to **Workspace Settings > API & Integrations > API Access** and copy your workspace's API key. The [Plans page](https://www.exhibitday.com/Plans) shows which plans include API access.
2. Save it as an environment variable named `EXHIBITDAY_API_KEY`. The examples below read it from there.

Use this library on your server only. Anyone with the key can read and change your workspace's data, so never put it in a web page or a mobile app.

## Examples

### List upcoming trade shows

Reads every page for you and prints each Event's dates and booth number.

```csharp
using ExhibitDay;

using var client = new ExhibitDayClient();
var upcoming = new EventsListRequest { FilterByStartDateGreaterThanOrEqualTo = DateTime.Today };
await foreach (var show in client.Events.ListAllAsync(upcoming))
    Console.WriteLine($"{show.StartDate} {show.Name} {show.BoothNumber}");
```

### Add a trade show when a CRM deal closes

Saves the deal's ID on the Event so you can find it later. Sending the same idempotency key again within 24 hours returns the first Event instead of adding a second one.

```csharp
using ExhibitDay;

using var client = new ExhibitDayClient();
var dealId = "deal-1042";
var made = await client.Events.CreateAsync(new EventsCreateRequest
{
    Name = "Packaging Expo 2027",
    StartDate = "2027-05-10",
    EndDate = "2027-05-12",
    IntegrationMetadataField1 = dealId,
}, idempotencyKey: dealId);
Console.WriteLine($"{made.Id} {made.ExhibitdayUrl}");
```

### Add a task with a due date to a trade show

Creates a Task on the Event, for example from a form entry or a support ticket.

```csharp
using ExhibitDay;

using var client = new ExhibitDayClient();
var eventId = 12345;
var task = await client.Tasks.CreateAsync(new TasksCreateRequest { EventId = eventId, Name = "Order booth carpet", DueDate = "2027-04-12" });
Console.WriteLine(task.ExhibitdayUrl);
```

### Record a trade show expense

Adds a miscellaneous expense to the Event, so it counts toward the show's actual costs.

```csharp
using ExhibitDay;

using var client = new ExhibitDayClient();
var eventId = 12345;
var expense = await client.Events.MiscExpensesCredits.CreateAsync(
    new EventsMiscExpensesCreditsCreateRequest { EventId = eventId, Description = "Booth cleaning", Cost = 275.50m });
Console.WriteLine(expense.Id);
```

### Attach a floor plan or other file to a trade show

Uploads a file from your computer to the Event.

```csharp
using ExhibitDay;

using var client = new ExhibitDayClient();
var eventId = 12345;
await client.Events.Attachments.UploadAsync(
    new EventsAttachmentsUploadRequest { EventId = eventId, Description = "Floor plan", File = FileUpload.FromPath("floor-plan.pdf") });
```

### Check whether a booth or display is available for a show

Checks a capital asset (Asset type 1) for the dates you need, before you reserve it.

```csharp
using ExhibitDay;

using var client = new ExhibitDayClient();
var assetId = 67890;
var answer = await client.Assets.CheckAvailabilityAsync(assetId, 1, new AssetsCheckAvailabilityRequest { StartDate = "2027-05-07", EndDate = "2027-05-14" });
Console.WriteLine(answer.IsAvailableUnderReservationPolicy == true ? "Available" : "Already reserved");
```

### Get only the tasks that changed since the last sync

Keeps another system up to date without reading everything again. Save each record by its ID, because a record from the exact start time can come back twice.

```csharp
using ExhibitDay;

using var client = new ExhibitDayClient();
var changed = new TasksListRequest { FilterByLastUpdateTimestampGreaterThanOrEqualTo = "2027-01-04T09:00:00Z" };
await foreach (var task in client.Tasks.ListAllAsync(changed))
    Console.WriteLine($"{task.Id} {task.Name} {task.IsCompleted}");
```

### Handle errors from the ExhibitDay API

Decide what to do from the error code. The message can change, and the request ID helps support find the call.

```csharp
using ExhibitDay;

using var client = new ExhibitDayClient();
try
{
    await client.Events.GetAsync(1);
}
catch (NotFoundException)
{
    Console.WriteLine("That Event does not exist in this workspace.");
}
catch (ApiException error)
{
    Console.WriteLine($"{error.StatusCode} {error.ErrorCode} {error.RequestId}");
}
```

## Good to know

- **Retries:** the library waits and tries again when ExhibitDay is busy or the connection drops, but only when repeating the call is safe. Adding a record sends an idempotency key, so a repeated request doesn't add it twice.
- **Clearing a value:** Set a property to `null` to clear a saved value, such as `new TasksUpdateRequest { Id = 1, DueDate = null }`. Anything you don't set stays as it is.
- **Rate limit:** 50 calls per second per workspace by default.
- **Every call:** each method links to its page in the [API reference](https://api.exhibitday.com/Help/V1), which lists every field and rule.

## Other ways to use ExhibitDay

- **Other languages:** [Python, JavaScript, .NET, Java and Ruby](https://github.com/exhibitday/exhibitday-api)
- **AI assistants:** connect Claude, ChatGPT, Gemini, Grok and others with the [ExhibitDay MCP server](https://github.com/exhibitday/exhibitday-mcp).
- **No code:** see [ExhibitDay integrations](https://www.exhibitday.com/Integrations), including Zapier.

## Help

Questions: [support@exhibitday.com](mailto:support@exhibitday.com)

Available under the [MIT License](https://github.com/exhibitday/exhibitday-api/blob/main/LICENSE). ExhibitDay® is a registered trademark of ExhibitDay, Inc.; the license does not cover the ExhibitDay name or logo.
