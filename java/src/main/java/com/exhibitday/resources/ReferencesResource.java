// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Asset;
import com.exhibitday.models.AssetCustomFieldDefinition;
import com.exhibitday.models.BoothServiceTypeDefinition;
import com.exhibitday.models.Cost;
import com.exhibitday.models.CostCenter;
import com.exhibitday.models.Event;
import com.exhibitday.models.EventAttendeeRoleDefinition;
import com.exhibitday.models.EventCostType;
import com.exhibitday.models.EventParticipationType;
import com.exhibitday.models.EventTabDefinition;
import com.exhibitday.models.IdValuePair;
import com.exhibitday.models.ObjectiveTypeDefinition;
import com.exhibitday.models.PaymentStatusReference;
import com.exhibitday.models.PermissionOrContentRestriction;
import com.exhibitday.models.PlaybookActivityTypeDefinition;
import com.exhibitday.models.RelatedItemTypeDefinition;
import com.exhibitday.models.Shipment;
import com.exhibitday.models.ShipmentCarrierDefinition;
import com.exhibitday.models.ShipmentComponentTypeDefinition;
import com.exhibitday.models.TravelReservationTypeDefinition;
import com.exhibitday.models.User;
import com.exhibitday.models.WorkspaceCustomEventFieldSetting;
import com.exhibitday.models.WorkspaceInfo;
import com.exhibitday.requests.ReferencesAssetCustomFieldsRequest;
import com.exhibitday.requests.ReferencesEventCustomFieldsRequest;
import com.exhibitday.requests.ReferencesUsersAndResourcesRequest;
import java.util.List;
import java.util.Map;

/** Calls for references. */
public final class ReferencesResource {
    private final Transport transport;

    ReferencesResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Workspace Info.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-workspace_info">API reference</a>
     */
    public WorkspaceInfo workspaceInfo() {
        return transport.send(new Call("GET", "/v1/references/workspace_info", Call.Retry.SAFE), Transport.type(WorkspaceInfo.class));
    }

    /**
     * Related Item Types.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-related_item_types">API reference</a>
     */
    public Page<RelatedItemTypeDefinition> relatedItemTypes() {
        return transport.send(new Call("GET", "/v1/references/related_item_types", Call.Retry.SAFE), Transport.page(RelatedItemTypeDefinition.class));
    }

    /**
     * Users and Resources.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-users_and_resources">API reference</a>
     */
    public Page<User> usersAndResources() { return usersAndResources(new ReferencesUsersAndResourcesRequest()); }

    /**
     * Users and Resources.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-users_and_resources">API reference</a>
     */
    public Page<User> usersAndResources(ReferencesUsersAndResourcesRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/references/users_and_resources", Call.Retry.SAFE).query(query), Transport.page(User.class));
    }

    /**
     * Event Tags.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_tags">API reference</a>
     */
    public Page<String> eventTags() {
        return transport.send(new Call("GET", "/v1/references/event_tags", Call.Retry.SAFE), Transport.page(String.class));
    }

    /**
     * Event Participation Types.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_participation_types">API reference</a>
     */
    public Page<EventParticipationType> eventParticipationTypes() {
        return transport.send(new Call("GET", "/v1/references/event_participation_types", Call.Retry.SAFE), Transport.page(EventParticipationType.class));
    }

    /**
     * Event Start Date Categories.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_start_date_categories">API reference</a>
     */
    public List<IdValuePair> eventStartDateCategories() {
        return transport.send(new Call("GET", "/v1/references/event_start_date_categories", Call.Retry.SAFE), Transport.list(IdValuePair.class));
    }

    /**
     * Event Custom Fields.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_custom_fields">API reference</a>
     */
    public Page<WorkspaceCustomEventFieldSetting> eventCustomFields() { return eventCustomFields(new ReferencesEventCustomFieldsRequest()); }

    /**
     * Event Custom Fields.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_custom_fields">API reference</a>
     */
    public Page<WorkspaceCustomEventFieldSetting> eventCustomFields(ReferencesEventCustomFieldsRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/references/event_custom_fields", Call.Retry.SAFE).query(query), Transport.page(WorkspaceCustomEventFieldSetting.class));
    }

    /**
     * Filterable Event Custom Fields.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-filterable_event_custom_fields">API reference</a>
     */
    public List<IdValuePair> filterableEventCustomFields() {
        return transport.send(new Call("GET", "/v1/references/filterable_event_custom_fields", Call.Retry.SAFE), Transport.list(IdValuePair.class));
    }

    /**
     * Event Attendee Roles.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_attendee_roles">API reference</a>
     */
    public Page<EventAttendeeRoleDefinition> eventAttendeeRoles() {
        return transport.send(new Call("GET", "/v1/references/event_attendee_roles", Call.Retry.SAFE), Transport.page(EventAttendeeRoleDefinition.class));
    }

    /**
     * Booth Service Types.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-booth_service_types">API reference</a>
     */
    public Page<BoothServiceTypeDefinition> boothServiceTypes() {
        return transport.send(new Call("GET", "/v1/references/booth_service_types", Call.Retry.SAFE), Transport.page(BoothServiceTypeDefinition.class));
    }

    /**
     * Playbook Activity Types.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-playbook_activity_types">API reference</a>
     */
    public Page<PlaybookActivityTypeDefinition> playbookActivityTypes() {
        return transport.send(new Call("GET", "/v1/references/playbook_activity_types", Call.Retry.SAFE), Transport.page(PlaybookActivityTypeDefinition.class));
    }

    /**
     * Travel Reservation Types.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-travel_reservation_types">API reference</a>
     */
    public Page<TravelReservationTypeDefinition> travelReservationTypes() {
        return transport.send(new Call("GET", "/v1/references/travel_reservation_types", Call.Retry.SAFE), Transport.page(TravelReservationTypeDefinition.class));
    }

    /**
     * Shipment Carriers.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-shipment_carriers">API reference</a>
     */
    public Page<ShipmentCarrierDefinition> shipmentCarriers() {
        return transport.send(new Call("GET", "/v1/references/shipment_carriers", Call.Retry.SAFE), Transport.page(ShipmentCarrierDefinition.class));
    }

    /**
     * Shipment Component Types.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-shipment_component_types">API reference</a>
     */
    public Page<ShipmentComponentTypeDefinition> shipmentComponentTypes() {
        return transport.send(new Call("GET", "/v1/references/shipment_component_types", Call.Retry.SAFE), Transport.page(ShipmentComponentTypeDefinition.class));
    }

    /**
     * Event Tabs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_tabs">API reference</a>
     */
    public Page<EventTabDefinition> eventTabs() {
        return transport.send(new Call("GET", "/v1/references/event_tabs", Call.Retry.SAFE), Transport.page(EventTabDefinition.class));
    }

    /**
     * Objective Types.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-objective_types">API reference</a>
     */
    public Page<ObjectiveTypeDefinition> objectiveTypes() {
        return transport.send(new Call("GET", "/v1/references/objective_types", Call.Retry.SAFE), Transport.page(ObjectiveTypeDefinition.class));
    }

    /**
     * Event Cost Types.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_cost_types">API reference</a>
     */
    public Page<EventCostType> eventCostTypes() {
        return transport.send(new Call("GET", "/v1/references/event_cost_types", Call.Retry.SAFE), Transport.page(EventCostType.class));
    }

    /**
     * Cost Centers.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-cost_centers">API reference</a>
     */
    public List<CostCenter> costCenters() {
        return transport.send(new Call("GET", "/v1/references/cost_centers", Call.Retry.SAFE), Transport.list(CostCenter.class));
    }

    /**
     * Budget Years.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-budget_years">API reference</a>
     */
    public List<IdValuePair> budgetYears() {
        return transport.send(new Call("GET", "/v1/references/budget_years", Call.Retry.SAFE), Transport.list(IdValuePair.class));
    }

    /**
     * Payment Statuses.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-payment_statuses">API reference</a>
     */
    public Page<PaymentStatusReference> paymentStatuses() {
        return transport.send(new Call("GET", "/v1/references/payment_statuses", Call.Retry.SAFE), Transport.page(PaymentStatusReference.class));
    }

    /**
     * Asset Custom Fields.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-asset_custom_fields">API reference</a>
     */
    public Page<AssetCustomFieldDefinition> assetCustomFields() { return assetCustomFields(new ReferencesAssetCustomFieldsRequest()); }

    /**
     * Asset Custom Fields.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-asset_custom_fields">API reference</a>
     */
    public Page<AssetCustomFieldDefinition> assetCustomFields(ReferencesAssetCustomFieldsRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/references/asset_custom_fields", Call.Retry.SAFE).query(query), Transport.page(AssetCustomFieldDefinition.class));
    }

    /**
     * Permissions and Content Restrictions.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-permissions_and_content_restrictions">API reference</a>
     */
    public Page<PermissionOrContentRestriction> permissionsAndContentRestrictions() {
        return transport.send(new Call("GET", "/v1/references/permissions_and_content_restrictions", Call.Retry.SAFE), Transport.page(PermissionOrContentRestriction.class));
    }
}
