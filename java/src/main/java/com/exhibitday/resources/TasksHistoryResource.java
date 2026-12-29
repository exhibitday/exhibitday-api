// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Task;
import com.exhibitday.models.WorkspaceLog;
import com.exhibitday.requests.TasksHistoryListRequest;
import java.util.Map;

/** Calls for tasks history. */
public final class TasksHistoryResource {
    private final Transport transport;

    TasksHistoryResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Task's Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=logs#get-v1-tasks-history">API reference</a>
     */
    public Page<WorkspaceLog> list(long taskId) { return list(taskId, new TasksHistoryListRequest()); }

    /**
     * Retrieve a Task's Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=logs#get-v1-tasks-history">API reference</a>
     */
    public Page<WorkspaceLog> list(long taskId, TasksHistoryListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("task_id", taskId);
        return transport.send(new Call("GET", "/v1/tasks/history", Call.Retry.SAFE).query(query), Transport.page(WorkspaceLog.class));
    }

    /**
     * Retrieve a Task's Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=logs#get-v1-tasks-history">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(long taskId) { return listAll(taskId, new TasksHistoryListRequest()); }

    /**
     * Retrieve a Task's Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=2&amp;topic=logs#get-v1-tasks-history">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(long taskId, TasksHistoryListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("task_id", taskId);
        return Transport.pages(values -> transport.<Page<WorkspaceLog>>send(new Call("GET", "/v1/tasks/history", Call.Retry.SAFE).query(values), Transport.page(WorkspaceLog.class)), query, 100);
    }
}
