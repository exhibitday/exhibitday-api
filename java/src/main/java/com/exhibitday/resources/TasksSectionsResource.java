// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.models.Task;
import com.exhibitday.models.TaskSectionDetail;
import com.exhibitday.requests.TasksSectionsCreateRequest;
import com.exhibitday.requests.TasksSectionsDeleteRequest;
import com.exhibitday.requests.TasksSectionsGetRequest;
import com.exhibitday.requests.TasksSectionsListRequest;
import com.exhibitday.requests.TasksSectionsUpdateRequest;
import java.util.Map;

/** Calls for tasks sections. */
public final class TasksSectionsResource {
    private final Transport transport;

    TasksSectionsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Single Task Section by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections-info">API reference</a>
     */
    public TaskSectionDetail get(long id) { return get(id, new TasksSectionsGetRequest()); }

    /**
     * Retrieve a Single Task Section by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections-info">API reference</a>
     */
    public TaskSectionDetail get(long id, TasksSectionsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/tasks/sections/info", Call.Retry.SAFE).query(query), Transport.type(TaskSectionDetail.class));
    }

    /**
     * Retrieve Task Sections.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections">API reference</a>
     */
    public Page<TaskSectionDetail> list() { return list(new TasksSectionsListRequest()); }

    /**
     * Retrieve Task Sections.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections">API reference</a>
     */
    public Page<TaskSectionDetail> list(TasksSectionsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/tasks/sections", Call.Retry.SAFE).query(query), Transport.page(TaskSectionDetail.class));
    }

    /**
     * Retrieve Task Sections. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections">API reference</a>
     */
    public Iterable<TaskSectionDetail> listAll() { return listAll(new TasksSectionsListRequest()); }

    /**
     * Retrieve Task Sections. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections">API reference</a>
     */
    public Iterable<TaskSectionDetail> listAll(TasksSectionsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<TaskSectionDetail>>send(new Call("GET", "/v1/tasks/sections", Call.Retry.SAFE).query(values), Transport.page(TaskSectionDetail.class)), query, 100);
    }

    /**
     * Add a Task Section.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-sections">API reference</a>
     */
    public TaskSectionDetail create(TasksSectionsCreateRequest request) { return create(request, null); }

    /**
     * Add a Task Section. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-sections">API reference</a>
     */
    public TaskSectionDetail create(TasksSectionsCreateRequest request, String idempotencyKey) {
        request.require("event_id", "name");
        return transport.send(new Call("POST", "/v1/tasks/sections", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(TaskSectionDetail.class));
    }

    /**
     * Update a Task Section.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#patch-v1-tasks-sections">API reference</a>
     */
    public StatusResponse update(TasksSectionsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/tasks/sections", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Task Section.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks-sections">API reference</a>
     */
    public StatusResponse delete(long id) { return delete(id, new TasksSectionsDeleteRequest()); }

    /**
     * Delete a Task Section.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks-sections">API reference</a>
     */
    public StatusResponse delete(long id, TasksSectionsDeleteRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/tasks/sections", Call.Retry.NOT_SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
