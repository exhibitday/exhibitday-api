// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.models.EventCost;
import com.exhibitday.requests.FinancialsEventCostsListRequest;
import java.util.Map;

/** Calls for financials event costs. */
public final class FinancialsEventCostsResource {
    private final Transport transport;

    FinancialsEventCostsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Event Costs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=event-costs#get-v1-financials-event_costs">API reference</a>
     */
    public Page<EventCost> list() { return list(new FinancialsEventCostsListRequest()); }

    /**
     * Retrieve Event Costs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=event-costs#get-v1-financials-event_costs">API reference</a>
     */
    public Page<EventCost> list(FinancialsEventCostsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/financials/event_costs", Call.Retry.SAFE).query(query), Transport.page(EventCost.class));
    }

    /**
     * Retrieve Event Costs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=event-costs#get-v1-financials-event_costs">API reference</a>
     */
    public Iterable<EventCost> listAll() { return listAll(new FinancialsEventCostsListRequest()); }

    /**
     * Retrieve Event Costs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=event-costs#get-v1-financials-event_costs">API reference</a>
     */
    public Iterable<EventCost> listAll(FinancialsEventCostsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<EventCost>>send(new Call("GET", "/v1/financials/event_costs", Call.Retry.SAFE).query(values), Transport.page(EventCost.class)), query, 100);
    }
}
