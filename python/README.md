# ExhibitDay API client for Python

[ExhibitDay](https://www.exhibitday.com/) is trade show planning, project management, and event team collaboration software for exhibitors.

This is the official Python library for the [ExhibitDay API](https://api.exhibitday.com/). Use it to read and change trade shows and other events, tasks, booth services, staff, travel, shipments, giveaways, sponsorships, budgets, costs, assets, asset reservations, users and workspace settings. You can also search events, tasks, assets and people, and read the change logs.

## Install

Needs Python 3.10 or later.

```
pip install exhibitday
```

## Connect to ExhibitDay with an API key

1. In ExhibitDay, go to **Workspace Settings > API & Integrations > API Access** and copy your workspace's API key. The [Plans page](https://www.exhibitday.com/Plans) shows which plans include API access.
2. Save it as an environment variable named `EXHIBITDAY_API_KEY`. The examples below read it from there.

Use this library on your server only. Anyone with the key can read and change your workspace's data, so never put it in a web page or a mobile app.

## Examples

### List upcoming trade shows

Reads every page for you and prints each Event's dates and booth number.

```python
from datetime import date
from exhibitday import ExhibitDay

client = ExhibitDay()
for event in client.events.list_all(filter_by_start_date_greater_than_or_equal_to=date.today()):
    print(event["start_date"], event["name"], event["booth_number"])
```

### Add a trade show when a CRM deal closes

Saves the deal's ID on the Event so you can find it later. Sending the same idempotency key again within 24 hours returns the first Event instead of adding a second one.

```python
from exhibitday import ExhibitDay

client = ExhibitDay()
deal_id = "deal-1042"
event = client.events.create(
    name="Packaging Expo 2027",
    start_date="2027-05-10",
    end_date="2027-05-12",
    integration_metadata_field_1=deal_id,
    idempotency_key=deal_id,
)
print(event["id"], event["exhibitday_url"])
```

### Add a task with a due date to a trade show

Creates a Task on the Event, for example from a form entry or a support ticket.

```python
from exhibitday import ExhibitDay

client = ExhibitDay()
event_id = 12345
task = client.tasks.create(event_id=event_id, name="Order booth carpet", due_date="2027-04-12")
print(task["exhibitday_url"])
```

### Record a trade show expense

Adds a miscellaneous expense to the Event, so it counts toward the show's actual costs.

```python
from decimal import Decimal
from exhibitday import ExhibitDay

client = ExhibitDay()
event_id = 12345
expense = client.events.misc_expenses_credits.create(event_id=event_id, description="Booth cleaning", cost=Decimal("275.50"))
print(expense["id"])
```

### Attach a floor plan or other file to a trade show

Uploads a file from your computer to the Event.

```python
from pathlib import Path
from exhibitday import ExhibitDay

client = ExhibitDay()
event_id = 12345
client.events.attachments.upload(event_id=event_id, description="Floor plan", file=Path("floor-plan.pdf"))
```

### Check whether a booth or display is available for a show

Checks a capital asset (Asset type 1) for the dates you need, before you reserve it.

```python
from exhibitday import ExhibitDay

client = ExhibitDay()
asset_id = 67890
answer = client.assets.check_availability(asset_id, 1, start_date="2027-05-07", end_date="2027-05-14")
print("Available" if answer["is_available_under_reservation_policy"] else "Already reserved")
```

### Get only the tasks that changed since the last sync

Keeps another system up to date without reading everything again. Save each record by its ID, because a record from the exact start time can come back twice.

```python
from exhibitday import ExhibitDay

client = ExhibitDay()
last_sync = "2027-01-04T09:00:00Z"
for task in client.tasks.list_all(filter_by_last_update_timestamp_greater_than_or_equal_to=last_sync):
    print(task["id"], task["name"], task["is_completed"])
```

### Handle errors from the ExhibitDay API

Decide what to do from the error code. The message can change, and the request ID helps support find the call.

```python
from exhibitday import APIError, ExhibitDay, NotFoundError

client = ExhibitDay()
try:
    client.events.get(1)
except NotFoundError:
    print("That Event does not exist in this workspace.")
except APIError as error:
    print(error.status_code, error.error_code, error.request_id)
```

## Good to know

- **Retries:** the library waits and tries again when ExhibitDay is busy or the connection drops, but only when repeating the call is safe. Adding a record sends an idempotency key, so a repeated request doesn't add it twice.
- **Clearing a value:** Pass `None` to clear a saved value, such as `client.tasks.update(id=1, due_date=None)`. Anything you leave out stays as it is.
- **Rate limit:** 50 calls per second per workspace by default.
- **Every call:** each method links to its page in the [API reference](https://api.exhibitday.com/Help/V1), which lists every field and rule.

## Other ways to use ExhibitDay

- **Other languages:** [Python, JavaScript, .NET, Java and Ruby](https://github.com/exhibitday/exhibitday-api)
- **AI assistants:** connect Claude, ChatGPT, Gemini, Grok and others with the [ExhibitDay MCP server](https://github.com/exhibitday/exhibitday-mcp).
- **No code:** see [ExhibitDay integrations](https://www.exhibitday.com/Integrations), including Zapier.

## Help

Questions: [support@exhibitday.com](mailto:support@exhibitday.com)

Available under the [MIT License](https://github.com/exhibitday/exhibitday-api/blob/main/LICENSE). ExhibitDay® is a registered trademark of ExhibitDay, Inc.; the license does not cover the ExhibitDay name or logo.
