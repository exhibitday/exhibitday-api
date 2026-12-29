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

| Area | Examples |
| --- | --- |
| [Events](https://api.exhibitday.com/Help/V1?epf=1) | Trade shows and conferences, booth services, staff, travel, giveaways, shipments, sponsorships and the Playbook |
| [Tasks](https://api.exhibitday.com/Help/V1?epf=2) | Tasks, sections, comments and attachments |
| [Assets](https://api.exhibitday.com/Help/V1?epf=5) | Booths, displays and collateral; availability, reservations and inventory |
| [Financials](https://api.exhibitday.com/Help/V1?epf=4) | Event costs, annual budgets and costs by cost center |
| [References](https://api.exhibitday.com/Help/V1?epf=3) | Cost centers, custom fields, tags, types and statuses |

## More ways to connect

- **API documentation:** [api.exhibitday.com](https://api.exhibitday.com/), with an [OpenAPI description](https://api.exhibitday.com/openapi.json) and a [Postman collection](https://www.postman.com/exhibitday/exhibitday-api/overview)
- **AI assistants:** connect Claude, ChatGPT, Gemini, Grok and others with the [ExhibitDay MCP server](https://github.com/exhibitday/exhibitday-mcp)
- **Zapier and calendar sync:** see [ExhibitDay integrations](https://www.exhibitday.com/Integrations)

## How this repository works

Most of the code is generated from the API's OpenAPI description, so all five libraries offer the same calls. To rebuild it, run `python generator/generate.py --download`.

## Help

Questions: [support@exhibitday.com](mailto:support@exhibitday.com)

The files in this repository are available under the [MIT License](LICENSE). ExhibitDay® is a registered trademark of ExhibitDay, Inc.; the license does not cover the ExhibitDay name or logo.
