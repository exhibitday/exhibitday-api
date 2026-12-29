// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.models.Task;
import com.exhibitday.models.TaskComment;
import com.exhibitday.requests.TasksCommentsCreateRequest;
import com.exhibitday.requests.TasksCommentsGetRequest;
import com.exhibitday.requests.TasksCommentsListRequest;
import com.exhibitday.requests.TasksCommentsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for tasks comments. */
public final class TasksCommentsResource {
    private final Transport transport;

    TasksCommentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Single Task Comment by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#get-v1-tasks-comments-info">API reference</a>
     */
    public TaskComment get(long id) { return get(id, new TasksCommentsGetRequest()); }

    /**
     * Retrieve a Single Task Comment by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#get-v1-tasks-comments-info">API reference</a>
     */
    public TaskComment get(long id, TasksCommentsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/tasks/comments/info", Call.Retry.SAFE).query(query), Transport.type(TaskComment.class));
    }

    /**
     * Retrieve Task Comments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#get-v1-tasks-comments">API reference</a>
     */
    public Page<TaskComment> list() { return list(new TasksCommentsListRequest()); }

    /**
     * Retrieve Task Comments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#get-v1-tasks-comments">API reference</a>
     */
    public Page<TaskComment> list(TasksCommentsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/tasks/comments", Call.Retry.SAFE).query(query), Transport.page(TaskComment.class));
    }

    /**
     * Retrieve Task Comments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#get-v1-tasks-comments">API reference</a>
     */
    public Iterable<TaskComment> listAll() { return listAll(new TasksCommentsListRequest()); }

    /**
     * Retrieve Task Comments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#get-v1-tasks-comments">API reference</a>
     */
    public Iterable<TaskComment> listAll(TasksCommentsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<TaskComment>>send(new Call("GET", "/v1/tasks/comments", Call.Retry.SAFE).query(values), Transport.page(TaskComment.class)), query, 100);
    }

    /**
     * Add a Comment to a Task.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#post-v1-tasks-comments">API reference</a>
     */
    public TaskComment create(TasksCommentsCreateRequest request) { return create(request, null); }

    /**
     * Add a Comment to a Task. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#post-v1-tasks-comments">API reference</a>
     */
    public TaskComment create(TasksCommentsCreateRequest request, String idempotencyKey) {
        request.require("task_id", "comment");
        return transport.send(new Call("POST", "/v1/tasks/comments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(TaskComment.class));
    }

    /**
     * Update a Task Comment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#patch-v1-tasks-comments">API reference</a>
     */
    public StatusResponse update(TasksCommentsUpdateRequest request) {
        request.require("id", "comment");
        return transport.send(new Call("PATCH", "/v1/tasks/comments", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Task Comment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=comments#delete-v1-tasks-comments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/tasks/comments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
