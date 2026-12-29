"""Writes the README of every package. Each task has the same words in every language and a complete code block of its own."""
from pathlib import Path

ABOUT = ("[ExhibitDay](https://www.exhibitday.com/) is trade show planning, project management, and event team collaboration "
         "software for exhibitors.")
REPO = "https://github.com/exhibitday/exhibitday-api"
LANGUAGES = {
    "python": ("Python", "python", "pip install exhibitday", "Python 3.10 or later"),
    "javascript": ("JavaScript and TypeScript", "js", "npm install exhibitday", "Node.js 20.3 or later"),
    "dotnet": (".NET", "csharp", "dotnet add package ExhibitDay", ".NET 8 or later, or .NET Framework 4.6.2 or later"),
    "java": ("Java", "java", None, "Java 11 or later"),
    "ruby": ("Ruby", "ruby", "gem install exhibitday", "Ruby 3.0 or later"),
}
MAVEN = """```xml
<dependency>
  <groupId>com.exhibitday</groupId>
  <artifactId>exhibitday</artifactId>
  <version>0.1.0</version>
</dependency>
```"""

TASKS = [
    ("List upcoming trade shows", "Reads every page for you and prints each Event's dates and booth number.", {
        "python": '''from datetime import date
from exhibitday import ExhibitDay

client = ExhibitDay()
for event in client.events.list_all(filter_by_start_date_greater_than_or_equal_to=date.today()):
    print(event["start_date"], event["name"], event["booth_number"])''',
        "javascript": '''import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const today = new Date().toISOString().slice(0, 10);
for await (const event of client.events.listAll({ filter_by_start_date_greater_than_or_equal_to: today })) {
  console.log(event.start_date, event.name, event.booth_number);
}''',
        "dotnet": '''using ExhibitDay;

using var client = new ExhibitDayClient();
var upcoming = new EventsListRequest { FilterByStartDateGreaterThanOrEqualTo = DateTime.Today };
await foreach (var show in client.Events.ListAllAsync(upcoming))
    Console.WriteLine($"{show.StartDate} {show.Name} {show.BoothNumber}");''',
        "java": '''import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.Event;
import com.exhibitday.requests.EventsListRequest;
import java.time.LocalDate;

ExhibitDayClient client = ExhibitDayClient.create();
EventsListRequest upcoming = new EventsListRequest().filterByStartDateGreaterThanOrEqualTo(LocalDate.now());
for (Event event : client.events().listAll(upcoming)) {
    System.out.println(event.getStartDate() + " " + event.getName() + " " + event.getBoothNumber());
}''',
        "ruby": '''require "exhibitday"

client = ExhibitDay::Client.new
client.events.list_all(filter_by_start_date_greater_than_or_equal_to: Date.today) do |event|
  puts "#{event[:start_date]} #{event[:name]} #{event[:booth_number]}"
end'''}),
    ("Add a trade show when a CRM deal closes", "Saves the deal's ID on the Event so you can find it later. Sending the same idempotency key again "
     "within 24 hours returns the first Event instead of adding a second one.", {
        "python": '''from exhibitday import ExhibitDay

client = ExhibitDay()
deal_id = "deal-1042"
event = client.events.create(
    name="Packaging Expo 2027",
    start_date="2027-05-10",
    end_date="2027-05-12",
    integration_metadata_field_1=deal_id,
    idempotency_key=deal_id,
)
print(event["id"], event["exhibitday_url"])''',
        "javascript": '''import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const dealId = "deal-1042";
const event = await client.events.create(
  { name: "Packaging Expo 2027", start_date: "2027-05-10", end_date: "2027-05-12", integration_metadata_field_1: dealId },
  { idempotencyKey: dealId },
);
console.log(event.id, event.exhibitday_url);''',
        "dotnet": '''using ExhibitDay;

using var client = new ExhibitDayClient();
var dealId = "deal-1042";
var made = await client.Events.CreateAsync(new EventsCreateRequest
{
    Name = "Packaging Expo 2027",
    StartDate = "2027-05-10",
    EndDate = "2027-05-12",
    IntegrationMetadataField1 = dealId,
}, idempotencyKey: dealId);
Console.WriteLine($"{made.Id} {made.ExhibitdayUrl}");''',
        "java": '''import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.Event;
import com.exhibitday.requests.EventsCreateRequest;

ExhibitDayClient client = ExhibitDayClient.create();
String dealId = "deal-1042";
Event event = client.events().create(new EventsCreateRequest()
    .name("Packaging Expo 2027")
    .startDate("2027-05-10")
    .endDate("2027-05-12")
    .integrationMetadataField1(dealId), dealId);
System.out.println(event.getId() + " " + event.getExhibitdayUrl());''',
        "ruby": '''require "exhibitday"

client = ExhibitDay::Client.new
deal_id = "deal-1042"
event = client.events.create(
  name: "Packaging Expo 2027",
  start_date: "2027-05-10",
  end_date: "2027-05-12",
  integration_metadata_field_1: deal_id,
  idempotency_key: deal_id
)
puts event[:id], event[:exhibitday_url]'''}),
    ("Add a task with a due date to a trade show", "Creates a Task on the Event, for example from a form entry or a support ticket.", {
        "python": '''from exhibitday import ExhibitDay

client = ExhibitDay()
event_id = 12345
task = client.tasks.create(event_id=event_id, name="Order booth carpet", due_date="2027-04-12")
print(task["exhibitday_url"])''',
        "javascript": '''import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const eventId = 12345;
const task = await client.tasks.create({ event_id: eventId, name: "Order booth carpet", due_date: "2027-04-12" });
console.log(task.exhibitday_url);''',
        "dotnet": '''using ExhibitDay;

using var client = new ExhibitDayClient();
var eventId = 12345;
var task = await client.Tasks.CreateAsync(new TasksCreateRequest { EventId = eventId, Name = "Order booth carpet", DueDate = "2027-04-12" });
Console.WriteLine(task.ExhibitdayUrl);''',
        "java": '''import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.Task;
import com.exhibitday.requests.TasksCreateRequest;

ExhibitDayClient client = ExhibitDayClient.create();
long eventId = 12345;
Task task = client.tasks().create(new TasksCreateRequest().eventId(eventId).name("Order booth carpet").dueDate("2027-04-12"));
System.out.println(task.getExhibitdayUrl());''',
        "ruby": '''require "exhibitday"

client = ExhibitDay::Client.new
event_id = 12345
task = client.tasks.create(event_id: event_id, name: "Order booth carpet", due_date: "2027-04-12")
puts task[:exhibitday_url]'''}),
    ("Record a trade show expense", "Adds a miscellaneous expense to the Event, so it counts toward the show's actual costs.", {
        "python": '''from decimal import Decimal
from exhibitday import ExhibitDay

client = ExhibitDay()
event_id = 12345
expense = client.events.misc_expenses_credits.create(event_id=event_id, description="Booth cleaning", cost=Decimal("275.50"))
print(expense["id"])''',
        "javascript": '''import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const eventId = 12345;
const expense = await client.events.miscExpensesCredits.create({ event_id: eventId, description: "Booth cleaning", cost: 275.5 });
console.log(expense.id);''',
        "dotnet": '''using ExhibitDay;

using var client = new ExhibitDayClient();
var eventId = 12345;
var expense = await client.Events.MiscExpensesCredits.CreateAsync(
    new EventsMiscExpensesCreditsCreateRequest { EventId = eventId, Description = "Booth cleaning", Cost = 275.50m });
Console.WriteLine(expense.Id);''',
        "java": '''import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.EventMiscExpenseCredit;
import com.exhibitday.requests.EventsMiscExpensesCreditsCreateRequest;
import java.math.BigDecimal;

ExhibitDayClient client = ExhibitDayClient.create();
long eventId = 12345;
EventMiscExpenseCredit expense = client.events().miscExpensesCredits().create(new EventsMiscExpensesCreditsCreateRequest()
    .eventId(eventId).description("Booth cleaning").cost(new BigDecimal("275.50")));
System.out.println(expense.getId());''',
        "ruby": '''require "exhibitday"

client = ExhibitDay::Client.new
event_id = 12345
expense = client.events.misc_expenses_credits.create(event_id: event_id, description: "Booth cleaning", cost: 275.5)
puts expense[:id]'''}),
    ("Attach a floor plan or other file to a trade show", "Uploads a file from your computer to the Event.", {
        "python": '''from pathlib import Path
from exhibitday import ExhibitDay

client = ExhibitDay()
event_id = 12345
client.events.attachments.upload(event_id=event_id, description="Floor plan", file=Path("floor-plan.pdf"))''',
        "javascript": '''import { readFile } from "node:fs/promises";
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const eventId = 12345;
const file = { filename: "floor-plan.pdf", content: await readFile("floor-plan.pdf") };
await client.events.attachments.upload({ event_id: eventId, description: "Floor plan", file });''',
        "dotnet": '''using ExhibitDay;

using var client = new ExhibitDayClient();
var eventId = 12345;
await client.Events.Attachments.UploadAsync(
    new EventsAttachmentsUploadRequest { EventId = eventId, Description = "Floor plan", File = FileUpload.FromPath("floor-plan.pdf") });''',
        "java": '''import com.exhibitday.ExhibitDayClient;
import com.exhibitday.FileUpload;
import com.exhibitday.requests.EventsAttachmentsUploadRequest;
import java.nio.file.Path;

ExhibitDayClient client = ExhibitDayClient.create();
long eventId = 12345;
client.events().attachments().upload(new EventsAttachmentsUploadRequest()
    .eventId(eventId).description("Floor plan").file(FileUpload.fromPath(Path.of("floor-plan.pdf"))));''',
        "ruby": '''require "exhibitday"
require "pathname"

client = ExhibitDay::Client.new
event_id = 12345
client.events.attachments.upload(event_id: event_id, description: "Floor plan", file: Pathname("floor-plan.pdf"))'''}),
    ("Check whether a booth or display is available for a show", "Checks a capital asset (Asset type 1) for the dates you need, before you reserve it.", {
        "python": '''from exhibitday import ExhibitDay

client = ExhibitDay()
asset_id = 67890
answer = client.assets.check_availability(asset_id, 1, start_date="2027-05-07", end_date="2027-05-14")
print("Available" if answer["is_available_under_reservation_policy"] else "Already reserved")''',
        "javascript": '''import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const assetId = 67890;
const answer = await client.assets.checkAvailability({ asset_id: assetId, asset_type_id: 1, start_date: "2027-05-07", end_date: "2027-05-14" });
console.log(answer.is_available_under_reservation_policy ? "Available" : "Already reserved");''',
        "dotnet": '''using ExhibitDay;

using var client = new ExhibitDayClient();
var assetId = 67890;
var answer = await client.Assets.CheckAvailabilityAsync(assetId, 1, new AssetsCheckAvailabilityRequest { StartDate = "2027-05-07", EndDate = "2027-05-14" });
Console.WriteLine(answer.IsAvailableUnderReservationPolicy == true ? "Available" : "Already reserved");''',
        "java": '''import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.AssetAvailability;
import com.exhibitday.requests.AssetsCheckAvailabilityRequest;

ExhibitDayClient client = ExhibitDayClient.create();
long assetId = 67890;
AssetAvailability answer = client.assets().checkAvailability(assetId, 1,
    new AssetsCheckAvailabilityRequest().startDate("2027-05-07").endDate("2027-05-14"));
System.out.println(Boolean.TRUE.equals(answer.getIsAvailableUnderReservationPolicy()) ? "Available" : "Already reserved");''',
        "ruby": '''require "exhibitday"

client = ExhibitDay::Client.new
asset_id = 67890
answer = client.assets.check_availability(asset_id, 1, start_date: "2027-05-07", end_date: "2027-05-14")
puts answer[:is_available_under_reservation_policy] ? "Available" : "Already reserved"'''}),
    ("Get only the tasks that changed since the last sync", "Keeps another system up to date without reading everything again. Save each record by its ID, "
     "because a record from the exact start time can come back twice.", {
        "python": '''from exhibitday import ExhibitDay

client = ExhibitDay()
last_sync = "2027-01-04T09:00:00Z"
for task in client.tasks.list_all(filter_by_last_update_timestamp_greater_than_or_equal_to=last_sync):
    print(task["id"], task["name"], task["is_completed"])''',
        "javascript": '''import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const lastSync = "2027-01-04T09:00:00Z";
for await (const task of client.tasks.listAll({ filter_by_last_update_timestamp_greater_than_or_equal_to: lastSync })) {
  console.log(task.id, task.name, task.is_completed);
}''',
        "dotnet": '''using ExhibitDay;

using var client = new ExhibitDayClient();
var changed = new TasksListRequest { FilterByLastUpdateTimestampGreaterThanOrEqualTo = "2027-01-04T09:00:00Z" };
await foreach (var task in client.Tasks.ListAllAsync(changed))
    Console.WriteLine($"{task.Id} {task.Name} {task.IsCompleted}");''',
        "java": '''import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.Task;
import com.exhibitday.requests.TasksListRequest;

ExhibitDayClient client = ExhibitDayClient.create();
TasksListRequest changed = new TasksListRequest().filterByLastUpdateTimestampGreaterThanOrEqualTo("2027-01-04T09:00:00Z");
for (Task task : client.tasks().listAll(changed)) {
    System.out.println(task.getId() + " " + task.getName() + " " + task.getIsCompleted());
}''',
        "ruby": '''require "exhibitday"

client = ExhibitDay::Client.new
last_sync = "2027-01-04T09:00:00Z"
client.tasks.list_all(filter_by_last_update_timestamp_greater_than_or_equal_to: last_sync) do |task|
  puts "#{task[:id]} #{task[:name]} #{task[:is_completed]}"
end'''}),
    ("Handle errors from the ExhibitDay API", "Decide what to do from the error code. The message can change, and the request ID helps support find the call.", {
        "python": '''from exhibitday import APIError, ExhibitDay, NotFoundError

client = ExhibitDay()
try:
    client.events.get(1)
except NotFoundError:
    print("That Event does not exist in this workspace.")
except APIError as error:
    print(error.status_code, error.error_code, error.request_id)''',
        "javascript": '''import { APIError, ExhibitDay, NotFoundError } from "exhibitday";

const client = new ExhibitDay();
try {
  await client.events.get(1);
} catch (error) {
  if (error instanceof NotFoundError) console.log("That Event does not exist in this workspace.");
  else if (error instanceof APIError) console.log(error.statusCode, error.errorCode, error.requestId);
  else throw error;
}''',
        "dotnet": '''using ExhibitDay;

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
}''',
        "java": '''import com.exhibitday.ApiException;
import com.exhibitday.ExhibitDayClient;

ExhibitDayClient client = ExhibitDayClient.create();
try {
    client.events().get(1);
} catch (ApiException.NotFound error) {
    System.out.println("That Event does not exist in this workspace.");
} catch (ApiException error) {
    System.out.println(error.getStatusCode() + " " + error.getErrorCode() + " " + error.getRequestId());
}''',
        "ruby": '''require "exhibitday"

client = ExhibitDay::Client.new
begin
  client.events.get(1)
rescue ExhibitDay::NotFoundError
  puts "That Event does not exist in this workspace."
rescue ExhibitDay::APIError => e
  puts e.status_code, e.error_code, e.request_id
end'''}),
]
NEXT = ("Show upcoming trade shows in a Next.js app", "Reads Events in a route handler, so the API key stays on your server.", '''// app/api/trade-shows/route.js
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();

export async function GET() {
  const today = new Date().toISOString().slice(0, 10);
  const events = await client.events.list({ filter_by_start_date_greater_than_or_equal_to: today, limit: 20 });
  return Response.json(events.list_data.map(({ id, name, start_date }) => ({ id, name, start_date })));
}''')
CLEAR = {
    "python": "Pass `None` to clear a saved value, such as `client.tasks.update(id=1, due_date=None)`. Anything you leave out stays as it is.",
    "javascript": "Pass `null` to clear a saved value, such as `client.tasks.update({ id: 1, due_date: null })`. Anything you leave out stays as it is.",
    "dotnet": "Set a property to `null` to clear a saved value, such as `new TasksUpdateRequest { Id = 1, DueDate = null }`. Anything you don't set stays as it is.",
    "java": "Use `clear` to clear a saved value, such as `new TasksUpdateRequest().id(1).clear(\"due_date\")`. Anything you don't set stays as it is.",
    "ruby": "Pass `nil` to clear a saved value, such as `client.tasks.update(id: 1, due_date: nil)`. Anything you leave out stays as it is.",
}


def readme(key):
    name, fence, install, needs = LANGUAGES[key]
    tasks = [(t, about, code[key]) for t, about, code in TASKS] + ([NEXT] if key == "javascript" else [])
    out = [f"# ExhibitDay API client for {name}", "", ABOUT, "",
           f"This is the official {name} library for the [ExhibitDay API](https://api.exhibitday.com/). Use it to read and change trade shows and "
           "other events, tasks, booth services, staff, travel, shipments, giveaways, sponsorships, budgets, costs, assets, asset reservations, users and workspace settings. You can also search events, tasks, assets and people, and read the change logs.", "",
           "## Install", "", f"Needs {needs}.", "", MAVEN if key == "java" else f"```\n{install}\n```", "",
           "## Connect to ExhibitDay with an API key", "",
           "1. In ExhibitDay, go to **Workspace Settings > API & Integrations > API Access** and copy your workspace's API key. The [Plans page](https://www.exhibitday.com/Plans) shows which plans include API access.",
           "2. Save it as an environment variable named `EXHIBITDAY_API_KEY`. The examples below read it from there.", "",
           "Use this library on your server only. Anyone with the key can read and change your workspace's data, so never put it in a web page or a mobile app.", "",
           "## Examples", ""]
    for title, about, code in tasks:
        out += [f"### {title}", "", about, "", f"```{fence}", code, "```", ""]
    out += ["## Good to know", "",
            "- **Retries:** the library waits and tries again when ExhibitDay is busy or the connection drops, but only when repeating the call is safe. "
            "Adding a record sends an idempotency key, so a repeated request doesn't add it twice.",
            f"- **Clearing a value:** {CLEAR[key]}",
            "- **Rate limit:** 50 calls per second per workspace by default.",
            "- **Every call:** each method links to its page in the [API reference](https://api.exhibitday.com/Help/V1), which lists every field and rule.", "",
            "## Other ways to use ExhibitDay", "",
            f"- **Other languages:** [Python, JavaScript, .NET, Java and Ruby]({REPO})",
            "- **AI assistants:** connect Claude, ChatGPT, Gemini, Grok and others with the [ExhibitDay MCP server](https://github.com/exhibitday/exhibitday-mcp).",
            "- **No code:** see [ExhibitDay integrations](https://www.exhibitday.com/Integrations), including Zapier.", "",
            "## Help", "", "Questions: [support@exhibitday.com](mailto:support@exhibitday.com)", "",
            f"Available under the [MIT License]({REPO}/blob/main/LICENSE). ExhibitDay® is a registered trademark of ExhibitDay, Inc.; the license does not cover the ExhibitDay name or logo."]
    return "\n".join(out) + "\n"


def write(root):
    for key in LANGUAGES:
        (Path(root) / key / "README.md").write_text(readme(key), encoding="utf-8", newline="\n")
