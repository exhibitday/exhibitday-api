// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.Asset;
import com.exhibitday.models.AssetImageGalleryWithRecordRevision;
import com.exhibitday.models.AssetImageInfo;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.AssetsImagesDeleteRequest;
import com.exhibitday.requests.AssetsImagesReorderRequest;
import com.exhibitday.requests.AssetsImagesUploadRequest;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Calls for assets images. */
public final class AssetsImagesResource {
    private final Transport transport;

    AssetsImagesResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve All Asset Images.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=images#get-v1-assets-images">API reference</a>
     */
    public List<AssetImageInfo> list(long assetId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("asset_id", assetId);
        return transport.send(new Call("GET", "/v1/assets/images", Call.Retry.SAFE).query(query), Transport.list(AssetImageInfo.class));
    }

    /**
     * Retrieve an Asset's images with the revision needed to reorder them safely.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=images#get-v1-assets-images">API reference</a>
     */
    public AssetImageGalleryWithRecordRevision getGallery(long assetId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("asset_id", assetId);
        query.put("$include_record_revision", true);
        return transport.send(new Call("GET", "/v1/assets/images", Call.Retry.SAFE).query(query), Transport.type(AssetImageGalleryWithRecordRevision.class));
    }

    /**
     * Add an Asset Image.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=images#post-v1-assets-images">API reference</a>
     */
    public AssetImageInfo upload(AssetsImagesUploadRequest request) { return upload(request, null); }

    /**
     * Add an Asset Image. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=images#post-v1-assets-images">API reference</a>
     */
    public AssetImageInfo upload(AssetsImagesUploadRequest request, String idempotencyKey) {
        request.require("asset_id", "file");
        return transport.send(new Call("POST", "/v1/assets/images", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(AssetImageInfo.class));
    }

    /**
     * Delete an Asset Image.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=images#delete-v1-assets-images">API reference</a>
     */
    public StatusResponse delete(long assetId, String imageFilename) { return delete(assetId, imageFilename, new AssetsImagesDeleteRequest()); }

    /**
     * Delete an Asset Image.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=images#delete-v1-assets-images">API reference</a>
     */
    public StatusResponse delete(long assetId, String imageFilename, AssetsImagesDeleteRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_id", assetId);
        query.put("image_filename", imageFilename);
        return transport.send(new Call("DELETE", "/v1/assets/images", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Reorder Asset Images.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=images#patch-v1-assets-images-order">API reference</a>
     */
    public StatusResponse reorder(AssetsImagesReorderRequest request) {
        request.require("asset_id", "image_filenames");
        return transport.send(new Call("PATCH", "/v1/assets/images/order", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Download an Asset Image.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=images#get-v1-assets-images-download">API reference</a>
     */
    public DownloadedFile download(long assetId, String imageFilename) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("asset_id", assetId);
        query.put("image_filename", imageFilename);
        return transport.download(new Call("GET", "/v1/assets/images/download", Call.Retry.SAFE).query(query));
    }
}
