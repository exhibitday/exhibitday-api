// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.models.Task;
import com.exhibitday.models.TaskImportResult;
import com.exhibitday.models.TaskLite;
import com.exhibitday.requests.TasksCreateRequest;
import com.exhibitday.requests.TasksGetRequest;
import com.exhibitday.requests.TasksImportFromEventRequest;
import com.exhibitday.requests.TasksListLitesRequest;
import com.exhibitday.requests.TasksListRequest;
import com.exhibitday.requests.TasksUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for tasks. */
public final class TasksResource {
    private final Transport transport;
    private final TasksSectionsResource sections;
    private final TasksAttachmentsResource attachments;
    private final TasksCommentsResource comments;
    private final TasksHistoryResource history;

    TasksResource(Transport transport) {
        this.transport = transport;
        this.sections = new TasksSectionsResource(transport);
        this.attachments = new TasksAttachmentsResource(transport);
        this.comments = new TasksCommentsResource(transport);
        this.history = new TasksHistoryResource(transport);
    }

    public TasksSectionsResource sections() { return sections; }

    public TasksAttachmentsResource attachments() { return attachments; }

    public TasksCommentsResource comments() { return comments; }

    public TasksHistoryResource history() { return history; }

    /**
     * Retrieve a Single Task by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-info">API reference</a>
     */
    public Task get(long id) { return get(id, new TasksGetRequest()); }

    /**
     * Retrieve a Single Task by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-info">API reference</a>
     */
    public Task get(long id, TasksGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/tasks/info", Call.Retry.SAFE).query(query), Transport.type(Task.class));
    }

    /**
     * Retrieve Tasks.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks">API reference</a>
     */
    public Page<Task> list() { return list(new TasksListRequest()); }

    /**
     * Retrieve Tasks.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks">API reference</a>
     */
    public Page<Task> list(TasksListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/tasks", Call.Retry.SAFE).query(query), Transport.page(Task.class));
    }

    /**
     * Retrieve Tasks. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks">API reference</a>
     */
    public Iterable<Task> listAll() { return listAll(new TasksListRequest()); }

    /**
     * Retrieve Tasks. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks">API reference</a>
     */
    public Iterable<Task> listAll(TasksListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<Task>>send(new Call("GET", "/v1/tasks", Call.Retry.SAFE).query(values), Transport.page(Task.class)), query, 100);
    }

    /**
     * Retrieve Tasks (shorter records).
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks">API reference</a>
     */
    public Page<TaskLite> listLites() { return listLites(new TasksListLitesRequest()); }

    /**
     * Retrieve Tasks (shorter records).
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks">API reference</a>
     */
    public Page<TaskLite> listLites(TasksListLitesRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("$return_task_lites", true);
        return transport.send(new Call("GET", "/v1/tasks", Call.Retry.SAFE).query(query), Transport.page(TaskLite.class));
    }

    /**
     * Retrieve Tasks (shorter records). Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks">API reference</a>
     */
    public Iterable<TaskLite> listAllLites() { return listAllLites(new TasksListLitesRequest()); }

    /**
     * Retrieve Tasks (shorter records). Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks">API reference</a>
     */
    public Iterable<TaskLite> listAllLites(TasksListLitesRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("$return_task_lites", true);
        return Transport.pages(values -> transport.<Page<TaskLite>>send(new Call("GET", "/v1/tasks", Call.Retry.SAFE).query(values), Transport.page(TaskLite.class)), query, 100);
    }

    /**
     * Add a Task.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks">API reference</a>
     */
    public Task create(TasksCreateRequest request) { return create(request, null); }

    /**
     * Add a Task. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks">API reference</a>
     */
    public Task create(TasksCreateRequest request, String idempotencyKey) {
        request.require("name");
        return transport.send(new Call("POST", "/v1/tasks", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(Task.class));
    }

    /**
     * Update a Task.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#patch-v1-tasks">API reference</a>
     */
    public StatusResponse update(TasksUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/tasks", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Task.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/tasks", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Copy Tasks from Another Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-import_from_event">API reference</a>
     */
    public TaskImportResult importFromEvent(TasksImportFromEventRequest request) { return importFromEvent(request, null); }

    /**
     * Copy Tasks from Another Event. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-import_from_event">API reference</a>
     */
    public TaskImportResult importFromEvent(TasksImportFromEventRequest request, String idempotencyKey) {
        request.require("source_event_id", "event_id");
        return transport.send(new Call("POST", "/v1/tasks/import_from_event", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(TaskImportResult.class));
    }
}
