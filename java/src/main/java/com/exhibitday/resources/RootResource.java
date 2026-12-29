// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.SearchResult;
import com.exhibitday.requests.SearchRequest;
import java.util.Map;

/** The calls every client has. */
public abstract class RootResource {
    private final Transport transport;
    private final EventsResource events;
    private final RelatedItemsResource relatedItems;
    private final TasksResource tasks;
    private final AssetsResource assets;
    private final FinancialsResource financials;
    private final ReferencesResource references;
    private final WorkspaceSettingsResource workspaceSettings;

    protected RootResource(Transport transport) {
        this.transport = transport;
        this.events = new EventsResource(transport);
        this.relatedItems = new RelatedItemsResource(transport);
        this.tasks = new TasksResource(transport);
        this.assets = new AssetsResource(transport);
        this.financials = new FinancialsResource(transport);
        this.references = new ReferencesResource(transport);
        this.workspaceSettings = new WorkspaceSettingsResource(transport);
    }

    public EventsResource events() { return events; }

    public RelatedItemsResource relatedItems() { return relatedItems; }

    public TasksResource tasks() { return tasks; }

    public AssetsResource assets() { return assets; }

    public FinancialsResource financials() { return financials; }

    public ReferencesResource references() { return references; }

    public WorkspaceSettingsResource workspaceSettings() { return workspaceSettings; }

    /**
     * Search Events, Tasks, Assets and People.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3&amp;topic=search#get-v1-search">API reference</a>
     */
    public Page<SearchResult> search(String searchText) { return search(searchText, new SearchRequest()); }

    /**
     * Search Events, Tasks, Assets and People.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3&amp;topic=search#get-v1-search">API reference</a>
     */
    public Page<SearchResult> search(String searchText, SearchRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("search_text", searchText);
        return transport.send(new Call("GET", "/v1/search", Call.Retry.SAFE).query(query), Transport.page(SearchResult.class));
    }

    /**
     * Search Events, Tasks, Assets and People. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3&amp;topic=search#get-v1-search">API reference</a>
     */
    public Iterable<SearchResult> searchAll(String searchText) { return searchAll(searchText, new SearchRequest()); }

    /**
     * Search Events, Tasks, Assets and People. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3&amp;topic=search#get-v1-search">API reference</a>
     */
    public Iterable<SearchResult> searchAll(String searchText, SearchRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("search_text", searchText);
        return Transport.pages(values -> transport.<Page<SearchResult>>send(new Call("GET", "/v1/search", Call.Retry.SAFE).query(values), Transport.page(SearchResult.class)), query, 100);
    }
}
