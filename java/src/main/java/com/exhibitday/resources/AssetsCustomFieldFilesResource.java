// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.Asset;
import com.exhibitday.models.CustomFieldFileAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.AssetsCustomFieldFilesReplaceRequest;
import com.exhibitday.requests.AssetsCustomFieldFilesUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for assets custom field files. */
public final class AssetsCustomFieldFilesResource {
    private final Transport transport;

    AssetsCustomFieldFilesResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve an Asset Custom File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-custom_fields-file_attachment">API reference</a>
     */
    public CustomFieldFileAttachment get(long assetId, String fieldName) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("asset_id", assetId);
        query.put("field_name", fieldName);
        return transport.send(new Call("GET", "/v1/assets/custom_fields/file_attachment", Call.Retry.SAFE).query(query), Transport.type(CustomFieldFileAttachment.class));
    }

    /**
     * Add an Asset Custom File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-custom_fields-file_attachment">API reference</a>
     */
    public CustomFieldFileAttachment upload(AssetsCustomFieldFilesUploadRequest request) { return upload(request, null); }

    /**
     * Add an Asset Custom File Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-custom_fields-file_attachment">API reference</a>
     */
    public CustomFieldFileAttachment upload(AssetsCustomFieldFilesUploadRequest request, String idempotencyKey) {
        request.require("asset_id", "field_name", "file");
        return transport.send(new Call("POST", "/v1/assets/custom_fields/file_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(CustomFieldFileAttachment.class));
    }

    /**
     * Replace an Asset Custom File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#patch-v1-assets-custom_fields-file_attachment">API reference</a>
     */
    public CustomFieldFileAttachment replace(AssetsCustomFieldFilesReplaceRequest request) {
        request.require("asset_id", "field_name", "file");
        return transport.send(new Call("PATCH", "/v1/assets/custom_fields/file_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(CustomFieldFileAttachment.class));
    }

    /**
     * Remove an Asset Custom File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#delete-v1-assets-custom_fields-file_attachment">API reference</a>
     */
    public StatusResponse delete(long assetId, String fieldName) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("asset_id", assetId);
        query.put("field_name", fieldName);
        return transport.send(new Call("DELETE", "/v1/assets/custom_fields/file_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download an Asset Custom File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-custom_fields-file_attachment-download">API reference</a>
     */
    public DownloadedFile download(long assetId, String fieldName) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("asset_id", assetId);
        query.put("field_name", fieldName);
        return transport.download(new Call("GET", "/v1/assets/custom_fields/file_attachment/download", Call.Retry.SAFE).query(query));
    }
}
