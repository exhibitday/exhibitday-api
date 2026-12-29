// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.StaffEntry;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsStaffCreateRequest;
import com.exhibitday.requests.EventsStaffGetRequest;
import com.exhibitday.requests.EventsStaffListRequest;
import com.exhibitday.requests.EventsStaffUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events staff. */
public final class EventsStaffResource {
    private final Transport transport;
    private final EventsStaffInvoiceResource invoice;
    private final EventsStaffAttachmentsResource attachments;

    EventsStaffResource(Transport transport) {
        this.transport = transport;
        this.invoice = new EventsStaffInvoiceResource(transport);
        this.attachments = new EventsStaffAttachmentsResource(transport);
    }

    public EventsStaffInvoiceResource invoice() { return invoice; }

    public EventsStaffAttachmentsResource attachments() { return attachments; }

    /**
     * Retrieve a Single Attendee / Registration by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff-info">API reference</a>
     */
    public StaffEntry get(long id) { return get(id, new EventsStaffGetRequest()); }

    /**
     * Retrieve a Single Attendee / Registration by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff-info">API reference</a>
     */
    public StaffEntry get(long id, EventsStaffGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/staff/info", Call.Retry.SAFE).query(query), Transport.type(StaffEntry.class));
    }

    /**
     * Retrieve Attendees / Registrations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff">API reference</a>
     */
    public Page<StaffEntry> list() { return list(new EventsStaffListRequest()); }

    /**
     * Retrieve Attendees / Registrations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff">API reference</a>
     */
    public Page<StaffEntry> list(EventsStaffListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events/staff", Call.Retry.SAFE).query(query), Transport.page(StaffEntry.class));
    }

    /**
     * Retrieve Attendees / Registrations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff">API reference</a>
     */
    public Iterable<StaffEntry> listAll() { return listAll(new EventsStaffListRequest()); }

    /**
     * Retrieve Attendees / Registrations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff">API reference</a>
     */
    public Iterable<StaffEntry> listAll(EventsStaffListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<StaffEntry>>send(new Call("GET", "/v1/events/staff", Call.Retry.SAFE).query(values), Transport.page(StaffEntry.class)), query, 100);
    }

    /**
     * Add an Attendee / Registration.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#post-v1-events-staff">API reference</a>
     */
    public StaffEntry create(EventsStaffCreateRequest request) { return create(request, null); }

    /**
     * Add an Attendee / Registration. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#post-v1-events-staff">API reference</a>
     */
    public StaffEntry create(EventsStaffCreateRequest request, String idempotencyKey) {
        request.require("event_id");
        return transport.send(new Call("POST", "/v1/events/staff", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(StaffEntry.class));
    }

    /**
     * Update an Attendee / Registration.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#patch-v1-events-staff">API reference</a>
     */
    public StatusResponse update(EventsStaffUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/staff", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete an Attendee / Registration.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#delete-v1-events-staff">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/staff", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
