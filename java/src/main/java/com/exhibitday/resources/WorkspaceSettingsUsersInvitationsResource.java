// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.models.User;
import com.exhibitday.models.WorkspaceInvitation;
import com.exhibitday.models.WorkspaceInvitationCreated;
import com.exhibitday.models.WorkspaceInvitationInfo;
import com.exhibitday.requests.WorkspaceSettingsUsersInvitationsCreateRequest;
import com.exhibitday.requests.WorkspaceSettingsUsersInvitationsDeleteRequest;
import com.exhibitday.requests.WorkspaceSettingsUsersInvitationsGetRequest;
import com.exhibitday.requests.WorkspaceSettingsUsersInvitationsListRequest;
import com.exhibitday.requests.WorkspaceSettingsUsersInvitationsResendRequest;
import java.util.Map;

/** Calls for workspace settings users invitations. */
public final class WorkspaceSettingsUsersInvitationsResource {
    private final Transport transport;

    WorkspaceSettingsUsersInvitationsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Single Open Workspace Invitation by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#get-v1-workspace_settings-users-invitations-info">API reference</a>
     */
    public WorkspaceInvitationInfo get(long id) { return get(id, new WorkspaceSettingsUsersInvitationsGetRequest()); }

    /**
     * Retrieve a Single Open Workspace Invitation by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#get-v1-workspace_settings-users-invitations-info">API reference</a>
     */
    public WorkspaceInvitationInfo get(long id, WorkspaceSettingsUsersInvitationsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/workspace_settings/users/invitations/info", Call.Retry.SAFE).query(query), Transport.type(WorkspaceInvitationInfo.class));
    }

    /**
     * Retrieve Open Workspace Invitations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#get-v1-workspace_settings-users-invitations">API reference</a>
     */
    public Page<WorkspaceInvitation> list() { return list(new WorkspaceSettingsUsersInvitationsListRequest()); }

    /**
     * Retrieve Open Workspace Invitations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#get-v1-workspace_settings-users-invitations">API reference</a>
     */
    public Page<WorkspaceInvitation> list(WorkspaceSettingsUsersInvitationsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/workspace_settings/users/invitations", Call.Retry.SAFE).query(query), Transport.page(WorkspaceInvitation.class));
    }

    /**
     * Retrieve Open Workspace Invitations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#get-v1-workspace_settings-users-invitations">API reference</a>
     */
    public Iterable<WorkspaceInvitation> listAll() { return listAll(new WorkspaceSettingsUsersInvitationsListRequest()); }

    /**
     * Retrieve Open Workspace Invitations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#get-v1-workspace_settings-users-invitations">API reference</a>
     */
    public Iterable<WorkspaceInvitation> listAll(WorkspaceSettingsUsersInvitationsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<WorkspaceInvitation>>send(new Call("GET", "/v1/workspace_settings/users/invitations", Call.Retry.SAFE).query(values), Transport.page(WorkspaceInvitation.class)), query, 100);
    }

    /**
     * Invite a User to Your Workspace.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#post-v1-workspace_settings-users-invitations">API reference</a>
     */
    public WorkspaceInvitationCreated create(WorkspaceSettingsUsersInvitationsCreateRequest request) { return create(request, null); }

    /**
     * Invite a User to Your Workspace. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#post-v1-workspace_settings-users-invitations">API reference</a>
     */
    public WorkspaceInvitationCreated create(WorkspaceSettingsUsersInvitationsCreateRequest request, String idempotencyKey) {
        request.require("email", "workspace_role_id");
        return transport.send(new Call("POST", "/v1/workspace_settings/users/invitations", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(WorkspaceInvitationCreated.class));
    }

    /**
     * Revoke a Pending Workspace Invitation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#delete-v1-workspace_settings-users-invitations">API reference</a>
     */
    public StatusResponse delete(long id) { return delete(id, new WorkspaceSettingsUsersInvitationsDeleteRequest()); }

    /**
     * Revoke a Pending Workspace Invitation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#delete-v1-workspace_settings-users-invitations">API reference</a>
     */
    public StatusResponse delete(long id, WorkspaceSettingsUsersInvitationsDeleteRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/workspace_settings/users/invitations", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Re-send a Workspace Invitation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=user-invitations#post-v1-workspace_settings-users-invitations-resend">API reference</a>
     */
    public WorkspaceInvitationInfo resend(WorkspaceSettingsUsersInvitationsResendRequest request) {
        request.require("id");
        return transport.send(new Call("POST", "/v1/workspace_settings/users/invitations/resend", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(WorkspaceInvitationInfo.class));
    }
}
