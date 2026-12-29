# ExhibitDay API client for JavaScript and TypeScript

[ExhibitDay](https://www.exhibitday.com/) is trade show planning, project management, and event team collaboration software for exhibitors.

This is the official JavaScript and TypeScript library for the [ExhibitDay API](https://api.exhibitday.com/). Use it to read and change trade shows and other events, tasks, booth services, staff, travel, shipments, giveaways, sponsorships, budgets, costs, assets, asset reservations, users and workspace settings. You can also search events, tasks, assets and people, and read the change logs.

## Install

Needs Node.js 20.3 or later.

```
npm install exhibitday
```

## Connect to ExhibitDay with an API key

1. In ExhibitDay, go to **Workspace Settings > API & Integrations > API Access** and copy your workspace's API key. The [Plans page](https://www.exhibitday.com/Plans) shows which plans include API access.
2. Save it as an environment variable named `EXHIBITDAY_API_KEY`. The examples below read it from there.

Use this library on your server only. Anyone with the key can read and change your workspace's data, so never put it in a web page or a mobile app.

## Examples

### List upcoming trade shows

Reads every page for you and prints each Event's dates and booth number.

```js
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const today = new Date().toISOString().slice(0, 10);
for await (const event of client.events.listAll({ filter_by_start_date_greater_than_or_equal_to: today })) {
  console.log(event.start_date, event.name, event.booth_number);
}
```

### Add a trade show when a CRM deal closes

Saves the deal's ID on the Event so you can find it later. Sending the same idempotency key again within 24 hours returns the first Event instead of adding a second one.

```js
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const dealId = "deal-1042";
const event = await client.events.create(
  { name: "Packaging Expo 2027", start_date: "2027-05-10", end_date: "2027-05-12", integration_metadata_field_1: dealId },
  { idempotencyKey: dealId },
);
console.log(event.id, event.exhibitday_url);
```

### Add a task with a due date to a trade show

Creates a Task on the Event, for example from a form entry or a support ticket.

```js
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const eventId = 12345;
const task = await client.tasks.create({ event_id: eventId, name: "Order booth carpet", due_date: "2027-04-12" });
console.log(task.exhibitday_url);
```

### Record a trade show expense

Adds a miscellaneous expense to the Event, so it counts toward the show's actual costs.

```js
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const eventId = 12345;
const expense = await client.events.miscExpensesCredits.create({ event_id: eventId, description: "Booth cleaning", cost: 275.5 });
console.log(expense.id);
```

### Attach a floor plan or other file to a trade show

Uploads a file from your computer to the Event.

```js
import { readFile } from "node:fs/promises";
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const eventId = 12345;
const file = { filename: "floor-plan.pdf", content: await readFile("floor-plan.pdf") };
await client.events.attachments.upload({ event_id: eventId, description: "Floor plan", file });
```

### Check whether a booth or display is available for a show

Checks a capital asset (Asset type 1) for the dates you need, before you reserve it.

```js
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const assetId = 67890;
const answer = await client.assets.checkAvailability({ asset_id: assetId, asset_type_id: 1, start_date: "2027-05-07", end_date: "2027-05-14" });
console.log(answer.is_available_under_reservation_policy ? "Available" : "Already reserved");
```

### Get only the tasks that changed since the last sync

Keeps another system up to date without reading everything again. Save each record by its ID, because a record from the exact start time can come back twice.

```js
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();
const lastSync = "2027-01-04T09:00:00Z";
for await (const task of client.tasks.listAll({ filter_by_last_update_timestamp_greater_than_or_equal_to: lastSync })) {
  console.log(task.id, task.name, task.is_completed);
}
```

### Handle errors from the ExhibitDay API

Decide what to do from the error code. The message can change, and the request ID helps support find the call.

```js
import { APIError, ExhibitDay, NotFoundError } from "exhibitday";

const client = new ExhibitDay();
try {
  await client.events.get(1);
} catch (error) {
  if (error instanceof NotFoundError) console.log("That Event does not exist in this workspace.");
  else if (error instanceof APIError) console.log(error.statusCode, error.errorCode, error.requestId);
  else throw error;
}
```

### Show upcoming trade shows in a Next.js app

Reads Events in a route handler, so the API key stays on your server.

```js
// app/api/trade-shows/route.js
import { ExhibitDay } from "exhibitday";

const client = new ExhibitDay();

export async function GET() {
  const today = new Date().toISOString().slice(0, 10);
  const events = await client.events.list({ filter_by_start_date_greater_than_or_equal_to: today, limit: 20 });
  return Response.json(events.list_data.map(({ id, name, start_date }) => ({ id, name, start_date })));
}
```

## Good to know

- **Retries:** the library waits and tries again when ExhibitDay is busy or the connection drops, but only when repeating the call is safe. Adding a record sends an idempotency key, so a repeated request doesn't add it twice.
- **Clearing a value:** Pass `null` to clear a saved value, such as `client.tasks.update({ id: 1, due_date: null })`. Anything you leave out stays as it is.
- **Rate limit:** 50 calls per second per workspace by default.
- **Every call:** each method links to its page in the [API reference](https://api.exhibitday.com/Help/V1), which lists every field and rule.

## Other ways to use ExhibitDay

- **Other languages:** [Python, JavaScript, .NET, Java and Ruby](https://github.com/exhibitday/exhibitday-api)
- **AI assistants:** connect Claude, ChatGPT, Gemini, Grok and others with the [ExhibitDay MCP server](https://github.com/exhibitday/exhibitday-mcp).
- **No code:** see [ExhibitDay integrations](https://www.exhibitday.com/Integrations), including Zapier.

## Help

Questions: [support@exhibitday.com](mailto:support@exhibitday.com)

Available under the [MIT License](https://github.com/exhibitday/exhibitday-api/blob/main/LICENSE). ExhibitDay® is a registered trademark of ExhibitDay, Inc.; the license does not cover the ExhibitDay name or logo.
