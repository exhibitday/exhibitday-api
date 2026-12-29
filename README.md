# ExhibitDay API client libraries

<img src="assets/icon.png" alt="ExhibitDay logo" width="96">

[ExhibitDay](https://www.exhibitday.com/) is trade show planning, project management, and event team collaboration software for exhibitors.

These are the official libraries for the [ExhibitDay API](https://api.exhibitday.com/). Use them to connect trade show data to your other systems: create events from your CRM, turn form entries into tasks, update shipment tracking, or export event costs to a reporting tool.

| Language | Install | Guide |
| --- | --- | --- |
| Python | `pip install exhibitday` | [Python guide](python/README.md) |
| JavaScript and TypeScript | `npm install exhibitday` | [JavaScript guide](javascript/README.md) |
| .NET | `dotnet add package ExhibitDay` | [.NET guide](dotnet/README.md) |
| Java | `com.exhibitday:exhibitday` on Maven Central | [Java guide](java/README.md) |
| Ruby | `gem install exhibitday` | [Ruby guide](ruby/README.md) |

## Quick start

1. In ExhibitDay, go to **Workspace Settings > API & Integrations > API Access** and copy your workspace's API key. The [Plans page](https://www.exhibitday.com/Plans) shows which plans include API access. Keep it private: anyone with the key can read and change your workspace's data.
2. Save it as an environment variable named `EXHIBITDAY_API_KEY`.
3. Install the library for your language and list your upcoming trade shows:

```python
from datetime import date
from exhibitday import ExhibitDay

client = ExhibitDay()
for event in client.events.list_all(filter_by_start_date_greater_than_or_equal_to=date.today()):
    print(event["start_date"], event["name"], event["booth_number"])
```

Each guide has the same examples in its own language:

- List upcoming trade shows
- Add a trade show when a CRM deal closes
- Add a task with a due date to a trade show
- Record a trade show expense
- Attach a floor plan or other file to a trade show
- Check whether a booth or display is available for a show
- Get only the tasks that changed since the last sync
- Handle errors from the ExhibitDay API

## What you can work with

Every library covers every endpoint in the ExhibitDay API:

| Area | What it includes |
| --- | --- |
| **[Events](https://api.exhibitday.com/Help/V1?epf=1)** | Trade shows and conferences: [Booth Services](https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services), [Staff](https://api.exhibitday.com/Help/V1?epf=1&topic=staff), [Travel Reservations](https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations), [Giveaways](https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways), [Shipments](https://api.exhibitday.com/Help/V1?epf=1&topic=shipments), [Sponsorships](https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships), [Playbook](https://api.exhibitday.com/Help/V1?epf=1&topic=playbook), [Misc. Expenses & Credits](https://api.exhibitday.com/Help/V1?epf=100), [Objectives](https://api.exhibitday.com/Help/V1?epf=1&topic=objectives), [Related Tasks & Items](https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items), [Logs](https://api.exhibitday.com/Help/V1?epf=1&topic=logs) |
| **[Tasks](https://api.exhibitday.com/Help/V1?epf=2)** | Tasks, sections and attachments: [Comments](https://api.exhibitday.com/Help/V1?epf=2&topic=comments), [Logs](https://api.exhibitday.com/Help/V1?epf=2&topic=logs) |
| **[Assets](https://api.exhibitday.com/Help/V1?epf=5)** | Booths, displays and collateral: [Storage Locations](https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations), [Inventory Adjustments](https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments), [Availability](https://api.exhibitday.com/Help/V1?epf=5&topic=availability), [Reservations](https://api.exhibitday.com/Help/V1?epf=5&topic=reservations), [Logistical Records](https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records), [Pull Sheet](https://api.exhibitday.com/Help/V1?epf=5&topic=pull-sheet), [Images](https://api.exhibitday.com/Help/V1?epf=5&topic=images), [Logs](https://api.exhibitday.com/Help/V1?epf=5&topic=logs) |
| **[Financials](https://api.exhibitday.com/Help/V1?epf=4)** | Annual budgets and costs by cost center: [Event Costs](https://api.exhibitday.com/Help/V1?epf=4&topic=event-costs), [Misc. Annual Expenses](https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits) |
| **[Users & Resources](https://api.exhibitday.com/Help/V1?epf=6&topic=users)** | The people and resources in your workspace, and the events they're involved in |
| **[Workspace Settings](https://api.exhibitday.com/Help/V1?epf=6)** | Workspace information and settings: [User Invitations](https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations) |
| **[Workspace Logs](https://api.exhibitday.com/Help/V1?epf=6&topic=logs)** | Who changed what, and when |
| **[Search](https://api.exhibitday.com/Help/V1?epf=3&topic=search)** | One search across events, tasks, assets and people |
| **[References](https://api.exhibitday.com/Help/V1?epf=3)** | Lookup lists: cost centers, custom fields, tags, types and statuses |

## More ways to connect

- **API documentation:** [api.exhibitday.com](https://api.exhibitday.com/), with an [OpenAPI description](https://api.exhibitday.com/openapi.json) and a [Postman collection](https://www.postman.com/exhibitday/exhibitday-api/overview)
- **AI assistants:** connect Claude, ChatGPT, Gemini, Grok and others with the [ExhibitDay MCP server](https://github.com/exhibitday/exhibitday-mcp)
- **Zapier and calendar sync:** see [ExhibitDay integrations](https://www.exhibitday.com/Integrations)

## How this repository works

Most of the code is generated from the API's OpenAPI description, so all five libraries offer the same calls. To rebuild it, run `python generator/generate.py --download`.

## Help

Questions: [support@exhibitday.com](mailto:support@exhibitday.com)

The files in this repository are available under the [MIT License](LICENSE). ExhibitDay® is a registered trademark of ExhibitDay, Inc.; the license does not cover the ExhibitDay name or logo.
