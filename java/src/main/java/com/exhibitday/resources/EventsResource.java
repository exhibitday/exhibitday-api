// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.models.EventCopyResult;
import com.exhibitday.models.EventLite;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsCopyRequest;
import com.exhibitday.requests.EventsCreateRequest;
import com.exhibitday.requests.EventsGetRequest;
import com.exhibitday.requests.EventsListLitesRequest;
import com.exhibitday.requests.EventsListRequest;
import com.exhibitday.requests.EventsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events. */
public final class EventsResource {
    private final Transport transport;
    private final EventsDatesResource dates;
    private final EventsBinderResource binder;
    private final EventsAttachmentsResource attachments;
    private final EventsCustomFieldFilesResource customFieldFiles;
    private final EventsInformationFilesResource informationFiles;
    private final EventsBoothInvoiceResource boothInvoice;
    private final EventsBoothServicesResource boothServices;
    private final EventsStaffResource staff;
    private final EventsTravelReservationsResource travelReservations;
    private final EventsGiveawaysResource giveaways;
    private final EventsShipmentsResource shipments;
    private final EventsSponsorshipsResource sponsorships;
    private final EventsPlaybookActivitiesResource playbookActivities;
    private final EventsPlaybookActivityCostsResource playbookActivityCosts;
    private final EventsMiscExpensesCreditsResource miscExpensesCredits;
    private final EventsObjectivesResource objectives;
    private final EventsLogsResource logs;

    EventsResource(Transport transport) {
        this.transport = transport;
        this.dates = new EventsDatesResource(transport);
        this.binder = new EventsBinderResource(transport);
        this.attachments = new EventsAttachmentsResource(transport);
        this.customFieldFiles = new EventsCustomFieldFilesResource(transport);
        this.informationFiles = new EventsInformationFilesResource(transport);
        this.boothInvoice = new EventsBoothInvoiceResource(transport);
        this.boothServices = new EventsBoothServicesResource(transport);
        this.staff = new EventsStaffResource(transport);
        this.travelReservations = new EventsTravelReservationsResource(transport);
        this.giveaways = new EventsGiveawaysResource(transport);
        this.shipments = new EventsShipmentsResource(transport);
        this.sponsorships = new EventsSponsorshipsResource(transport);
        this.playbookActivities = new EventsPlaybookActivitiesResource(transport);
        this.playbookActivityCosts = new EventsPlaybookActivityCostsResource(transport);
        this.miscExpensesCredits = new EventsMiscExpensesCreditsResource(transport);
        this.objectives = new EventsObjectivesResource(transport);
        this.logs = new EventsLogsResource(transport);
    }

    public EventsDatesResource dates() { return dates; }

    public EventsBinderResource binder() { return binder; }

    public EventsAttachmentsResource attachments() { return attachments; }

    public EventsCustomFieldFilesResource customFieldFiles() { return customFieldFiles; }

    public EventsInformationFilesResource informationFiles() { return informationFiles; }

    public EventsBoothInvoiceResource boothInvoice() { return boothInvoice; }

    public EventsBoothServicesResource boothServices() { return boothServices; }

    public EventsStaffResource staff() { return staff; }

    public EventsTravelReservationsResource travelReservations() { return travelReservations; }

    public EventsGiveawaysResource giveaways() { return giveaways; }

    public EventsShipmentsResource shipments() { return shipments; }

    public EventsSponsorshipsResource sponsorships() { return sponsorships; }

    public EventsPlaybookActivitiesResource playbookActivities() { return playbookActivities; }

    public EventsPlaybookActivityCostsResource playbookActivityCosts() { return playbookActivityCosts; }

    public EventsMiscExpensesCreditsResource miscExpensesCredits() { return miscExpensesCredits; }

    public EventsObjectivesResource objectives() { return objectives; }

    public EventsLogsResource logs() { return logs; }

    /**
     * Retrieve a Single Event by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-info">API reference</a>
     */
    public Event get(long id) { return get(id, new EventsGetRequest()); }

    /**
     * Retrieve a Single Event by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-info">API reference</a>
     */
    public Event get(long id, EventsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/info", Call.Retry.SAFE).query(query), Transport.type(Event.class));
    }

    /**
     * Retrieve Events.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events">API reference</a>
     */
    public Page<Event> list() { return list(new EventsListRequest()); }

    /**
     * Retrieve Events.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events">API reference</a>
     */
    public Page<Event> list(EventsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events", Call.Retry.SAFE).query(query), Transport.page(Event.class));
    }

    /**
     * Retrieve Events. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events">API reference</a>
     */
    public Iterable<Event> listAll() { return listAll(new EventsListRequest()); }

    /**
     * Retrieve Events. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events">API reference</a>
     */
    public Iterable<Event> listAll(EventsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<Event>>send(new Call("GET", "/v1/events", Call.Retry.SAFE).query(values), Transport.page(Event.class)), query, 100);
    }

    /**
     * Retrieve Events (shorter records).
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events">API reference</a>
     */
    public Page<EventLite> listLites() { return listLites(new EventsListLitesRequest()); }

    /**
     * Retrieve Events (shorter records).
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events">API reference</a>
     */
    public Page<EventLite> listLites(EventsListLitesRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("$return_event_lites", true);
        return transport.send(new Call("GET", "/v1/events", Call.Retry.SAFE).query(query), Transport.page(EventLite.class));
    }

    /**
     * Retrieve Events (shorter records). Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events">API reference</a>
     */
    public Iterable<EventLite> listAllLites() { return listAllLites(new EventsListLitesRequest()); }

    /**
     * Retrieve Events (shorter records). Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events">API reference</a>
     */
    public Iterable<EventLite> listAllLites(EventsListLitesRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("$return_event_lites", true);
        return Transport.pages(values -> transport.<Page<EventLite>>send(new Call("GET", "/v1/events", Call.Retry.SAFE).query(values), Transport.page(EventLite.class)), query, 100);
    }

    /**
     * Add an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events">API reference</a>
     */
    public Event create(EventsCreateRequest request) { return create(request, null); }

    /**
     * Add an Event. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events">API reference</a>
     */
    public Event create(EventsCreateRequest request, String idempotencyKey) {
        request.require("name", "start_date", "end_date");
        return transport.send(new Call("POST", "/v1/events", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(Event.class));
    }

    /**
     * Update an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events">API reference</a>
     */
    public StatusResponse update(EventsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events", Call.Retry.NOT_SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Copy an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-copy">API reference</a>
     */
    public EventCopyResult copy(EventsCopyRequest request) { return copy(request, null); }

    /**
     * Copy an Event. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-copy">API reference</a>
     */
    public EventCopyResult copy(EventsCopyRequest request, String idempotencyKey) {
        request.require("event_id");
        return transport.send(new Call("POST", "/v1/events/copy", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(EventCopyResult.class));
    }
}
