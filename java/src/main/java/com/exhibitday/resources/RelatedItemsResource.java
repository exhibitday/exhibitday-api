// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.RelatedItemLink;
import com.exhibitday.models.RelatedItemLinkDetail;
import com.exhibitday.models.RelatedItemsLinkResult;
import com.exhibitday.models.RelatedItemsUnlinkResult;
import com.exhibitday.requests.RelatedItemsCreateRequest;
import com.exhibitday.requests.RelatedItemsListRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for related items. */
public final class RelatedItemsResource {
    private final Transport transport;

    RelatedItemsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Related Item Link.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=related-tasks-and-items#get-v1-related_items-info">API reference</a>
     */
    public RelatedItemLinkDetail get(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/related_items/info", Call.Retry.SAFE).query(query), Transport.type(RelatedItemLinkDetail.class));
    }

    /**
     * Retrieve Related Items.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=related-tasks-and-items#get-v1-related_items">API reference</a>
     */
    public Page<RelatedItemLink> list(long sourceItemTypeId, long sourceItemId) { return list(sourceItemTypeId, sourceItemId, new RelatedItemsListRequest()); }

    /**
     * Retrieve Related Items.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=related-tasks-and-items#get-v1-related_items">API reference</a>
     */
    public Page<RelatedItemLink> list(long sourceItemTypeId, long sourceItemId, RelatedItemsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("source_item_type_id", sourceItemTypeId);
        query.put("source_item_id", sourceItemId);
        return transport.send(new Call("GET", "/v1/related_items", Call.Retry.SAFE).query(query), Transport.page(RelatedItemLink.class));
    }

    /**
     * Retrieve Related Items. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=related-tasks-and-items#get-v1-related_items">API reference</a>
     */
    public Iterable<RelatedItemLink> listAll(long sourceItemTypeId, long sourceItemId) { return listAll(sourceItemTypeId, sourceItemId, new RelatedItemsListRequest()); }

    /**
     * Retrieve Related Items. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=related-tasks-and-items#get-v1-related_items">API reference</a>
     */
    public Iterable<RelatedItemLink> listAll(long sourceItemTypeId, long sourceItemId, RelatedItemsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("source_item_type_id", sourceItemTypeId);
        query.put("source_item_id", sourceItemId);
        return Transport.pages(values -> transport.<Page<RelatedItemLink>>send(new Call("GET", "/v1/related_items", Call.Retry.SAFE).query(values), Transport.page(RelatedItemLink.class)), query, 100);
    }

    /**
     * Link Related Items.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=related-tasks-and-items#post-v1-related_items">API reference</a>
     */
    public RelatedItemsLinkResult create(RelatedItemsCreateRequest request) { return create(request, null); }

    /**
     * Link Related Items. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=related-tasks-and-items#post-v1-related_items">API reference</a>
     */
    public RelatedItemsLinkResult create(RelatedItemsCreateRequest request, String idempotencyKey) {
        request.require("source_item_type_id", "source_item_id", "related_items");
        return transport.send(new Call("POST", "/v1/related_items", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(RelatedItemsLinkResult.class));
    }

    /**
     * Unlink Related Items.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=related-tasks-and-items#delete-v1-related_items">API reference</a>
     */
    public RelatedItemsUnlinkResult delete(String ids) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("ids", ids);
        return transport.send(new Call("DELETE", "/v1/related_items", Call.Retry.SAFE).query(query), Transport.type(RelatedItemsUnlinkResult.class));
    }
}
