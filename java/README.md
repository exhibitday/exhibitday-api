# ExhibitDay API client for Java

[ExhibitDay](https://www.exhibitday.com/) is trade show planning, project management, and event team collaboration software for exhibitors.

This is the official Java library for the [ExhibitDay API](https://api.exhibitday.com/). Use it to read and change trade shows and other events, tasks, booth services, staff, travel, shipments, giveaways, sponsorships, budgets, costs, assets, asset reservations, users and workspace settings. You can also search events, tasks, assets and people, and read the change logs.

## Install

Needs Java 11 or later.

```xml
<dependency>
  <groupId>com.exhibitday</groupId>
  <artifactId>exhibitday</artifactId>
  <version>0.1.0</version>
</dependency>
```

## Connect to ExhibitDay with an API key

1. In ExhibitDay, go to **Workspace Settings > API & Integrations > API Access** and copy your workspace's API key. The [Plans page](https://www.exhibitday.com/Plans) shows which plans include API access.
2. Save it as an environment variable named `EXHIBITDAY_API_KEY`. The examples below read it from there.

Use this library on your server only. Anyone with the key can read and change your workspace's data, so never put it in a web page or a mobile app.

## Examples

### List upcoming trade shows

Reads every page for you and prints each Event's dates and booth number.

```java
import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.Event;
import com.exhibitday.requests.EventsListRequest;
import java.time.LocalDate;

ExhibitDayClient client = ExhibitDayClient.create();
EventsListRequest upcoming = new EventsListRequest().filterByStartDateGreaterThanOrEqualTo(LocalDate.now());
for (Event event : client.events().listAll(upcoming)) {
    System.out.println(event.getStartDate() + " " + event.getName() + " " + event.getBoothNumber());
}
```

### Add a trade show when a CRM deal closes

Saves the deal's ID on the Event so you can find it later. Sending the same idempotency key again within 24 hours returns the first Event instead of adding a second one.

```java
import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.Event;
import com.exhibitday.requests.EventsCreateRequest;

ExhibitDayClient client = ExhibitDayClient.create();
String dealId = "deal-1042";
Event event = client.events().create(new EventsCreateRequest()
    .name("Packaging Expo 2027")
    .startDate("2027-05-10")
    .endDate("2027-05-12")
    .integrationMetadataField1(dealId), dealId);
System.out.println(event.getId() + " " + event.getExhibitdayUrl());
```

### Add a task with a due date to a trade show

Creates a Task on the Event, for example from a form entry or a support ticket.

```java
import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.Task;
import com.exhibitday.requests.TasksCreateRequest;

ExhibitDayClient client = ExhibitDayClient.create();
long eventId = 12345;
Task task = client.tasks().create(new TasksCreateRequest().eventId(eventId).name("Order booth carpet").dueDate("2027-04-12"));
System.out.println(task.getExhibitdayUrl());
```

### Record a trade show expense

Adds a miscellaneous expense to the Event, so it counts toward the show's actual costs.

```java
import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.EventMiscExpenseCredit;
import com.exhibitday.requests.EventsMiscExpensesCreditsCreateRequest;
import java.math.BigDecimal;

ExhibitDayClient client = ExhibitDayClient.create();
long eventId = 12345;
EventMiscExpenseCredit expense = client.events().miscExpensesCredits().create(new EventsMiscExpensesCreditsCreateRequest()
    .eventId(eventId).description("Booth cleaning").cost(new BigDecimal("275.50")));
System.out.println(expense.getId());
```

### Attach a floor plan or other file to a trade show

Uploads a file from your computer to the Event.

```java
import com.exhibitday.ExhibitDayClient;
import com.exhibitday.FileUpload;
import com.exhibitday.requests.EventsAttachmentsUploadRequest;
import java.nio.file.Path;

ExhibitDayClient client = ExhibitDayClient.create();
long eventId = 12345;
client.events().attachments().upload(new EventsAttachmentsUploadRequest()
    .eventId(eventId).description("Floor plan").file(FileUpload.fromPath(Path.of("floor-plan.pdf"))));
```

### Check whether a booth or display is available for a show

Checks a capital asset (Asset type 1) for the dates you need, before you reserve it.

```java
import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.AssetAvailability;
import com.exhibitday.requests.AssetsCheckAvailabilityRequest;

ExhibitDayClient client = ExhibitDayClient.create();
long assetId = 67890;
AssetAvailability answer = client.assets().checkAvailability(assetId, 1,
    new AssetsCheckAvailabilityRequest().startDate("2027-05-07").endDate("2027-05-14"));
System.out.println(Boolean.TRUE.equals(answer.getIsAvailableUnderReservationPolicy()) ? "Available" : "Already reserved");
```

### Get only the tasks that changed since the last sync

Keeps another system up to date without reading everything again. Save each record by its ID, because a record from the exact start time can come back twice.

```java
import com.exhibitday.ExhibitDayClient;
import com.exhibitday.models.Task;
import com.exhibitday.requests.TasksListRequest;

ExhibitDayClient client = ExhibitDayClient.create();
TasksListRequest changed = new TasksListRequest().filterByLastUpdateTimestampGreaterThanOrEqualTo("2027-01-04T09:00:00Z");
for (Task task : client.tasks().listAll(changed)) {
    System.out.println(task.getId() + " " + task.getName() + " " + task.getIsCompleted());
}
```

### Handle errors from the ExhibitDay API

Decide what to do from the error code. The message can change, and the request ID helps support find the call.

```java
import com.exhibitday.ApiException;
import com.exhibitday.ExhibitDayClient;

ExhibitDayClient client = ExhibitDayClient.create();
try {
    client.events().get(1);
} catch (ApiException.NotFound error) {
    System.out.println("That Event does not exist in this workspace.");
} catch (ApiException error) {
    System.out.println(error.getStatusCode() + " " + error.getErrorCode() + " " + error.getRequestId());
}
```

## Good to know

- **Retries:** the library waits and tries again when ExhibitDay is busy or the connection drops, but only when repeating the call is safe. Adding a record sends an idempotency key, so a repeated request doesn't add it twice.
- **Clearing a value:** Use `clear` to clear a saved value, such as `new TasksUpdateRequest().id(1).clear("due_date")`. Anything you don't set stays as it is.
- **Rate limit:** 50 calls per second per workspace by default.
- **Every call:** each method links to its page in the [API reference](https://api.exhibitday.com/Help/V1), which lists every field and rule.

## Other ways to use ExhibitDay

- **Other languages:** [Python, JavaScript, .NET, Java and Ruby](https://github.com/exhibitday/exhibitday-api)
- **AI assistants:** connect Claude, ChatGPT, Gemini, Grok and others with the [ExhibitDay MCP server](https://github.com/exhibitday/exhibitday-mcp).
- **No code:** see [ExhibitDay integrations](https://www.exhibitday.com/Integrations), including Zapier.

## Help

Questions: [support@exhibitday.com](mailto:support@exhibitday.com)

Available under the [MIT License](https://github.com/exhibitday/exhibitday-api/blob/main/LICENSE). ExhibitDay® is a registered trademark of ExhibitDay, Inc.; the license does not cover the ExhibitDay name or logo.
