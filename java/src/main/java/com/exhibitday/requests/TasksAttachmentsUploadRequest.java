// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;
import java.util.List;

/** Values for tasks.attachments.upload. */
public final class TasksAttachmentsUploadRequest extends RequestValues {
    /** Required. The ID of the Task, from Retrieve Tasks (GET /v1/tasks) or its add response. */
    public TasksAttachmentsUploadRequest taskId(Long value) { put("task_id", value); return this; }

    public TasksAttachmentsUploadRequest taskId(long value) { put("task_id", value); return this; }

    /** Required. The File Attachments to upload. */
    public TasksAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. The File Attachments to upload. */
    public TasksAttachmentsUploadRequest file(List<FileUpload> value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
