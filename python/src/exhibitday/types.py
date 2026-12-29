# Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.

"""The records the API sends and accepts. Each one is a plain dict; these classes describe its keys."""
from __future__ import annotations

import sys
from decimal import Decimal
from typing import Any, List, Optional, Sequence, TypedDict, Union

from ._core import Date

if sys.version_info >= (3, 11):
    from typing import NotRequired
else:
    from typing_extensions import NotRequired


class AccessRoleOption(TypedDict):
    workspace_role_id: int
    workspace_role: Optional[str]
    can_be_set: bool
    default: Optional[str]


class AmountOnlyCost(TypedDict):
    amount: float


class AnnualBudget(TypedDict):
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    id: int
    budget_year: int
    fiscal_start_date: Optional[str]
    fiscal_end_date: Optional[str]
    planned_num_events: int
    actual_num_events: int
    planned_exhibit_amount: float
    planned_sponsorship_amount: float
    allocated_event_amount: float
    actual_exhibit_amount: float
    actual_sponsorship_amount: float
    planned_annual_misc_amount: float
    actual_annual_misc_amount: float
    total_planned_amount: float
    total_actual_amount: float
    variance: float
    notes: Optional[str]
    annual_budget_created_timestamp: str
    annual_budget_last_update_timestamp: str
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class AnnualExpense(TypedDict):
    id: int
    budget_year: int
    description: Optional[str]
    planned_amount: float
    cost: Optional[Cost]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class Asset(TypedDict):
    workspace_id: int
    id: int
    asset_reservation_policy_id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    internal_identifier: Optional[str]
    asset_type_id: int
    make_or_model: Optional[str]
    asset_status_id: int
    asset_status: Optional[str]
    description: Optional[str]
    name: Optional[str]
    default_storage_location_id: Optional[int]
    current_status: Optional[str]
    storage_location_name: Optional[str]
    returns_to_storage: Optional[str]
    storage_location_address_display_name: Optional[str]
    storage_area: Optional[str]
    pull_notes: Optional[str]
    status_message: Optional[str]
    in_progress_reservation_count: int
    quantity_available_in_storage: int
    status_message_expires: Optional[str]
    projected_future_balance: int
    cost: Optional[AmountOnlyCost]
    current_storage_footprint: float
    dimensions_length: Optional[float]
    projected_future_footprint: float
    dimensions_width: Optional[float]
    dimensions_unit: Optional[str]
    dimensions_height: Optional[float]
    volume_unit: Optional[str]
    dimensions_notes: Optional[str]
    has_complete_dimensions: bool
    dimensions_packaged_length: Optional[float]
    dimensions_packaged_width: Optional[float]
    dimensions_packaged_height: Optional[float]
    dimensions_packaged_notes: Optional[str]
    weight: Optional[float]
    weight_notes: Optional[str]
    weight_packaged: Optional[float]
    weight_packaged_notes: Optional[str]
    integration_metadata_field_1: Optional[str]
    integration_metadata_field_2: Optional[str]
    integration_metadata_field_3: Optional[str]
    integration_metadata_field_4: Optional[str]
    integration_metadata_field_5: Optional[str]
    asset_created_timestamp: str
    weight_unit: Optional[str]
    tags: Optional[List[str]]
    optional_accessories: Optional[List[AssetAccessory]]
    custom_fields: Optional[List[AssetCustomField]]
    images: Optional[List[AssetImageMetadata]]
    reservations: Optional[List[AssetReservation]]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class AssetAccessory(TypedDict):
    id: int
    optional_accessory_status_id: int
    optional_accessory_status: Optional[str]
    name: Optional[str]
    description: Optional[str]
    max_quantity: int
    default_quantity: int
    optional_accessory_created_timestamp: str


class AssetAvailability(TypedDict):
    asset_id: int
    asset_type_id: int
    is_advisory: bool
    is_asset_owned_by_this_workspace: bool
    start_date: Optional[str]
    end_date: Optional[str]
    as_of_date: Optional[str]
    asset_reservation_policy_id: Optional[int]
    is_available_under_reservation_policy: Optional[bool]
    overlapping_reservation_count: Optional[int]
    policy_conflict_count: Optional[int]
    is_requested_period_unchanged: Optional[bool]
    quantity_available_in_storage: Optional[int]
    projected_future_balance: Optional[int]
    storage_locations: Optional[List[AssetAvailabilityStorageLocation]]


class AssetAvailabilityStorageLocation(TypedDict):
    id: int
    name: Optional[str]
    address_display_name: Optional[str]
    quantity_available_in_storage: int
    projected_future_balance: int


class AssetCostInput(TypedDict):
    amount: float


class AssetCustomDateTime(TypedDict):
    start_date: Optional[str]
    end_date: Optional[str]
    start_time: Optional[str]
    end_time: Optional[str]
    timezone: Optional[str]
    notes: Optional[str]


class AssetCustomField(TypedDict):
    id: int
    field_type_id: int
    name: Optional[str]
    is_multi_line: bool
    value: Optional[str]
    value_state: Optional[str]
    file: Optional[AssetFileMetadata]
    date_time: Optional[AssetCustomDateTime]
    url: Optional[AssetCustomUrl]


class AssetCustomFieldDefinition(TypedDict):
    id: int
    field_type_id: int
    field_type: Optional[str]
    name: Optional[str]
    is_multi_line: bool
    display_rank: int
    options: Optional[List[str]]
    is_hidden: bool
    is_filterable: bool


class AssetCustomUrl(TypedDict):
    url: Optional[str]
    display_name: Optional[str]


class AssetFileMetadata(TypedDict):
    id: int
    filename: Optional[str]
    description: Optional[str]
    attachment_created_timestamp: str


class AssetImageGalleryWithRecordRevision(TypedDict):
    record_revision: Optional[str]
    images: Optional[List[AssetImageInfo]]


class AssetImageInfo(TypedDict):
    asset_id: int
    image_filename: Optional[str]
    display_rank: int
    image_last_update_timestamp: str


class AssetImageMetadata(TypedDict):
    display_rank: int
    image_filename: Optional[str]
    image_last_update_timestamp: str


class AssetLite(TypedDict):
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    asset_type_id: int
    asset_status_id: int
    asset_status: Optional[str]
    name: Optional[str]
    current_status: Optional[str]
    returns_to_storage: Optional[str]
    in_progress_reservation_count: int
    quantity_available_in_storage: int
    projected_future_balance: int
    current_storage_footprint: float
    projected_future_footprint: float
    dimensions_unit: Optional[str]
    volume_unit: Optional[str]
    has_complete_dimensions: bool


class AssetReservation(TypedDict):
    id: int
    asset_type_id: int
    asset_id: int
    event_id: Optional[int]
    event_name: Optional[str]
    reservation_date: Optional[str]
    return_date: Optional[str]
    storage_location_id: Optional[int]
    quantity_adjustment: Optional[int]
    notes: Optional[str]
    shipping_logistics_id: int
    quantity: int
    is_flagged: bool
    is_starred: bool
    is_checked: bool
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""


class AssetReservationAccessory(TypedDict):
    id: int
    optional_accessory_id: int
    name: Optional[str]
    quantity: int


class AssetReservationAttachment(TypedDict):
    id: int
    filename: Optional[str]
    attachment_created_timestamp: str


class AssetReservationCancellationOptionsResponse(TypedDict):
    asset_type_id: int
    asset_id: int
    reservation_id: int
    is_event_reservation: bool
    can_cancel: bool
    can_choose_inventory_outcome: bool
    is_recorded_history: bool
    suggested_inventory_outcome: Optional[str]
    has_suggested_outcome: bool
    requires_explicit_inventory_outcome: bool
    unavailable_message: Optional[str]
    inventory_outcomes: Optional[List[AssetReservationCancellationOutcome]]
    can_record_return: bool
    suggested_return_quantity: Optional[int]
    suggested_return_date: Optional[str]
    suggested_receiving_storage_location_id: Optional[int]
    receiving_storage_locations: Optional[List[AssetReservationCancellationReceivingLocation]]


class AssetReservationCancellationOutcome(TypedDict):
    value: Optional[str]
    label: Optional[str]
    effect: Optional[str]


class AssetReservationCancellationReceivingLocation(TypedDict):
    id: int
    name: Optional[str]


class AssetReservationDetails(TypedDict):
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    id: int
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    asset_type_id: int
    asset_id: int
    asset_name: Optional[str]
    is_asset_owned_by_this_workspace: bool
    event_id: Optional[int]
    event_name: Optional[str]
    reservation_date: Optional[str]
    return_date: Optional[str]
    storage_location_id: Optional[int]
    storage_location_name: Optional[str]
    quantity: int
    quantity_adjustment: Optional[int]
    is_quantity_editable: bool
    notes: Optional[str]
    shipping_logistics_id: int
    is_flagged: bool
    is_starred: bool
    is_checked: bool
    asset_reservation_created_timestamp: str
    optional_accessories: Optional[List[AssetReservationAccessory]]
    logistical_records: Optional[List[AssetReservationLogisticalRecord]]
    attachments: Optional[List[AssetReservationAttachment]]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class AssetReservationLogisticalRecord(TypedDict):
    id: int
    asset_type_id: int
    reservation_id: int
    asset_id: int
    record_type_id: int
    record_type: Optional[str]
    record_date: Optional[str]
    description: Optional[str]
    logistical_record_created_by: Optional[UserReference]
    logistical_record_created_timestamp: str


class AssetsReservationsOptionalAccessoriesInputItem(TypedDict):
    optional_accessory_id: int
    quantity: int


class BoothService(TypedDict):
    id: int
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    event_id: int
    event_name: Optional[str]
    booth_service_type_id: int
    booth_service_type: Optional[str]
    acquisition_status_id: int
    acquisition_status: Optional[str]
    description: Optional[str]
    notes: Optional[str]
    reserve_by_date: Optional[str]
    order_date: Optional[str]
    order_confirmation_number: Optional[str]
    vendor_name: Optional[str]
    vendor_point_of_contact: Optional[str]
    vendor_phone: Optional[str]
    vendor_email: Optional[str]
    vendor_website_url: Optional[str]
    payment_status_id: int
    payment_status: Optional[PaymentStatusReference]
    payment_due_date: Optional[str]
    next_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    invoice_attachment: Optional[ScopedAttachment]
    cost: Optional[Cost]
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    audio_video: NotRequired[Optional[BoothServiceAudioVideoFields]]
    signage: NotRequired[Optional[BoothServiceSignageFields]]
    flooring: NotRequired[Optional[BoothServiceFlooringFields]]
    floral: NotRequired[Optional[BoothServiceFloralFields]]
    furniture: NotRequired[Optional[BoothServiceFurnitureFields]]
    lead_retrieval: NotRequired[Optional[BoothServiceLeadRetrievalFields]]
    utility: NotRequired[Optional[BoothServiceUtilityFields]]
    material_handling: NotRequired[Optional[BoothServiceMaterialHandlingFields]]
    labor: NotRequired[Optional[BoothServiceLaborFields]]
    meeting_space: NotRequired[Optional[BoothServiceMeetingSpaceFields]]
    catering: NotRequired[Optional[BoothServiceCateringFields]]
    booth_structure: NotRequired[Optional[BoothServiceBoothStructureFields]]
    media: NotRequired[Optional[BoothServiceMediaFields]]
    refrigeration: NotRequired[Optional[BoothServiceRefrigerationFields]]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class BoothServiceAudioVideoFields(TypedDict):
    equipment_services_required: NotRequired[Optional[str]]
    display_screen_requirements: NotRequired[Optional[str]]
    audio_microphone_requirements: NotRequired[Optional[str]]
    playback_source_requirements: NotRequired[Optional[str]]
    mounting_placement_requirements: NotRequired[Optional[str]]
    power_connectivity_requirements: NotRequired[Optional[str]]
    setup_testing_requirements: NotRequired[Optional[str]]


class BoothServiceBoothStructureFields(TypedDict):
    exhibit_structure_type_id: NotRequired[Optional[int]]
    booth_size_footprint: NotRequired[Optional[str]]
    structure_components: NotRequired[Optional[str]]
    configuration_layout_requirements: NotRequired[Optional[str]]
    height_structural_requirements: NotRequired[Optional[str]]
    graphics_included: NotRequired[Optional[bool]]
    flooring_included: NotRequired[Optional[bool]]
    furniture_included: NotRequired[Optional[bool]]
    included_components_services: NotRequired[Optional[str]]
    drawing_rendering_required: NotRequired[Optional[bool]]
    drawing_rendering_due_date: NotRequired[Optional[str]]
    drawing_rendering_approval_status_id: NotRequired[Optional[int]]
    other_structure_requirements: NotRequired[Optional[str]]
    installation_dismantle_coverage_id: NotRequired[Optional[int]]


class BoothServiceCateringFields(TypedDict):
    service_meal_period: NotRequired[Optional[str]]
    food_beverage_menu_requirements: NotRequired[Optional[str]]
    expected_guest_count: NotRequired[Optional[str]]
    service_style: NotRequired[Optional[str]]
    dietary_allergy_requirements: NotRequired[Optional[str]]
    serving_supplies_requirements: NotRequired[Optional[str]]
    equipment_requirements: NotRequired[Optional[str]]
    utility_requirements: NotRequired[Optional[str]]
    service_area_placement: NotRequired[Optional[str]]
    replenishment_service_requirements: NotRequired[Optional[str]]
    service_staff_requirements: NotRequired[Optional[str]]


class BoothServiceFlooringFields(TypedDict):
    flooring_type: NotRequired[Optional[str]]
    color_finish: NotRequired[Optional[str]]
    area_dimensions: NotRequired[Optional[str]]
    padding_required: NotRequired[Optional[bool]]
    edge_transition_requirements: NotRequired[Optional[str]]
    installation_requirements: NotRequired[Optional[str]]
    removal_requirements: NotRequired[Optional[str]]


class BoothServiceFloralFields(TypedDict):
    arrangement_decor_type: NotRequired[Optional[str]]
    quantity: NotRequired[Optional[str]]
    color_theme: NotRequired[Optional[str]]
    placement: NotRequired[Optional[str]]
    container_planter_requirements: NotRequired[Optional[str]]
    refresh_maintenance_requirements: NotRequired[Optional[str]]
    removal_pickup_requirements: NotRequired[Optional[str]]


class BoothServiceFurnitureFields(TypedDict):
    furniture_items_required: NotRequired[Optional[str]]
    dimensions_size: NotRequired[Optional[str]]
    color_finish: NotRequired[Optional[str]]
    placement_area: NotRequired[Optional[str]]
    assembly_placement_requirements: NotRequired[Optional[str]]
    return_pickup_requirements: NotRequired[Optional[str]]


class BoothServiceLaborFields(TypedDict):
    scope_of_work: NotRequired[Optional[str]]
    crew_size: NotRequired[Optional[str]]
    estimated_labor_hours: NotRequired[Optional[str]]
    work_area: NotRequired[Optional[str]]
    skill_classification_requirements: NotRequired[Optional[str]]
    tools_equipment_requirements: NotRequired[Optional[str]]
    special_instructions: NotRequired[Optional[str]]
    work_phase_id: NotRequired[Optional[int]]
    booth_components_materials: NotRequired[Optional[str]]
    specialty_discipline: NotRequired[Optional[str]]
    required_credentials: NotRequired[Optional[str]]
    forklift_type_capacity: NotRequired[Optional[str]]
    operator_included: NotRequired[Optional[bool]]
    lift_material_description: NotRequired[Optional[str]]
    pickup_placement_requirements: NotRequired[Optional[str]]
    service_frequency: NotRequired[Optional[str]]
    transportation_type: NotRequired[Optional[str]]
    people_materials_transported: NotRequired[Optional[str]]
    vehicle_capacity_requirements: NotRequired[Optional[str]]
    pickup_drop_off_requirements: NotRequired[Optional[str]]
    security_service_type: NotRequired[Optional[str]]
    access_coverage_requirements: NotRequired[Optional[str]]
    role_function: NotRequired[Optional[str]]
    skills_qualifications: NotRequired[Optional[str]]
    language_requirements: NotRequired[Optional[str]]
    dress_uniform_requirements: NotRequired[Optional[str]]
    training_briefing_requirements: NotRequired[Optional[str]]
    rigging_scope: NotRequired[Optional[str]]
    suspended_item_structure: NotRequired[Optional[str]]
    number_of_rigging_points: NotRequired[Optional[str]]
    height: NotRequired[Optional[str]]
    motor_hoist_requirements: NotRequired[Optional[str]]
    engineering_drawing_required: NotRequired[Optional[bool]]
    drawing_due_date: NotRequired[Optional[str]]
    approval_status_id: NotRequired[Optional[int]]
    cleaning_services_required: NotRequired[Optional[List[int]]]
    forklift_service_hours: NotRequired[Optional[str]]
    heaviest_load_weight: NotRequired[Optional[str]]
    total_suspended_weight: NotRequired[Optional[str]]


class BoothServiceLeadRetrievalFields(TypedDict):
    provider_platform: NotRequired[Optional[str]]
    device_license_type: NotRequired[Optional[str]]
    number_of_devices_licenses: NotRequired[Optional[str]]
    pickup_delivery_method: NotRequired[Optional[str]]
    training_requirements: NotRequired[Optional[str]]
    data_export_integration_requirements: NotRequired[Optional[str]]
    return_required: NotRequired[Optional[bool]]
    return_deadline: NotRequired[Optional[str]]
    return_drop_off_instructions: NotRequired[Optional[str]]
    app_access_instructions: NotRequired[Optional[str]]


class BoothServiceMaterialHandlingFields(TypedDict):
    material_freight_description: NotRequired[Optional[str]]
    number_of_pieces: NotRequired[Optional[str]]
    estimated_weight: NotRequired[Optional[str]]
    freight_handling_classification: NotRequired[Optional[str]]
    freight_routing_id: NotRequired[Optional[int]]
    empty_container_storage_required: NotRequired[Optional[bool]]
    return_handling_required: NotRequired[Optional[bool]]
    special_equipment_handling_requirements: NotRequired[Optional[str]]
    storage_retrieval_requirements: NotRequired[Optional[str]]


class BoothServiceMediaFields(TypedDict):
    coverage_type_id: NotRequired[Optional[int]]
    coverage_scope_requirements: NotRequired[Optional[str]]
    shot_list_key_moments: NotRequired[Optional[str]]
    estimated_coverage_hours: NotRequired[Optional[float]]
    deliverables: NotRequired[Optional[str]]
    editing_post_production_requirements: NotRequired[Optional[str]]
    delivery_format_resolution: NotRequired[Optional[str]]
    delivery_due_date: NotRequired[Optional[str]]
    usage_licensing_requirements: NotRequired[Optional[str]]
    special_instructions: NotRequired[Optional[str]]


class BoothServiceMeetingSpaceFields(TypedDict):
    room_space_name: NotRequired[Optional[str]]
    capacity: NotRequired[Optional[str]]
    room_setup_seating_arrangement: NotRequired[Optional[str]]
    access_credential_requirements: NotRequired[Optional[str]]
    signage_requirements: NotRequired[Optional[str]]
    other_space_requirements: NotRequired[Optional[str]]
    room_space_location: NotRequired[Optional[str]]
    av_included: NotRequired[Optional[bool]]
    internet_included: NotRequired[Optional[bool]]
    catering_included: NotRequired[Optional[bool]]
    included_services_amenities_details: NotRequired[Optional[str]]


class BoothServiceRefrigerationFields(TypedDict):
    equipment_items_required: NotRequired[Optional[str]]
    capacity_dimension_requirements: NotRequired[Optional[str]]
    temperature_requirements: NotRequired[Optional[str]]
    power_requirements: NotRequired[Optional[str]]
    water_drain_requirements: NotRequired[Optional[str]]
    placement_installation_requirements: NotRequired[Optional[str]]
    delivery_pickup_requirements: NotRequired[Optional[str]]
    return_cleaning_requirements: NotRequired[Optional[str]]


class BoothServiceSignageFields(TypedDict):
    sign_graphic_type: NotRequired[Optional[str]]
    quantity: NotRequired[Optional[str]]
    dimensions: NotRequired[Optional[str]]
    material_finish: NotRequired[Optional[str]]
    placement_location: NotRequired[Optional[str]]
    mounting_installation_requirements: NotRequired[Optional[str]]
    artwork_specifications: NotRequired[Optional[str]]
    artwork_due_date: NotRequired[Optional[str]]
    artwork_status_id: NotRequired[Optional[int]]
    delivery_installation_due_date: NotRequired[Optional[str]]


class BoothServiceTypeDefinition(TypedDict):
    id: int
    name: Optional[str]
    description: Optional[str]
    details_tab_name: Optional[str]


class BoothServiceUtilityFields(TypedDict):
    quantity: NotRequired[Optional[str]]
    service_location: NotRequired[Optional[str]]
    installation_requirements: NotRequired[Optional[str]]
    equipment_served: NotRequired[Optional[str]]
    service_outlet_type: NotRequired[Optional[str]]
    voltage: NotRequired[Optional[str]]
    amperage: NotRequired[Optional[str]]
    distribution_power_requirements: NotRequired[Optional[str]]
    water_service_type: NotRequired[Optional[str]]
    supply_required: NotRequired[Optional[bool]]
    drain_required: NotRequired[Optional[bool]]
    connection_type: NotRequired[Optional[str]]
    number_of_connections: NotRequired[Optional[str]]
    bandwidth_requirement: NotRequired[Optional[str]]
    dedicated_connection_required: NotRequired[Optional[bool]]
    static_ip_required: NotRequired[Optional[bool]]
    public_ip_required: NotRequired[Optional[bool]]
    utility_requirements: NotRequired[Optional[str]]
    supply_connection_requirements: NotRequired[Optional[str]]
    drain_connection_requirements: NotRequired[Optional[str]]
    pressure_flow_requirements: NotRequired[Optional[str]]
    utility_type: NotRequired[Optional[str]]
    twenty_four_hour_power_required: NotRequired[Optional[bool]]
    required_air_pressure: NotRequired[Optional[str]]
    required_airflow: NotRequired[Optional[str]]
    air_supply_requirements: NotRequired[Optional[str]]
    service_power_rating: NotRequired[Optional[str]]
    air_connection_size_type: NotRequired[Optional[str]]


class CopiedEventFileOutcome(TypedDict):
    kind: Optional[str]
    source_record_id: int
    source_file_id: int
    filename: Optional[str]
    status: Optional[str]
    id: Optional[int]
    reason: Optional[str]


class CopiedEventTaskReference(TypedDict):
    source_task_id: int
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""


class Cost(TypedDict):
    amount: float
    cost_center_breakdown: Optional[List[CostCenterBreakdown]]


class CostCenter(TypedDict):
    id: Optional[int]
    name: Optional[str]


class CostCenterBreakdown(TypedDict):
    cost_center_id: Optional[int]
    cost_center: Optional[str]
    charge: float


class CostCenterReportRow(TypedDict):
    cost_center_id: Optional[int]
    cost_center: Optional[str]
    expense_type: Optional[str]
    event_id: Optional[int]
    event_name: Optional[str]
    booth_reservation: float
    booth_services: float
    attendee_registration_and_tickets: float
    travel_reservations: float
    giveaways: float
    shipments: float
    sponsorships: float
    event_activities: float
    misc_expenses_and_credits: float
    total: float


class CostInput(TypedDict):
    amount: NotRequired[float]
    cost_center_breakdown: NotRequired[Sequence[CostInputCostCenterBreakdownItem]]


class CostInputCostCenterBreakdownItem(TypedDict):
    cost_center_id: NotRequired[Optional[int]]
    charge: float
    cost_center: NotRequired[Optional[str]]
    """Optional and read-only: the cost center name a read returns, so a cost can be sent back unchanged. It is ignored; the line is saved by cost_center_id, and a name that doesn't match that cost center is explained in a warning."""


class CreditStatusReference(TypedDict):
    id: int
    name: Optional[str]


class CustomEventFieldReference(TypedDict):
    label: Optional[str]
    value: Optional[str]
    notes: Optional[str]
    field_name: Optional[str]
    field_type: Optional[str]
    field_event_tab: Optional[str]


class CustomFieldFileAttachment(TypedDict):
    field_name: Optional[str]
    field_label: Optional[str]
    is_hidden: bool
    file_attachment: Optional[ScopedAttachment]


class Event(TypedDict):
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    name: Optional[str]
    start_date: Optional[str]
    end_date: Optional[str]
    participation_type_id: int
    participation_type: Optional[str]
    format_id: int
    format: Optional[str]
    star_rating: int
    tags: Optional[List[str]]
    website_url: Optional[str]
    venue_name: Optional[str]
    venue_address: Optional[str]
    venue_location_display_name: Optional[str]
    venue_address_latitude: Optional[str]
    venue_address_longitude: Optional[str]
    booth_size: Optional[str]
    booth_number: Optional[str]
    booth_reservation_status_id: int
    booth_reservation_status: Optional[str]
    booth_reserve_by_date: Optional[str]
    booth_date_reserved: Optional[str]
    budget_booth_reservation: float
    budget_booth_services: float
    budget_attendee_registrations: float
    budget_travel: float
    budget_giveaways: float
    budget_shipments: float
    budget_event_activities: float
    budget_misc_expenses: float
    budget_sponsorships: float
    total_sum_event_budgets: float
    booth_reservation_cost: Optional[Cost]
    cost_booth_reservation: float
    booth_reservation_payment_status_id: Optional[int]
    booth_reservation_payment_status: Optional[str]
    booth_reservation_payment_due_date: Optional[str]
    booth_reservation_next_payment_due_date: Optional[str]
    booth_reservation_payment_notes: Optional[str]
    booth_reservation_invoice_attachment: Optional[ScopedAttachment]
    cost_booth_services: float
    cost_attendee_registrations: float
    cost_travel_reservations: float
    cost_giveaways: float
    cost_shipments: float
    cost_event_activities: float
    cost_misc_expenses: float
    cost_sponsorships: float
    total_sum_event_costs: float
    event_notes: Optional[str]
    booth_notes: Optional[str]
    budget_notes: Optional[str]
    roi_notes: Optional[str]
    roi_num_leads: int
    roi_num_impressions_booth: int
    roi_num_impressions_sponsorships: int
    roi_num_impressions_media: int
    roi_num_meetings_existing_customers: int
    roi_num_meetings_new_customers: int
    roi_amount_actual_sales: float
    roi_amount_potential_sales: float
    roo_score: Optional[float]
    event_created_timestamp: Optional[str]
    event_last_update_timestamp: str
    event_created_by: Optional[UserReference]
    custom_fields: Optional[List[CustomEventFieldReference]]
    task_sections: Optional[List[TaskSectionReference]]
    tasks: Optional[List[TaskReference]]
    misc_expenses_credits: Optional[List[EventMiscExpenseCreditReference]]
    integration_metadata_field_1: Optional[str]
    integration_metadata_field_2: Optional[str]
    integration_metadata_field_3: Optional[str]
    integration_metadata_field_4: Optional[str]
    integration_metadata_field_5: Optional[str]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class EventAttendeeRoleDefinition(TypedDict):
    id: int
    name: Optional[str]
    is_custom: bool


class EventCollectionAttachment(TypedDict):
    id: int
    filename: Optional[str]
    description: Optional[str]
    is_invoice: bool
    attachment_created_timestamp: str


class EventCopyResult(TypedDict):
    source_event_id: int
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    name: Optional[str]
    start_date: Optional[str]
    end_date: Optional[str]
    tasks_copied: int
    files_queued: int
    files_skipped: int
    tasks: Optional[List[CopiedEventTaskReference]]
    files: Optional[List[CopiedEventFileOutcome]]


class EventCost(TypedDict):
    id: int
    cost_type_id: int
    cost_type: Optional[str]
    cost_subtype: Optional[str]
    details: Optional[str]
    cost: Optional[Cost]
    amount: float
    amount_cost_center_breakdown: Optional[List[CostCenterBreakdown]]
    payment_due_date: Optional[str]
    payment_status: Optional[PaymentStatusReference]
    next_payment_due_date: Optional[str]
    next_partial_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    event: Optional[EventReference]


class EventCostType(TypedDict):
    id: int
    name: Optional[str]


class EventDateGroup(TypedDict):
    event_id: int
    date_type_id: int
    date_type: Optional[str]
    dates: Optional[List[EventDateItem]]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class EventDateItem(TypedDict):
    date: Optional[str]
    start_time: Optional[str]
    end_time: Optional[str]
    timezone: Optional[str]
    description: Optional[str]


class EventLite(TypedDict):
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    name: Optional[str]
    start_date: Optional[str]
    end_date: Optional[str]
    participation_type_id: int
    participation_type: Optional[str]
    format_id: int
    format: Optional[str]
    star_rating: int
    event_created_timestamp: Optional[str]
    event_last_update_timestamp: str
    integration_metadata_field_1: Optional[str]
    integration_metadata_field_2: Optional[str]
    integration_metadata_field_3: Optional[str]
    integration_metadata_field_4: Optional[str]
    integration_metadata_field_5: Optional[str]


class EventMiscExpenseCredit(TypedDict):
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    description: Optional[str]
    is_credit: bool
    expense_date: Optional[str]
    vendor_payee: Optional[str]
    reference_number: Optional[str]
    cost: Optional[Cost]
    notes: Optional[str]
    payment_due_date: Optional[str]
    payment_status: Optional[PaymentStatusReference]
    next_payment_due_date: Optional[str]
    next_partial_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    expected_credit_date: Optional[str]
    credit_status: Optional[CreditStatusReference]
    credit_notes: Optional[str]
    invoice_attachment: Optional[ScopedAttachment]
    tagged_users: Optional[List[UserReference]]
    event_id: Optional[int]
    event: Optional[EventReference]
    event_misc_expense_credit_created_timestamp: str
    event_misc_expense_credit_last_update_timestamp: str
    integration_metadata_field_1: Optional[str]
    integration_metadata_field_2: Optional[str]
    integration_metadata_field_3: Optional[str]
    integration_metadata_field_4: Optional[str]
    integration_metadata_field_5: Optional[str]
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class EventMiscExpenseCreditReference(TypedDict):
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    description: Optional[str]
    is_credit: bool
    cost: Optional[Cost]
    notes: Optional[str]
    payment_due_date: Optional[str]
    payment_status: Optional[PaymentStatusReference]
    next_payment_due_date: Optional[str]
    next_partial_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    invoice_attachment: Optional[ScopedAttachment]
    event_misc_expense_credit_created_timestamp: str
    event_misc_expense_credit_last_update_timestamp: str


class EventParticipationType(TypedDict):
    id: int
    name: Optional[str]


class EventReference(TypedDict):
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    name: Optional[str]
    start_date: Optional[str]
    end_date: Optional[str]
    participation_type_id: int
    participation_type: Optional[str]
    format_id: int
    format: Optional[str]
    event_created_timestamp: Optional[str]
    event_last_update_timestamp: str


class EventTabDefinition(TypedDict):
    id: int
    name: Optional[str]


class EventsBoothServicesAudioVideoInput(TypedDict):
    """The service's audio video details."""

    equipment_services_required: NotRequired[Optional[str]]
    """Equipment / Services Required. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2."""
    display_screen_requirements: NotRequired[Optional[str]]
    """Display / Screen Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2."""
    audio_microphone_requirements: NotRequired[Optional[str]]
    """Audio / Microphone Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2."""
    playback_source_requirements: NotRequired[Optional[str]]
    """Playback / Input Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2."""
    mounting_placement_requirements: NotRequired[Optional[str]]
    """Mounting / Placement Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2."""
    power_connectivity_requirements: NotRequired[Optional[str]]
    """Power / Network Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2."""
    setup_testing_requirements: NotRequired[Optional[str]]
    """Installation / Testing Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2."""


class EventsBoothServicesBoothStructureInput(TypedDict):
    """The service's booth structure details."""

    exhibit_structure_type_id: NotRequired[Optional[int]]
    """Exhibit / Structure Type. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused."""
    booth_size_footprint: NotRequired[Optional[str]]
    """Exhibit Footprint / Dimensions. Optional text; up to 400 characters. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    structure_components: NotRequired[Optional[str]]
    """Structural Components Supplied. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24."""
    configuration_layout_requirements: NotRequired[Optional[str]]
    """Layout Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24."""
    height_structural_requirements: NotRequired[Optional[str]]
    """Height / Structural Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24."""
    graphics_included: NotRequired[Optional[bool]]
    """Graphics Included. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    flooring_included: NotRequired[Optional[bool]]
    """Flooring Included. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    furniture_included: NotRequired[Optional[bool]]
    """Furniture Included. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    included_components_services: NotRequired[Optional[str]]
    """Included Items / Services. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24."""
    drawing_rendering_required: NotRequired[Optional[bool]]
    """Drawing / Rendering Required. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    drawing_rendering_due_date: NotRequired[Optional[Date]]
    """Drawing / Rendering Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    drawing_rendering_approval_status_id: NotRequired[Optional[int]]
    """Drawing / Rendering Approval Status. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused."""
    other_structure_requirements: NotRequired[Optional[str]]
    """Additional Structure Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24."""
    installation_dismantle_coverage_id: NotRequired[Optional[int]]
    """Installation / Dismantle Coverage. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused."""


class EventsBoothServicesCateringInput(TypedDict):
    """The service's catering details."""

    service_meal_period: NotRequired[Optional[str]]
    """Meal / Service Type. Optional text; up to 400 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    food_beverage_menu_requirements: NotRequired[Optional[str]]
    """Food / Beverage / Menu Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22."""
    expected_guest_count: NotRequired[Optional[str]]
    """Number of People to Serve. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    service_style: NotRequired[Optional[str]]
    """Service Style. Optional text; up to 400 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    dietary_allergy_requirements: NotRequired[Optional[str]]
    """Dietary / Allergy Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22."""
    serving_supplies_requirements: NotRequired[Optional[str]]
    """Serving Supplies Needed. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22."""
    equipment_requirements: NotRequired[Optional[str]]
    """Equipment Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22."""
    utility_requirements: NotRequired[Optional[str]]
    """Utility Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22."""
    service_area_placement: NotRequired[Optional[str]]
    """Serving / Setup Location. Optional text; up to 400 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    replenishment_service_requirements: NotRequired[Optional[str]]
    """Vendor Replenishment / Cleanup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22."""
    service_staff_requirements: NotRequired[Optional[str]]
    """Vendor Service Staff Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22."""


class EventsBoothServicesFlooringInput(TypedDict):
    """The service's flooring details."""

    flooring_type: NotRequired[Optional[str]]
    """Flooring Type. Optional text; up to 400 characters. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    color_finish: NotRequired[Optional[str]]
    """Color / Finish. Optional text; up to 400 characters. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    area_dimensions: NotRequired[Optional[str]]
    """Flooring Area / Dimensions. Optional text; up to 400 characters. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    padding_required: NotRequired[Optional[bool]]
    """Padding Required. Use true, false or JSON null for Not Specified. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    edge_transition_requirements: NotRequired[Optional[str]]
    """Edge / Transition Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 4."""
    installation_requirements: NotRequired[Optional[str]]
    """Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 4."""
    removal_requirements: NotRequired[Optional[str]]
    """Removal Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 4."""


class EventsBoothServicesFloralInput(TypedDict):
    """The service's floral details."""

    arrangement_decor_type: NotRequired[Optional[str]]
    """Arrangement / Decor Type. Optional text; up to 400 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    quantity: NotRequired[Optional[str]]
    """Quantity. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    color_theme: NotRequired[Optional[str]]
    """Color / Theme. Optional text; up to 400 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    placement: NotRequired[Optional[str]]
    """Placement. Optional text; up to 400 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    container_planter_requirements: NotRequired[Optional[str]]
    """Container / Planter Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 5."""
    refresh_maintenance_requirements: NotRequired[Optional[str]]
    """Refresh / Maintenance Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 5."""
    removal_pickup_requirements: NotRequired[Optional[str]]
    """Removal / Pickup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 5."""


class EventsBoothServicesFurnitureInput(TypedDict):
    """The service's furniture details."""

    furniture_items_required: NotRequired[Optional[str]]
    """Furniture / Items Needed. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 6."""
    dimensions_size: NotRequired[Optional[str]]
    """Size / Dimensions. Optional text; up to 400 characters. Applies to service type 6. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    color_finish: NotRequired[Optional[str]]
    """Color / Finish. Optional text; up to 400 characters. Applies to service type 6. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    placement_area: NotRequired[Optional[str]]
    """Placement Location. Optional text; up to 400 characters. Applies to service type 6. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    assembly_placement_requirements: NotRequired[Optional[str]]
    """Assembly / Placement Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 6."""
    return_pickup_requirements: NotRequired[Optional[str]]
    """Return / Pickup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 6."""


class EventsBoothServicesLaborInput(TypedDict):
    """The service's labor details."""

    scope_of_work: NotRequired[Optional[str]]
    """Scope of Work. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 12, 13, 14, 15, 16, 19, 21."""
    crew_size: NotRequired[Optional[str]]
    """Vendor Crew Size. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service types 11, 12, 14, 15, 16, 19, 21, 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    estimated_labor_hours: NotRequired[Optional[str]]
    """Estimated Total Labor Hours. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service types 11, 12, 14, 15, 16, 19, 21, 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    work_area: NotRequired[Optional[str]]
    """Work Area. Optional text; up to 400 characters. Applies to service types 11, 12, 13, 14, 15, 16, 19, 21, 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    skill_classification_requirements: NotRequired[Optional[str]]
    """Required Trade / Skills. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 13, 15, 16, 19, 23."""
    tools_equipment_requirements: NotRequired[Optional[str]]
    """Tools / Equipment Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 12, 13, 15, 16, 19, 21, 23."""
    special_instructions: NotRequired[Optional[str]]
    """Additional Vendor Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 12, 13, 14, 15, 16, 19, 21, 23."""
    work_phase_id: NotRequired[Optional[int]]
    """Work Phase. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused."""
    booth_components_materials: NotRequired[Optional[str]]
    """Booth Components / Materials Involved. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 11."""
    specialty_discipline: NotRequired[Optional[str]]
    """Specialty / Discipline. Optional text; up to 400 characters. Applies to service type 12. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    required_credentials: NotRequired[Optional[str]]
    """Required Credentials / Certifications. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 12."""
    forklift_type_capacity: NotRequired[Optional[str]]
    """Forklift Type / Capacity. Optional text; up to 400 characters. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    operator_included: NotRequired[Optional[bool]]
    """Operator Included. Use true, false or JSON null for Not Specified. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    lift_material_description: NotRequired[Optional[str]]
    """Items / Materials to Be Lifted. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 13."""
    pickup_placement_requirements: NotRequired[Optional[str]]
    """Pickup / Placement Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 13."""
    service_frequency: NotRequired[Optional[str]]
    """Cleaning Frequency. Optional text; up to 400 characters. Applies to service type 14. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    transportation_type: NotRequired[Optional[str]]
    """Transport Method. Optional text; up to 400 characters. Applies to service type 15. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    people_materials_transported: NotRequired[Optional[str]]
    """Materials / Equipment Being Transported. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 15."""
    vehicle_capacity_requirements: NotRequired[Optional[str]]
    """Transport Equipment / Capacity Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 15."""
    pickup_drop_off_requirements: NotRequired[Optional[str]]
    """Pickup / Drop-off Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 15."""
    security_service_type: NotRequired[Optional[str]]
    """Security Service Type. Optional text; up to 400 characters. Applies to service type 16. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    access_coverage_requirements: NotRequired[Optional[str]]
    """Access / Coverage Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 16."""
    role_function: NotRequired[Optional[str]]
    """Staff Role(s). Optional text; up to 400 characters. Applies to service type 21. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    skills_qualifications: NotRequired[Optional[str]]
    """Skills / Qualifications. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 21."""
    language_requirements: NotRequired[Optional[str]]
    """Language Requirements. Optional text; up to 400 characters. Applies to service type 21. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    dress_uniform_requirements: NotRequired[Optional[str]]
    """Dress / Uniform Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 21."""
    training_briefing_requirements: NotRequired[Optional[str]]
    """Training / Briefing Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 21."""
    rigging_scope: NotRequired[Optional[str]]
    """Rigging Scope. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 23."""
    suspended_item_structure: NotRequired[Optional[str]]
    """Suspended Item / Structure. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 23."""
    number_of_rigging_points: NotRequired[Optional[str]]
    """Number of Rigging Points. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    height: NotRequired[Optional[str]]
    """Required Hanging Height. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    motor_hoist_requirements: NotRequired[Optional[str]]
    """Motor / Hoist Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 23."""
    engineering_drawing_required: NotRequired[Optional[bool]]
    """Engineering / Rigging Drawing Required. Use true, false or JSON null for Not Specified. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    drawing_due_date: NotRequired[Optional[Date]]
    """Drawing Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    approval_status_id: NotRequired[Optional[int]]
    """Rigging Drawing Approval Status. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused."""
    cleaning_services_required: NotRequired[Optional[Sequence[int]]]
    """Cleaning Services Required. Send an array of JSON integers. JSON null or an empty array leaves the selection empty. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused."""
    forklift_service_hours: NotRequired[Optional[str]]
    """Estimated Forklift Service Hours. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    heaviest_load_weight: NotRequired[Optional[str]]
    """Heaviest Load Weight. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    total_suspended_weight: NotRequired[Optional[str]]
    """Estimated Total Suspended Weight. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""


class EventsBoothServicesLeadRetrievalInput(TypedDict):
    """The service's lead retrieval details."""

    provider_platform: NotRequired[Optional[str]]
    """Platform / System. Optional text; up to 400 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    device_license_type: NotRequired[Optional[str]]
    """Device / License Type. Optional text; up to 400 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    number_of_devices_licenses: NotRequired[Optional[str]]
    """Number of Devices / Licenses. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    pickup_delivery_method: NotRequired[Optional[str]]
    """Device Delivery / Pickup Method. Optional text; up to 400 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    training_requirements: NotRequired[Optional[str]]
    """Training Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7."""
    data_export_integration_requirements: NotRequired[Optional[str]]
    """Data Export / Integration Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7."""
    return_required: NotRequired[Optional[bool]]
    """Device Return Required. Use true, false or JSON null for Not Specified. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    return_deadline: NotRequired[Optional[Date]]
    """Device Return Deadline. Use YYYY-MM-DD without a time or time zone. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    return_drop_off_instructions: NotRequired[Optional[str]]
    """Device Return / Drop-off Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7."""
    app_access_instructions: NotRequired[Optional[str]]
    """App / Access Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7."""


class EventsBoothServicesMaterialHandlingInput(TypedDict):
    """The service's material handling details."""

    material_freight_description: NotRequired[Optional[str]]
    """Material / Freight Description. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 10."""
    number_of_pieces: NotRequired[Optional[str]]
    """Number of Pieces. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    estimated_weight: NotRequired[Optional[str]]
    """Estimated Total Weight. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    freight_handling_classification: NotRequired[Optional[str]]
    """Freight Packaging / Handling Category. Optional text; up to 400 characters. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    freight_routing_id: NotRequired[Optional[int]]
    """Inbound Freight Route. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused."""
    empty_container_storage_required: NotRequired[Optional[bool]]
    """Empty Container Storage Required. Use true, false or JSON null for Not Specified. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    return_handling_required: NotRequired[Optional[bool]]
    """Outbound Handling Required. Use true, false or JSON null for Not Specified. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    special_equipment_handling_requirements: NotRequired[Optional[str]]
    """Special Equipment / Handling Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 10."""
    storage_retrieval_requirements: NotRequired[Optional[str]]
    """Storage / Retrieval Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 10."""


class EventsBoothServicesMediaInput(TypedDict):
    """The service's media details."""

    coverage_type_id: NotRequired[Optional[int]]
    """Coverage Type. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused."""
    coverage_scope_requirements: NotRequired[Optional[str]]
    """Coverage Scope / Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25."""
    shot_list_key_moments: NotRequired[Optional[str]]
    """Subjects / Shot List / Key Moments. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25."""
    estimated_coverage_hours: NotRequired[Optional[float]]
    """Estimated Coverage Hours. Use a nonnegative number up to 9,999,999.99 with at most two decimal places. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    deliverables: NotRequired[Optional[str]]
    """Deliverables. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25."""
    editing_post_production_requirements: NotRequired[Optional[str]]
    """Editing / Post-Production Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25."""
    delivery_format_resolution: NotRequired[Optional[str]]
    """Delivery Format / Resolution. Optional text; up to 400 characters. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    delivery_due_date: NotRequired[Optional[Date]]
    """Media Delivery Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    usage_licensing_requirements: NotRequired[Optional[str]]
    """Usage / Licensing Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25."""
    special_instructions: NotRequired[Optional[str]]
    """Special Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25."""


class EventsBoothServicesMeetingSpaceInput(TypedDict):
    """The service's meeting space details."""

    room_space_name: NotRequired[Optional[str]]
    """Room / Space Name. Optional text; up to 400 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    capacity: NotRequired[Optional[str]]
    """Room Capacity. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    room_setup_seating_arrangement: NotRequired[Optional[str]]
    """Room Setup / Seating Arrangement. Optional text; up to 400 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    access_credential_requirements: NotRequired[Optional[str]]
    """Access / Credential Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20."""
    signage_requirements: NotRequired[Optional[str]]
    """Room Signage Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20."""
    other_space_requirements: NotRequired[Optional[str]]
    """Other Space Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20."""
    room_space_location: NotRequired[Optional[str]]
    """Room / Space Location. Optional text; up to 400 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    av_included: NotRequired[Optional[bool]]
    """A/V Included. Use true, false or JSON null for Not Specified. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    internet_included: NotRequired[Optional[bool]]
    """Internet Included. Use true, false or JSON null for Not Specified. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    catering_included: NotRequired[Optional[bool]]
    """Catering Included. Use true, false or JSON null for Not Specified. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    included_services_amenities_details: NotRequired[Optional[str]]
    """Included Services / Amenities Details. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20."""


class EventsBoothServicesRefrigerationInput(TypedDict):
    """The service's refrigeration details."""

    equipment_items_required: NotRequired[Optional[str]]
    """Equipment / Items Required. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27."""
    capacity_dimension_requirements: NotRequired[Optional[str]]
    """Capacity / Dimension Requirements. Optional text; up to 400 characters. Applies to service type 27. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    temperature_requirements: NotRequired[Optional[str]]
    """Temperature Requirements. Optional text; up to 400 characters. Applies to service type 27. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    power_requirements: NotRequired[Optional[str]]
    """Power Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27."""
    water_drain_requirements: NotRequired[Optional[str]]
    """Water / Drain Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27."""
    placement_installation_requirements: NotRequired[Optional[str]]
    """Placement / Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27."""
    delivery_pickup_requirements: NotRequired[Optional[str]]
    """Delivery / Pickup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27."""
    return_cleaning_requirements: NotRequired[Optional[str]]
    """Return / Cleaning Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27."""


class EventsBoothServicesSignageInput(TypedDict):
    """The service's signage details."""

    sign_graphic_type: NotRequired[Optional[str]]
    """Graphic / Printed Item Type. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    quantity: NotRequired[Optional[str]]
    """Quantity. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    dimensions: NotRequired[Optional[str]]
    """Finished Dimensions. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    material_finish: NotRequired[Optional[str]]
    """Material / Finish. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    placement_location: NotRequired[Optional[str]]
    """Display / Placement Location. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    mounting_installation_requirements: NotRequired[Optional[str]]
    """Delivery / Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 3."""
    artwork_specifications: NotRequired[Optional[str]]
    """Artwork File Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 3."""
    artwork_due_date: NotRequired[Optional[Date]]
    """Artwork Submission Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    artwork_status_id: NotRequired[Optional[int]]
    """Artwork Approval Status. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused."""
    delivery_installation_due_date: NotRequired[Optional[Date]]
    """Delivery / Installation Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""


class EventsBoothServicesUtilityInput(TypedDict):
    """The service's utility details."""

    quantity: NotRequired[Optional[str]]
    """Number of Outlets / Power Drops. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    service_location: NotRequired[Optional[str]]
    """Power Connection Location(s). Optional text; up to 400 characters. Applies to service types 8, 9, 17, 18, 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    installation_requirements: NotRequired[Optional[str]]
    """Power Drop / Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 8, 9, 17, 18, 26."""
    equipment_served: NotRequired[Optional[str]]
    """Equipment Being Powered. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 8, 9, 17, 18, 26."""
    service_outlet_type: NotRequired[Optional[str]]
    """Service / Outlet Type. Optional text; up to 400 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    voltage: NotRequired[Optional[str]]
    """Voltage (V). Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    amperage: NotRequired[Optional[str]]
    """Amperage (A). Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    distribution_power_requirements: NotRequired[Optional[str]]
    """Power Distribution Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 8."""
    water_service_type: NotRequired[Optional[str]]
    """Water Service Type. Optional text; up to 400 characters. Applies to service type 9. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    supply_required: NotRequired[Optional[bool]]
    """Water Supply Required. Use true, false or JSON null for Not Specified. Applies to service type 9. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    drain_required: NotRequired[Optional[bool]]
    """Drain Connection Required. Use true, false or JSON null for Not Specified. Applies to service type 9. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    connection_type: NotRequired[Optional[str]]
    """Connection Type. Optional text; up to 400 characters. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    number_of_connections: NotRequired[Optional[str]]
    """Number of Water / Drain Connections. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service types 9, 17, 18, 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    bandwidth_requirement: NotRequired[Optional[str]]
    """Bandwidth / Speed Requirement. Optional text; up to 400 characters. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    dedicated_connection_required: NotRequired[Optional[bool]]
    """Dedicated Connection Required. Use true, false or JSON null for Not Specified. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    static_ip_required: NotRequired[Optional[bool]]
    """Static IP Required. Use true, false or JSON null for Not Specified. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    public_ip_required: NotRequired[Optional[bool]]
    """Public IP Required. Use true, false or JSON null for Not Specified. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    utility_requirements: NotRequired[Optional[str]]
    """Utility Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 17."""
    supply_connection_requirements: NotRequired[Optional[str]]
    """Water Supply Connection Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 9."""
    drain_connection_requirements: NotRequired[Optional[str]]
    """Drain Connection Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 9."""
    pressure_flow_requirements: NotRequired[Optional[str]]
    """Pressure / Flow Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 9."""
    utility_type: NotRequired[Optional[str]]
    """Utility Type. Optional text; up to 400 characters. Applies to service type 17. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    twenty_four_hour_power_required: NotRequired[Optional[bool]]
    """24-Hour Power Required. Use true, false or JSON null for Not Specified. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    required_air_pressure: NotRequired[Optional[str]]
    """Required Air Pressure. Optional text; up to 300 characters. Applies to service type 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    required_airflow: NotRequired[Optional[str]]
    """Required Airflow. Optional text; up to 300 characters. Applies to service type 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""
    air_supply_requirements: NotRequired[Optional[str]]
    """Air Supply Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 26."""
    service_power_rating: NotRequired[Optional[str]]
    """Service Power Rating (W / kW). Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored."""
    air_connection_size_type: NotRequired[Optional[str]]
    """Connection Size / Type. Optional text; up to 300 characters. Applies to service type 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text."""


class EventsDatesDatesInputItem(TypedDict):
    date: Date
    start_time: NotRequired[Optional[str]]
    end_time: NotRequired[Optional[str]]
    timezone: NotRequired[Optional[str]]
    description: NotRequired[Optional[str]]


class EventsPlaybookActivitiesBoothOperationsInput(TypedDict):
    """The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text."""

    area_or_station: NotRequired[Optional[str]]
    """Area Or Station. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    required_headcount: NotRequired[Optional[str]]
    """Required Headcount. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    team_staffing_requirements: NotRequired[Optional[str]]
    """Team Staffing Requirements. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    on_site_contact_name: NotRequired[Optional[str]]
    """On Site Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    on_site_contact_phone: NotRequired[Optional[str]]
    """On Site Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    on_site_contact_email: NotRequired[Optional[str]]
    """On Site Contact Email. Optional text, up to 320 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    materials_equipment: NotRequired[Optional[str]]
    """Materials Equipment. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    handoff_instructions: NotRequired[Optional[str]]
    """Handoff Instructions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    blocking_issue: NotRequired[Optional[str]]
    """Blocking Issue. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH"""
    inspection_result_id: NotRequired[Optional[int]]
    """Inspection Result. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    inspection_scope_type: NotRequired[Optional[str]]
    """Inspection Scope Type. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    issues_deficiencies: NotRequired[Optional[str]]
    """Issues Deficiencies. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    corrective_action_follow_up: NotRequired[Optional[str]]
    """Corrective Action Followup. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    execution_status_id: NotRequired[Optional[int]]
    """Execution Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    staffing_status_id: NotRequired[Optional[int]]
    """Staffing Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""


class EventsPlaybookActivitiesMealBreakInput(TypedDict):
    """The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text."""

    purpose_id: NotRequired[Optional[int]]
    """Purpose. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    host_or_sponsor: NotRequired[Optional[str]]
    """Host Or Sponsor. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    reservation_status_id: NotRequired[Optional[int]]
    """Reservation Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    reservation_name: NotRequired[Optional[str]]
    """Reservation Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    reservation_number: NotRequired[Optional[str]]
    """Reservation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    party_size: NotRequired[Optional[str]]
    """Party Size. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    dietary_requirements: NotRequired[Optional[str]]
    """Dietary Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    restaurant_contact_name: NotRequired[Optional[str]]
    """Restaurant Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    restaurant_contact_phone: NotRequired[Optional[str]]
    """Restaurant Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    seating_arrangement_id: NotRequired[Optional[int]]
    """Seating Arrangement. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    guests_attendees: NotRequired[Optional[str]]
    """Guests Attendees. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    reservation_deadline: NotRequired[Optional[Date]]
    """Reservation Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""


class EventsPlaybookActivitiesMeetingInput(TypedDict):
    """The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text."""

    meeting_format_id: NotRequired[Optional[int]]
    """Meeting Format. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    organization: NotRequired[Optional[str]]
    """Organization. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    virtual_meeting_url: NotRequired[Optional[str]]
    """Virtual Meeting URL. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    purpose: NotRequired[Optional[str]]
    """Purpose. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH"""
    agenda: NotRequired[Optional[str]]
    """Agenda. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH"""
    preparation_requirements: NotRequired[Optional[str]]
    """Preparation Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    desired_outcome: NotRequired[Optional[str]]
    """Desired Outcome. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH"""
    actual_outcome: NotRequired[Optional[str]]
    """Actual Outcome. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH"""
    next_steps: NotRequired[Optional[str]]
    """Next Steps. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH"""
    follow_up_date: NotRequired[Optional[Date]]
    """Follow Up Date. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    external_attendees: NotRequired[Optional[str]]
    """External Attendees. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""


class EventsPlaybookActivitiesNetworkingInput(TypedDict):
    """The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text."""

    host_or_sponsor: NotRequired[Optional[str]]
    """Host Or Sponsor. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    preparation_requirements: NotRequired[Optional[str]]
    """Preparation Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    rsvp_status_id: NotRequired[Optional[int]]
    """RSVP Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    access_level_id: NotRequired[Optional[int]]
    """Access Level. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    attendance_priority_id: NotRequired[Optional[int]]
    """Attendance Priority. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    internal_objective: NotRequired[Optional[str]]
    """Internal Objective. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    invited_audience: NotRequired[Optional[str]]
    """Invited Audience. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    dress_code_id: NotRequired[Optional[int]]
    """Dress Code. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    confirmation_number: NotRequired[Optional[str]]
    """Confirmation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    guest_allowance: NotRequired[Optional[str]]
    """Guest Allowance. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    meeting_point: NotRequired[Optional[str]]
    """Meeting Point. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    rsvp_registration_url: NotRequired[Optional[str]]
    """RSVP Registration URL. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    expected_attendance: NotRequired[Optional[str]]
    """Expected Attendance. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    team_meet_up_time: NotRequired[Optional[str]]
    """Team Meet Up Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    admission_registration_required: NotRequired[Optional[bool]]
    """Admission Registration Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    admission_ticket_required: NotRequired[Optional[bool]]
    """Admission Ticket Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    admission_invitation_required: NotRequired[Optional[bool]]
    """Admission Invitation Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    admission_credential_required: NotRequired[Optional[bool]]
    """Admission Credential Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    rsvp_registration_deadline: NotRequired[Optional[Date]]
    """Rsvp Registration Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""


class EventsPlaybookActivitiesPlanningInput(TypedDict):
    """The Planning fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text."""

    notes: NotRequired[Optional[str]]
    """Planning Notes. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH"""
    contacts: NotRequired[Optional[str]]
    """Planning Contacts. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""


class EventsPlaybookActivitiesPresentationInput(TypedDict):
    """The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text."""

    session_number: NotRequired[Optional[str]]
    """Session Number. Optional text, up to 100 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    track: NotRequired[Optional[str]]
    """Track. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    organizer: NotRequired[Optional[str]]
    """Organizer. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    report_time: NotRequired[Optional[str]]
    """Report Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    room_access_time: NotRequired[Optional[str]]
    """Room Access Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    audience: NotRequired[Optional[str]]
    """Audience. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    expected_attendance: NotRequired[Optional[str]]
    """Expected Attendance. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    room_setup_id: NotRequired[Optional[int]]
    """Room Setup. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    session_abstract: NotRequired[Optional[str]]
    """Session Abstract. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    learning_objectives: NotRequired[Optional[str]]
    """Learning Objectives. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    av_requirements: NotRequired[Optional[str]]
    """A/V Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    material_requirements: NotRequired[Optional[str]]
    """Material Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    submission_deadline: NotRequired[Optional[Date]]
    """Submission Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    rehearsal_required: NotRequired[Optional[bool]]
    """Rehearsal Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    speaker_preparation_notes: NotRequired[Optional[str]]
    """Speaker Preparation Notes. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    speakers_participants: NotRequired[Optional[str]]
    """Speakers Participants. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    submission_portal_url: NotRequired[Optional[str]]
    """Submission Portal Link. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    report_location: NotRequired[Optional[str]]
    """Report Location. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    recording_audio: NotRequired[Optional[bool]]
    """Recording Audio. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    recording_video: NotRequired[Optional[bool]]
    """Recording Video. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    recording_livestream: NotRequired[Optional[bool]]
    """Recording Livestream. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    recording_photography: NotRequired[Optional[bool]]
    """Recording Photography. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    qa_live_audience_questions: NotRequired[Optional[bool]]
    """Q&A Live Audience Questions. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    qa_moderated: NotRequired[Optional[bool]]
    """Q&A Moderated. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    qa_pre_submitted: NotRequired[Optional[bool]]
    """Q&A Pre Submitted. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    submission_status_id: NotRequired[Optional[int]]
    """Submission Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    rehearsal_status_id: NotRequired[Optional[int]]
    """Rehearsal Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    materials_due_date: NotRequired[Optional[Date]]
    """Materials Due Date. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    session_format_id: NotRequired[Optional[int]]
    """Session Format. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    session_join_url: NotRequired[Optional[str]]
    """Session Join Link. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""


class EventsPlaybookActivitiesRegistrationInput(TypedDict):
    """The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text."""

    credential_details: NotRequired[Optional[str]]
    """Credential Details. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    confirmation_number: NotRequired[Optional[str]]
    """Confirmation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    required_documents_items: NotRequired[Optional[str]]
    """Required Documents Items. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    escalation_contact_name: NotRequired[Optional[str]]
    """Escalation Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    escalation_contact_phone: NotRequired[Optional[str]]
    """Escalation Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    escalation_contact_email: NotRequired[Optional[str]]
    """Escalation Contact Email. Optional text, up to 320 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    issue_notes: NotRequired[Optional[str]]
    """Issue Notes. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH"""
    status_id: NotRequired[Optional[int]]
    """Status. Check-in / Registration offers 6 Not Checked In, 7 Checked In and 12 Issue / Blocked. Other offers 1 Not Started, 2 In Progress, 11 Completed and 12 Issue / Blocked. Send a JSON integer from the current activity type's choices, or JSON null for no choice."""


class EventsPlaybookActivitiesSpecialEventInput(TypedDict):
    """The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text."""

    required_headcount: NotRequired[Optional[str]]
    """Required Headcount. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    staffing_status_id: NotRequired[Optional[int]]
    """Staffing Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    participant_registration_status_id: NotRequired[Optional[int]]
    """Participant Registration Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    participant_waiver_status_id: NotRequired[Optional[int]]
    """Participant Waiver Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    organizer: NotRequired[Optional[str]]
    """Organizer. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    ticket_confirmation_number: NotRequired[Optional[str]]
    """Ticket Confirmation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    participation_instructions: NotRequired[Optional[str]]
    """Participation Instructions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    attire_requirements: NotRequired[Optional[str]]
    """Attire Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    capacity_group_size: NotRequired[Optional[str]]
    """Capacity Group Size. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    waiver_required: NotRequired[Optional[bool]]
    """Waiver Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    waiver_status_id: NotRequired[Optional[int]]
    """Waiver Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    eligibility_restrictions: NotRequired[Optional[str]]
    """Eligibility Restrictions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    weather_dependent: NotRequired[Optional[bool]]
    """Weather Dependent. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    contingency_plan: NotRequired[Optional[str]]
    """Contingency Plan. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    safety_instructions: NotRequired[Optional[str]]
    """Safety Instructions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    emergency_contact_name: NotRequired[Optional[str]]
    """Emergency Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    emergency_contact_phone: NotRequired[Optional[str]]
    """Emergency Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    on_site_contact_name: NotRequired[Optional[str]]
    """On Site Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    on_site_contact_phone: NotRequired[Optional[str]]
    """On Site Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    on_site_contact_email: NotRequired[Optional[str]]
    """On Site Contact Email. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    report_checkin_time: NotRequired[Optional[str]]
    """Report Checkin Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    meeting_checkin_point: NotRequired[Optional[str]]
    """Meeting Checkin Point. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    participants_guests: NotRequired[Optional[str]]
    """Participants Guests. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    admission_registration_required: NotRequired[Optional[bool]]
    """Admission Registration Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    admission_ticket_required: NotRequired[Optional[bool]]
    """Admission Ticket Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    admission_invitation_required: NotRequired[Optional[bool]]
    """Admission Invitation Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    admission_credential_required: NotRequired[Optional[bool]]
    """Admission Credential Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    registration_status_id: NotRequired[Optional[int]]
    """Registration Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset."""
    registration_deadline: NotRequired[Optional[Date]]
    """Registration Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    registration_url: NotRequired[Optional[str]]
    """Registration URL. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    waiver_deadline: NotRequired[Optional[Date]]
    """Waiver Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it."""
    preparation_requirements: NotRequired[Optional[str]]
    """Preparation Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    floor_walk_exhibitors_areas: NotRequired[Optional[str]]
    """Floor Walk Exhibitors Areas. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""
    floor_walk_visit_focus: NotRequired[Optional[str]]
    """Floor Walk Visit Focus. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies."""


class EventsShipmentsComponentsInputItem(TypedDict):
    id: NotRequired[Optional[int]]
    """The existing component id, only on PATCH. It must belong to this Shipment. Omit it for a new component, or to match an unchanged component by all its values."""
    component_type_id: NotRequired[Optional[int]]
    """An optional Shipment component type id (Shipment Item Type) from GET /v1/references/shipment_component_types. Null means Not Specified."""
    description: NotRequired[Optional[str]]
    """Optional literal text up to 100 characters. At least one component detail must be supplied."""
    tracking_number: NotRequired[Optional[str]]
    """Optional literal tracking number up to 125 characters."""
    dimensions_length: NotRequired[Optional[float]]
    """Optional nonnegative length with at most two decimal places, in the workspace measurement units returned with the Shipment."""
    dimensions_width: NotRequired[Optional[float]]
    """Optional nonnegative width with at most two decimal places, in the workspace measurement units returned with the Shipment."""
    dimensions_height: NotRequired[Optional[float]]
    """Optional nonnegative height with at most two decimal places, in the workspace measurement units returned with the Shipment."""
    weight: NotRequired[Optional[float]]
    """Optional nonnegative weight with at most two decimal places, in the workspace measurement units returned with the Shipment."""


class Giveaway(TypedDict):
    id: int
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    event_id: int
    event_name: Optional[str]
    name: Optional[str]
    item_source_id: Optional[int]
    acquisition_status_id: Optional[int]
    acquire_by_date: Optional[str]
    supplier_source: Optional[str]
    contact_name: Optional[str]
    contact_email: Optional[str]
    contact_phone: Optional[str]
    product_order_url: Optional[str]
    acquired_date: Optional[str]
    order_reference_number: Optional[str]
    planned_quantity: Optional[str]
    entry_method_id: Optional[int]
    entry_rules_url: Optional[str]
    selection_distribution_method_id: Optional[int]
    number_of_winners_recipients: Optional[str]
    must_be_present_to_win: Optional[bool]
    payment_status_id: int
    payment_due_date: Optional[str]
    next_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    invoice_attachment: Optional[ScopedAttachment]
    notes: Optional[str]
    item_package_details: Optional[str]
    branding_customization: Optional[str]
    preparation_requirements: Optional[str]
    handling_storage_requirements: Optional[str]
    intended_use_recipients: Optional[str]
    eligibility_restrictions: Optional[str]
    fulfillment_instructions: Optional[str]
    results_follow_up: Optional[str]
    item_source: Optional[str]
    acquisition_status: Optional[str]
    entry_method: Optional[str]
    selection_distribution_method: Optional[str]
    payment_status: Optional[PaymentStatusReference]
    cost: Optional[Cost]
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class IdValuePair(TypedDict):
    id: Optional[str]
    value: Optional[str]


class ImportedTaskReference(TypedDict):
    source_task_id: int
    id: int


class InformationDocument(TypedDict):
    field_name: Optional[str]
    url: Optional[str]
    file_attachment: Optional[ScopedAttachment]


class InventoryAdjustmentDetails(TypedDict):
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    id: int
    asset_id: int
    asset_name: Optional[str]
    storage_location_id: Optional[int]
    storage_location_name: Optional[str]
    effective_date: Optional[str]
    return_date: Optional[str]
    quantity_adjustment: int
    quantity: int
    is_increase: bool
    is_quantity_editable: bool
    description: Optional[str]
    shipping_logistics_id: int
    is_flagged: bool
    is_starred: bool
    is_checked: bool
    inventory_adjustment_created_timestamp: str
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class MiscAnnualExpenseCost(TypedDict):
    id: int
    budget_year: int
    description: Optional[str]
    planned_amount: float
    cost: Optional[Cost]
    actual_amount: float
    actual_amount_cost_center_breakdown: Optional[List[CostCenterBreakdown]]


class ObjectiveEntry(TypedDict):
    id: int
    event_id: int
    event_name: Optional[str]
    objective_type_id: int
    objective_type: Optional[str]
    name: Optional[str]
    importance_id: int
    importance: Optional[str]
    achievement_rating: Optional[int]
    objective_created_timestamp: str
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class ObjectiveTypeDefinition(TypedDict):
    id: int
    name: Optional[str]
    is_custom: bool


class PaymentStatusReference(TypedDict):
    id: int
    name: Optional[str]


class PermissionOrContentRestriction(TypedDict):
    type: Optional[str]
    permission_id: NotRequired[Optional[int]]
    content_restriction: NotRequired[Optional[str]]
    name: Optional[str]
    requires_permission_ids: Optional[List[int]]
    allowed_with_permission_ids: NotRequired[Optional[List[int]]]
    turns_on: NotRequired[Optional[List[str]]]
    roles: Optional[List[AccessRoleOption]]


class PlaybookActivity(TypedDict):
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    id: int
    event_id: int
    event_name: Optional[str]
    title: Optional[str]
    description: Optional[str]
    activity_type_id: int
    activity_status_id: int
    our_role_id: Optional[int]
    day_type_id: int
    day_number: int
    is_all_day: bool
    start_time: Optional[str]
    end_time: Optional[str]
    timezone: Optional[str]
    location: Optional[str]
    tagged_users: Optional[List[UserReference]]
    created_by: Optional[UserReference]
    booth_operations: Optional[PlaybookBoothOperationFields]
    meeting: Optional[PlaybookMeetingFields]
    presentation: Optional[PlaybookPresentationFields]
    networking: Optional[PlaybookNetworkingFields]
    meal_break: Optional[PlaybookMealBreakFields]
    registration: Optional[PlaybookRegistrationFields]
    special_event: Optional[PlaybookSpecialEventFields]
    planning: Optional[PlaybookPlanningFields]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class PlaybookActivityCost(TypedDict):
    id: int
    event_id: int
    event_name: Optional[str]
    playbook_activity_id: int
    description: Optional[str]
    vendor_payee: Optional[str]
    reference_number: Optional[str]
    expense_date: Optional[str]
    notes: Optional[str]
    payment_status_id: int
    payment_status: Optional[PaymentStatusReference]
    payment_due_date: Optional[str]
    next_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    invoice_attachment: Optional[ScopedAttachment]
    cost: Optional[Cost]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class PlaybookActivityTypeDefinition(TypedDict):
    id: int
    name: Optional[str]
    description: Optional[str]
    category_id: int
    category: Optional[str]
    display_rank: int


class PlaybookBoothOperationFields(TypedDict):
    area_or_station: Optional[str]
    required_headcount: Optional[str]
    team_staffing_requirements: Optional[str]
    on_site_contact_name: Optional[str]
    on_site_contact_phone: Optional[str]
    on_site_contact_email: Optional[str]
    materials_equipment: Optional[str]
    handoff_instructions: Optional[str]
    blocking_issue: Optional[str]
    inspection_result_id: Optional[int]
    inspection_scope_type: Optional[str]
    issues_deficiencies: Optional[str]
    corrective_action_follow_up: Optional[str]
    execution_status_id: Optional[int]
    staffing_status_id: Optional[int]


class PlaybookMealBreakFields(TypedDict):
    purpose_id: Optional[int]
    host_or_sponsor: Optional[str]
    reservation_status_id: Optional[int]
    reservation_name: Optional[str]
    reservation_number: Optional[str]
    party_size: Optional[str]
    dietary_requirements: Optional[str]
    restaurant_contact_name: Optional[str]
    restaurant_contact_phone: Optional[str]
    seating_arrangement_id: Optional[int]
    guests_attendees: Optional[str]
    reservation_deadline: Optional[str]


class PlaybookMeetingFields(TypedDict):
    meeting_format_id: Optional[int]
    organization: Optional[str]
    virtual_meeting_url: Optional[str]
    purpose: Optional[str]
    agenda: Optional[str]
    preparation_requirements: Optional[str]
    desired_outcome: Optional[str]
    actual_outcome: Optional[str]
    next_steps: Optional[str]
    follow_up_date: Optional[str]
    external_attendees: Optional[str]


class PlaybookNetworkingFields(TypedDict):
    host_or_sponsor: Optional[str]
    preparation_requirements: Optional[str]
    rsvp_status_id: Optional[int]
    access_level_id: Optional[int]
    attendance_priority_id: Optional[int]
    internal_objective: Optional[str]
    invited_audience: Optional[str]
    dress_code_id: Optional[int]
    confirmation_number: Optional[str]
    guest_allowance: Optional[str]
    meeting_point: Optional[str]
    rsvp_registration_url: Optional[str]
    expected_attendance: Optional[str]
    team_meet_up_time: Optional[str]
    admission_registration_required: Optional[bool]
    admission_ticket_required: Optional[bool]
    admission_invitation_required: Optional[bool]
    admission_credential_required: Optional[bool]
    rsvp_registration_deadline: Optional[str]


class PlaybookPlanningFields(TypedDict):
    notes: Optional[str]
    contacts: Optional[str]


class PlaybookPresentationFields(TypedDict):
    session_number: Optional[str]
    track: Optional[str]
    organizer: Optional[str]
    report_time: Optional[str]
    room_access_time: Optional[str]
    audience: Optional[str]
    expected_attendance: Optional[str]
    room_setup_id: Optional[int]
    session_abstract: Optional[str]
    learning_objectives: Optional[str]
    av_requirements: Optional[str]
    material_requirements: Optional[str]
    submission_deadline: Optional[str]
    rehearsal_required: Optional[bool]
    speaker_preparation_notes: Optional[str]
    speakers_participants: Optional[str]
    submission_portal_url: Optional[str]
    report_location: Optional[str]
    recording_audio: Optional[bool]
    recording_video: Optional[bool]
    recording_livestream: Optional[bool]
    recording_photography: Optional[bool]
    qa_live_audience_questions: Optional[bool]
    qa_moderated: Optional[bool]
    qa_pre_submitted: Optional[bool]
    submission_status_id: Optional[int]
    rehearsal_status_id: Optional[int]
    materials_due_date: Optional[str]
    session_format_id: Optional[int]
    session_join_url: Optional[str]


class PlaybookRegistrationFields(TypedDict):
    credential_details: Optional[str]
    confirmation_number: Optional[str]
    required_documents_items: Optional[str]
    escalation_contact_name: Optional[str]
    escalation_contact_phone: Optional[str]
    escalation_contact_email: Optional[str]
    issue_notes: Optional[str]
    status_id: Optional[int]


class PlaybookSpecialEventFields(TypedDict):
    required_headcount: Optional[str]
    staffing_status_id: Optional[int]
    participant_registration_status_id: Optional[int]
    participant_waiver_status_id: Optional[int]
    organizer: Optional[str]
    ticket_confirmation_number: Optional[str]
    participation_instructions: Optional[str]
    attire_requirements: Optional[str]
    capacity_group_size: Optional[str]
    waiver_required: Optional[bool]
    waiver_status_id: Optional[int]
    eligibility_restrictions: Optional[str]
    weather_dependent: Optional[bool]
    contingency_plan: Optional[str]
    safety_instructions: Optional[str]
    emergency_contact_name: Optional[str]
    emergency_contact_phone: Optional[str]
    on_site_contact_name: Optional[str]
    on_site_contact_phone: Optional[str]
    on_site_contact_email: Optional[str]
    report_checkin_time: Optional[str]
    meeting_checkin_point: Optional[str]
    participants_guests: Optional[str]
    admission_registration_required: Optional[bool]
    admission_ticket_required: Optional[bool]
    admission_invitation_required: Optional[bool]
    admission_credential_required: Optional[bool]
    registration_status_id: Optional[int]
    registration_deadline: Optional[str]
    registration_url: Optional[str]
    waiver_deadline: Optional[str]
    preparation_requirements: Optional[str]
    floor_walk_exhibitors_areas: Optional[str]
    floor_walk_visit_focus: Optional[str]


class RelatedItemLink(TypedDict):
    id: int
    related_item_id: int
    related_item_exhibitday_url: Optional[str]
    related_item_type_id: int
    related_item_type: Optional[str]
    related_item_asset_type_id: Optional[int]
    related_item_name: Optional[str]
    related_item_created_timestamp: str


class RelatedItemLinkDetail(TypedDict):
    id: int
    event_id: int
    source_item_id: int
    source_item_exhibitday_url: Optional[str]
    source_item_type_id: int
    source_item_type: Optional[str]
    source_item_asset_type_id: Optional[int]
    source_item_name: Optional[str]
    related_item_id: int
    related_item_exhibitday_url: Optional[str]
    related_item_type_id: int
    related_item_type: Optional[str]
    related_item_asset_type_id: Optional[int]
    related_item_name: Optional[str]
    related_item_created_timestamp: str


class RelatedItemTypeDefinition(TypedDict):
    id: int
    name: Optional[str]
    uses_asset_type_id: bool
    can_link_to_type_ids: Optional[List[int]]


class RelatedItemsLinkResult(TypedDict):
    changed: bool
    list_data: Optional[List[RelatedItemLink]]


class RelatedItemsRelatedItemsInputItem(TypedDict):
    related_item_type_id: int
    """The type of the record to link, from GET /v1/references/related_item_types: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration."""
    related_item_id: int
    """The ID of the record to link, for the type in related_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services); 4 Shipment: the Shipment ID (GET /v1/events/shipments)"""
    related_item_asset_type_id: NotRequired[Optional[int]]
    """Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type."""


class RelatedItemsUnlinkResult(TypedDict):
    changed: bool
    removed_ids: Optional[List[int]]


class ScopedAttachment(TypedDict):
    id: int
    filename: Optional[str]
    attachment_created_timestamp: str


class ScopedInvoiceAttachment(TypedDict):
    invoice_attachment: Optional[ScopedAttachment]


class SearchResult(TypedDict):
    record_type: Optional[str]
    matched_on: Optional[str]
    api_url: Optional[str]
    event: Optional[EventLite]
    task: Optional[TaskLite]
    asset: Optional[AssetLite]
    user: Optional[UserReference]


class Shipment(TypedDict):
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    id: int
    event_id: int
    event_name: Optional[str]
    carrier: Optional[str]
    tracking_url: Optional[str]
    shipment_status: Optional[str]
    payment_status: Optional[PaymentStatusReference]
    dimensions_unit: Optional[str]
    weight_unit: Optional[str]
    components: Optional[List[ShipmentComponent]]
    cost: Optional[Cost]
    name: Optional[str]
    tracking_number: Optional[str]
    carrier_id: Optional[int]
    other_carrier_name: Optional[str]
    pickup_date: Optional[str]
    delivery_date: Optional[str]
    pickup_location: Optional[str]
    delivery_location: Optional[str]
    notes: Optional[str]
    payment_status_id: int
    payment_due_date: Optional[str]
    next_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    invoice_attachment: Optional[ScopedAttachment]
    shipment_status_id: Optional[int]
    service_level: Optional[str]
    shipment_reference_number: Optional[str]
    pickup_contact_name: Optional[str]
    pickup_contact_email: Optional[str]
    pickup_contact_phone: Optional[str]
    pickup_instructions: Optional[str]
    delivery_contact_name: Optional[str]
    delivery_contact_email: Optional[str]
    delivery_contact_phone: Optional[str]
    delivery_instructions: Optional[str]
    packing_handling_requirements: Optional[str]
    received_by: Optional[str]
    delivery_exception_notes: Optional[str]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class ShipmentCarrierDefinition(TypedDict):
    id: int
    name: Optional[str]
    display_name: Optional[str]
    is_active: bool
    display_rank: int
    allows_carrier_name: bool
    carrier_name_max_length: Optional[int]


class ShipmentComponent(TypedDict):
    id: int
    component_type_id: Optional[int]
    component_type: Optional[str]
    description: Optional[str]
    tracking_number: Optional[str]
    dimensions_length: Optional[float]
    dimensions_width: Optional[float]
    dimensions_height: Optional[float]
    weight: Optional[float]


class ShipmentComponentTypeDefinition(TypedDict):
    id: int
    name: Optional[str]


class Sponsorship(TypedDict):
    id: int
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    event_id: int
    event_name: Optional[str]
    name: Optional[str]
    acquisition_status_id: int
    acquisition_status: Optional[str]
    acquire_by_date: Optional[str]
    acquired_date: Optional[str]
    agreement_confirmation_number: Optional[str]
    organizer_provider: Optional[str]
    contact_name: Optional[str]
    contact_email: Optional[str]
    contact_phone: Optional[str]
    portal_url: Optional[str]
    benefits_inclusions: Optional[str]
    coverage_placement_details: Optional[str]
    conditions_restrictions: Optional[str]
    materials_contributions_required: Optional[str]
    submission_delivery_instructions: Optional[str]
    key_dates_deadlines: Optional[str]
    benefits_received_outstanding: Optional[str]
    notes: Optional[str]
    payment_status_id: int
    payment_status: Optional[PaymentStatusReference]
    payment_due_date: Optional[str]
    next_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    invoice_attachment: Optional[ScopedAttachment]
    cost: Optional[Cost]
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class StaffEntry(TypedDict):
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    id: int
    event_id: int
    event_name: Optional[str]
    attendee: Optional[UserReference]
    attendee_role_id: int
    attendee_role: Optional[str]
    attendance_format_id: Optional[int]
    attendance_format: Optional[str]
    registration_type: Optional[str]
    registration_confirmation_number: Optional[str]
    registration_url: Optional[str]
    notes: Optional[str]
    payment_status_id: int
    payment_status: Optional[PaymentStatusReference]
    payment_due_date: Optional[str]
    next_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    invoice_attachment: Optional[ScopedAttachment]
    cost: Optional[Cost]
    created_by: Optional[UserReference]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class StatusResponse(TypedDict):
    status_code: int
    status: Optional[str]
    message: Optional[str]
    error_code: NotRequired[Optional[str]]
    """Errors only: what kind of error this is. invalid_request (400): A parameter is missing or has an invalid value (error_params names it when the API can tell)."""
    errors: Optional[List[str]]
    error_params: NotRequired[Optional[List[str]]]
    """Errors only: the request parameters the errors refer to ([] when the API cannot tell)."""
    warnings: NotRequired[Optional[List[str]]]
    """Warnings for unknown, unsupported, ignored or defaulted parameters, and for empty values sent on an update (on a create, an empty value means no value). Warnings can also report attachments that could not be copied to an inventory return. A successful response can include warnings"""
    request_id: NotRequired[Optional[str]]
    """Errors only: this request's id, also in the X-Request-Id header. Quote it when you contact support."""
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class StorageCollateralTransaction(TypedDict):
    id: int
    asset_id: int
    asset_name: Optional[str]
    asset_status_id: int
    storage_location_id: int
    storage_location_name: Optional[str]
    effective_date: Optional[str]
    return_date: Optional[str]
    quantity_adjustment: int
    quantity: int
    is_quantity_editable: bool
    inventory_balance_on_date: int
    is_event_reservation: bool
    reservation_id: Optional[int]
    inventory_adjustment_id: Optional[int]
    event_id: Optional[int]
    event_name: Optional[str]
    notes: Optional[str]
    shipping_logistics_id: int
    is_flagged: bool
    is_starred: bool
    is_checked: bool
    collateral_transaction_created_timestamp: str
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""


class StorageLocationDetails(TypedDict):
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    id: int
    name: Optional[str]
    address: Optional[str]
    address_display_name: Optional[str]
    point_of_contact_name: Optional[str]
    point_of_contact_phone: Optional[str]
    point_of_contact_email: Optional[str]
    storage_location_created_timestamp: str
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class Task(TypedDict):
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    event_task_section_id: Optional[int]
    event_task_section: Optional[str]
    display_rank: int
    name: Optional[str]
    due_date: Optional[str]
    assignee: Optional[UserReference]
    assigned_by: NotRequired[Optional[UserReference]]
    contributors: NotRequired[Optional[List[UserReference]]]
    is_completed: bool
    task_completed_timestamp: Optional[str]
    task_completed_by: Optional[UserReference]
    details: Optional[str]
    comments: Optional[List[TaskCommentReference]]
    event: Optional[EventReference]
    task_created_by: Optional[UserReference]
    task_created_timestamp: str
    task_last_update_timestamp: str
    integration_metadata_field_1: Optional[str]
    integration_metadata_field_2: Optional[str]
    integration_metadata_field_3: Optional[str]
    integration_metadata_field_4: Optional[str]
    integration_metadata_field_5: Optional[str]
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class TaskComment(TypedDict):
    id: int
    comment: Optional[str]
    comment_created_timestamp: str
    comment_last_update_timestamp: str
    commenter: Optional[UserReference]
    event_id: Optional[int]
    task_id: Optional[int]
    task: Optional[TaskReference]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class TaskCommentReference(TypedDict):
    id: int
    comment: Optional[str]
    comment_created_timestamp: str
    comment_last_update_timestamp: str
    commenter: Optional[UserReference]


class TaskImportResult(TypedDict):
    source_event_id: int
    event_id: int
    tasks_copied: int
    tasks: Optional[List[ImportedTaskReference]]


class TaskLite(TypedDict):
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    display_rank: int
    name: Optional[str]
    due_date: Optional[str]
    assignee_user_id: Optional[str]
    assignee_display_name: Optional[str]
    is_completed: bool
    task_completed_timestamp_est: Optional[str]
    task_completed_by_user_id: Optional[str]
    event: Optional[EventReference]
    task_created_by_user_id: Optional[str]
    task_created_timestamp: str
    task_last_update_timestamp: str
    integration_metadata_field_1: Optional[str]
    integration_metadata_field_2: Optional[str]
    integration_metadata_field_3: Optional[str]
    integration_metadata_field_4: Optional[str]
    integration_metadata_field_5: Optional[str]


class TaskReference(TypedDict):
    id: int
    exhibitday_url: Optional[str]
    """The record's page in ExhibitDay."""
    event_task_section_id: Optional[int]
    event_task_section: Optional[str]
    display_rank: int
    name: Optional[str]
    due_date: Optional[str]
    assignee: Optional[UserReference]
    is_completed: bool
    task_completed_timestamp: Optional[str]
    task_created_timestamp: str
    task_last_update_timestamp: str


class TaskSectionDetail(TypedDict):
    id: int
    event_id: int
    event_name: Optional[str]
    name: Optional[str]
    display_rank: int
    task_section_created_timestamp: Optional[str]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class TaskSectionReference(TypedDict):
    id: int
    name: Optional[str]
    display_rank: int


class TravelReservation(TypedDict):
    id: int
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    event_id: int
    event_name: Optional[str]
    reservation_type_id: Optional[int]
    booking_status_id: Optional[int]
    book_by_date: Optional[str]
    date_booked: Optional[str]
    booking_url: Optional[str]
    cancellation_instructions: Optional[str]
    vehicle_drop_off_location: Optional[str]
    reservation_number: Optional[str]
    origin_vendor_name: Optional[str]
    origin_flight_number: Optional[str]
    origin_reservation_item_info: Optional[str]
    origin_checkin_location: Optional[str]
    origin_checkin_date: Optional[str]
    origin_checkin_time: Optional[str]
    origin_reservation_details: Optional[str]
    origin_destination_location: Optional[str]
    origin_destination_date: Optional[str]
    origin_destination_time: Optional[str]
    origin_reservation_final_details: Optional[str]
    return_vendor_name: Optional[str]
    return_flight_number: Optional[str]
    return_reservation_item_info: Optional[str]
    return_checkin_location: Optional[str]
    return_checkin_date: Optional[str]
    return_checkin_time: Optional[str]
    return_reservation_details: Optional[str]
    return_destination_location: Optional[str]
    return_destination_date: Optional[str]
    return_destination_time: Optional[str]
    return_reservation_final_details: Optional[str]
    origin_vendor_address: Optional[str]
    notes: Optional[str]
    payment_status_id: Optional[int]
    payment_due_date: Optional[str]
    next_payment_due_date: Optional[str]
    payment_notes: Optional[str]
    invoice_attachment: Optional[ScopedAttachment]
    reservation_type: Optional[str]
    reservation_group: Optional[str]
    booking_status: Optional[str]
    payment_status: Optional[PaymentStatusReference]
    cost: Optional[Cost]
    tagged_users: Optional[List[UserReference]]
    created_by: Optional[UserReference]
    related_items: NotRequired[Optional[List[RelatedItemLink]]]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class TravelReservationTypeDefinition(TypedDict):
    id: int
    name: Optional[str]
    group_id: int
    group: Optional[str]


class User(TypedDict):
    id: Optional[str]
    exhibitday_url: Optional[str]
    """The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution)."""
    type: Optional[str]
    role: Optional[str]
    can_have_tasks_assigned: bool
    display_name: Optional[str]
    last_name: Optional[str]
    first_name: Optional[str]
    email: Optional[str]
    phone_number: Optional[str]
    organization: Optional[str]
    title: Optional[str]
    admin_notes: Optional[str]


class UserReference(TypedDict):
    id: Optional[str]
    exhibitday_url: Optional[str]
    """The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution)."""
    first_name: Optional[str]
    last_name: Optional[str]
    display_name: Optional[str]
    email: Optional[str]
    type: Optional[str]
    workspace_role: Optional[str]
    is_active: Optional[bool]


class WorkspaceContentRestrictions(TypedDict):
    only_my_events: bool
    only_my_travel: bool
    only_my_playbook: bool
    only_my_activity: bool
    only_accessible_related_items: bool


class WorkspaceCustomEventFieldSetting(TypedDict):
    field_name: Optional[str]
    event_tab: Optional[str]
    field_type: Optional[str]
    field_label: Optional[str]
    options: Optional[List[str]]
    is_hidden: bool
    is_filterable: bool
    id: int


class WorkspaceDefaultAttendeeRole(TypedDict):
    id: int
    name: Optional[str]
    state: Optional[str]


class WorkspaceInfo(TypedDict):
    id: int
    name: Optional[str]
    num_events: int
    num_tasks: int
    num_assets: int


class WorkspaceInvitation(TypedDict):
    id: int
    email: Optional[str]
    status_id: int
    status: Optional[str]
    workspace_role_id: int
    workspace_role: Optional[str]
    invited_by: Optional[UserReference]
    invitation_created_timestamp: Optional[str]
    invitation_accepted_timestamp: Optional[str]


class WorkspaceInvitationCreated(TypedDict):
    id: int
    email: Optional[str]
    status_id: int
    status: Optional[str]
    workspace_role_id: int
    workspace_role: Optional[str]
    invited_by: Optional[UserReference]
    invitation_created_timestamp: Optional[str]
    invitation_accepted_timestamp: Optional[str]
    permission_denials: Optional[List[WorkspaceInvitationPermissionDenial]]
    content_restrictions: Optional[WorkspaceContentRestrictions]
    send_invitation_email: Optional[bool]
    record_revision: Optional[str]


class WorkspaceInvitationInfo(TypedDict):
    id: int
    email: Optional[str]
    status_id: int
    status: Optional[str]
    workspace_role_id: int
    workspace_role: Optional[str]
    invited_by: Optional[UserReference]
    invitation_created_timestamp: Optional[str]
    invitation_accepted_timestamp: Optional[str]
    permission_denials: Optional[List[WorkspaceInvitationPermissionDenial]]
    content_restrictions: Optional[WorkspaceContentRestrictions]
    send_invitation_email: Optional[bool]
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class WorkspaceInvitationPermissionDenial(TypedDict):
    id: int
    name: Optional[str]


class WorkspaceLog(TypedDict):
    id: int
    log_entry_created_timestamp: str
    actor_user_id: Optional[str]
    actor_display_name: Optional[str]
    log_entry: Optional[str]
    event_id: Optional[int]
    event_name: Optional[str]
    event_tab_id: int
    task_id: Optional[int]
    task_name: Optional[str]
    asset_id: Optional[int]
    asset_name: Optional[str]
    storage_location_id: Optional[int]
    storage_location_name: Optional[str]


class WorkspaceMember(TypedDict):
    id: Optional[str]
    exhibitday_url: Optional[str]
    """The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution)."""
    is_resource: bool
    first_name: Optional[str]
    last_name: Optional[str]
    display_name: Optional[str]
    email: Optional[str]
    organization: Optional[str]
    title: Optional[str]
    phone_number: Optional[str]
    profile_photo_url: Optional[str]
    workspace_role_id: int
    workspace_role: Optional[str]
    workspace_member_joined_timestamp: Optional[str]
    permissions: Optional[WorkspaceMemberAccess]


class WorkspaceMemberAccess(TypedDict):
    is_customization_available: bool
    grants: Optional[List[WorkspacePermission]]
    content_restrictions: Optional[WorkspaceContentRestrictions]


class WorkspaceMemberInfo(TypedDict):
    id: Optional[str]
    exhibitday_url: Optional[str]
    """The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution)."""
    is_resource: bool
    first_name: Optional[str]
    last_name: Optional[str]
    display_name: Optional[str]
    email: Optional[str]
    organization: Optional[str]
    title: Optional[str]
    phone_number: Optional[str]
    profile_photo_url: Optional[str]
    workspace_role_id: int
    workspace_role: Optional[str]
    workspace_member_joined_timestamp: Optional[str]
    permissions: Optional[WorkspaceMemberAccess]
    admin_notes: Optional[str]
    default_event_attendee_role: Optional[WorkspaceDefaultAttendeeRole]


class WorkspaceMemberInvolvement(TypedDict):
    involvements: Optional[List[str]]
    event: Optional[EventLite]


class WorkspacePermission(TypedDict):
    id: int
    name: Optional[str]
    is_allowed: bool


class WorkspaceSettings(TypedDict):
    name: Optional[str]
    timezone_id: Optional[str]
    workspace_currency_id: int
    workspace_currency_code: Optional[str]
    workspace_currency_symbol: Optional[str]
    user_display_name_format_id: int
    attendee_double_book_warning_mode_id: int
    is_activity_feed_enabled: bool
    is_event_id_display_enabled: bool
    event_cards_view_mode_id: int
    user_permission_denial_behavior_type_id: int
    related_items_summary_mode_id: int
    asset_weight_unit_type_id: int
    asset_dimensions_unit_type_id: int
    workspace_fiscal_year_start_month: int
    ai_chatbot_availability_type_id: Optional[int]
    mcp_server_availability_type_id: Optional[int]
    is_mcp_deletion_allowed: Optional[bool]
    available_options: Optional[WorkspaceSettingsAvailableOptions]
    exhibitday_url: NotRequired[Optional[str]]
    """The record's page in ExhibitDay."""
    record_revision: NotRequired[Optional[str]]
    """Identifies this version of the record. Included when you ask for it."""


class WorkspaceSettingsAvailableOptions(TypedDict):
    currencies: Optional[List[WorkspaceSettingsCurrencyOption]]
    timezones: Optional[List[WorkspaceSettingsTimezoneOption]]
    fiscal_year_start_months: Optional[List[WorkspaceSettingsMonthOption]]


class WorkspaceSettingsCurrencyOption(TypedDict):
    id: int
    name: Optional[str]
    code: Optional[str]
    symbol: Optional[str]


class WorkspaceSettingsMonthOption(TypedDict):
    id: int
    name: Optional[str]


class WorkspaceSettingsTimezoneOption(TypedDict):
    id: Optional[str]
    name: Optional[str]
    utc_offset_minutes: int


class WorkspaceSettingsUsersInvitationsContentRestrictionsInput(TypedDict):
    """Team Member or Guest only. An object with any of only_my_events, only_my_travel, only_my_playbook, only_my_activity and only_accessible_related_items, each true or false. Leave a setting out for false. only_my_events, only_my_travel and only_my_playbook also turn on only_my_activity."""

    only_my_events: NotRequired[bool]
    only_my_travel: NotRequired[bool]
    only_my_playbook: NotRequired[bool]
    only_my_activity: NotRequired[bool]
    only_accessible_related_items: NotRequired[bool]


__all__ = ["AccessRoleOption", "AmountOnlyCost", "AnnualBudget", "AnnualExpense", "Asset", "AssetAccessory", "AssetAvailability", "AssetAvailabilityStorageLocation", "AssetCostInput", "AssetCustomDateTime", "AssetCustomField", "AssetCustomFieldDefinition", "AssetCustomUrl", "AssetFileMetadata", "AssetImageGalleryWithRecordRevision", "AssetImageInfo", "AssetImageMetadata", "AssetLite", "AssetReservation", "AssetReservationAccessory", "AssetReservationAttachment", "AssetReservationCancellationOptionsResponse", "AssetReservationCancellationOutcome", "AssetReservationCancellationReceivingLocation", "AssetReservationDetails", "AssetReservationLogisticalRecord", "AssetsReservationsOptionalAccessoriesInputItem", "BoothService", "BoothServiceAudioVideoFields", "BoothServiceBoothStructureFields", "BoothServiceCateringFields", "BoothServiceFlooringFields", "BoothServiceFloralFields", "BoothServiceFurnitureFields", "BoothServiceLaborFields", "BoothServiceLeadRetrievalFields", "BoothServiceMaterialHandlingFields", "BoothServiceMediaFields", "BoothServiceMeetingSpaceFields", "BoothServiceRefrigerationFields", "BoothServiceSignageFields", "BoothServiceTypeDefinition", "BoothServiceUtilityFields", "CopiedEventFileOutcome", "CopiedEventTaskReference", "Cost", "CostCenter", "CostCenterBreakdown", "CostCenterReportRow", "CostInput", "CostInputCostCenterBreakdownItem", "CreditStatusReference", "CustomEventFieldReference", "CustomFieldFileAttachment", "Event", "EventAttendeeRoleDefinition", "EventCollectionAttachment", "EventCopyResult", "EventCost", "EventCostType", "EventDateGroup", "EventDateItem", "EventLite", "EventMiscExpenseCredit", "EventMiscExpenseCreditReference", "EventParticipationType", "EventReference", "EventTabDefinition", "EventsBoothServicesAudioVideoInput", "EventsBoothServicesBoothStructureInput", "EventsBoothServicesCateringInput", "EventsBoothServicesFlooringInput", "EventsBoothServicesFloralInput", "EventsBoothServicesFurnitureInput", "EventsBoothServicesLaborInput", "EventsBoothServicesLeadRetrievalInput", "EventsBoothServicesMaterialHandlingInput", "EventsBoothServicesMediaInput", "EventsBoothServicesMeetingSpaceInput", "EventsBoothServicesRefrigerationInput", "EventsBoothServicesSignageInput", "EventsBoothServicesUtilityInput", "EventsDatesDatesInputItem", "EventsPlaybookActivitiesBoothOperationsInput", "EventsPlaybookActivitiesMealBreakInput", "EventsPlaybookActivitiesMeetingInput", "EventsPlaybookActivitiesNetworkingInput", "EventsPlaybookActivitiesPlanningInput", "EventsPlaybookActivitiesPresentationInput", "EventsPlaybookActivitiesRegistrationInput", "EventsPlaybookActivitiesSpecialEventInput", "EventsShipmentsComponentsInputItem", "Giveaway", "IdValuePair", "ImportedTaskReference", "InformationDocument", "InventoryAdjustmentDetails", "MiscAnnualExpenseCost", "ObjectiveEntry", "ObjectiveTypeDefinition", "PaymentStatusReference", "PermissionOrContentRestriction", "PlaybookActivity", "PlaybookActivityCost", "PlaybookActivityTypeDefinition", "PlaybookBoothOperationFields", "PlaybookMealBreakFields", "PlaybookMeetingFields", "PlaybookNetworkingFields", "PlaybookPlanningFields", "PlaybookPresentationFields", "PlaybookRegistrationFields", "PlaybookSpecialEventFields", "RelatedItemLink", "RelatedItemLinkDetail", "RelatedItemTypeDefinition", "RelatedItemsLinkResult", "RelatedItemsRelatedItemsInputItem", "RelatedItemsUnlinkResult", "ScopedAttachment", "ScopedInvoiceAttachment", "SearchResult", "Shipment", "ShipmentCarrierDefinition", "ShipmentComponent", "ShipmentComponentTypeDefinition", "Sponsorship", "StaffEntry", "StatusResponse", "StorageCollateralTransaction", "StorageLocationDetails", "Task", "TaskComment", "TaskCommentReference", "TaskImportResult", "TaskLite", "TaskReference", "TaskSectionDetail", "TaskSectionReference", "TravelReservation", "TravelReservationTypeDefinition", "User", "UserReference", "WorkspaceContentRestrictions", "WorkspaceCustomEventFieldSetting", "WorkspaceDefaultAttendeeRole", "WorkspaceInfo", "WorkspaceInvitation", "WorkspaceInvitationCreated", "WorkspaceInvitationInfo", "WorkspaceInvitationPermissionDenial", "WorkspaceLog", "WorkspaceMember", "WorkspaceMemberAccess", "WorkspaceMemberInfo", "WorkspaceMemberInvolvement", "WorkspacePermission", "WorkspaceSettings", "WorkspaceSettingsAvailableOptions", "WorkspaceSettingsCurrencyOption", "WorkspaceSettingsMonthOption", "WorkspaceSettingsTimezoneOption", "WorkspaceSettingsUsersInvitationsContentRestrictionsInput"]
