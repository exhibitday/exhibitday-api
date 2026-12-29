// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.

export interface AccessRoleOption {
  workspace_role_id: number;
  workspace_role: string | null;
  can_be_set: boolean;
  default: string | null;
}

export interface AmountOnlyCost {
  amount: number;
}

export interface AnnualBudget {
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  id: number;
  budget_year: number;
  fiscal_start_date: string | null;
  fiscal_end_date: string | null;
  planned_num_events: number;
  actual_num_events: number;
  planned_exhibit_amount: number;
  planned_sponsorship_amount: number;
  allocated_event_amount: number;
  actual_exhibit_amount: number;
  actual_sponsorship_amount: number;
  planned_annual_misc_amount: number;
  actual_annual_misc_amount: number;
  total_planned_amount: number;
  total_actual_amount: number;
  variance: number;
  notes: string | null;
  annual_budget_created_timestamp: string;
  annual_budget_last_update_timestamp: string;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface AnnualExpense {
  id: number;
  budget_year: number;
  description: string | null;
  planned_amount: number;
  cost: Cost | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface Asset {
  workspace_id: number;
  id: number;
  asset_reservation_policy_id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  internal_identifier: string | null;
  asset_type_id: number;
  make_or_model: string | null;
  asset_status_id: number;
  asset_status: string | null;
  description: string | null;
  name: string | null;
  default_storage_location_id: number | null;
  current_status: string | null;
  storage_location_name: string | null;
  returns_to_storage: string | null;
  storage_location_address_display_name: string | null;
  storage_area: string | null;
  pull_notes: string | null;
  status_message: string | null;
  in_progress_reservation_count: number;
  quantity_available_in_storage: number;
  status_message_expires: string | null;
  projected_future_balance: number;
  cost: AmountOnlyCost | null;
  current_storage_footprint: number;
  dimensions_length: number | null;
  projected_future_footprint: number;
  dimensions_width: number | null;
  dimensions_unit: string | null;
  dimensions_height: number | null;
  volume_unit: string | null;
  dimensions_notes: string | null;
  has_complete_dimensions: boolean;
  dimensions_packaged_length: number | null;
  dimensions_packaged_width: number | null;
  dimensions_packaged_height: number | null;
  dimensions_packaged_notes: string | null;
  weight: number | null;
  weight_notes: string | null;
  weight_packaged: number | null;
  weight_packaged_notes: string | null;
  integration_metadata_field_1: string | null;
  integration_metadata_field_2: string | null;
  integration_metadata_field_3: string | null;
  integration_metadata_field_4: string | null;
  integration_metadata_field_5: string | null;
  asset_created_timestamp: string;
  weight_unit: string | null;
  tags: string[] | null;
  optional_accessories: AssetAccessory[] | null;
  custom_fields: AssetCustomField[] | null;
  images: AssetImageMetadata[] | null;
  reservations: AssetReservation[] | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface AssetAccessory {
  id: number;
  optional_accessory_status_id: number;
  optional_accessory_status: string | null;
  name: string | null;
  description: string | null;
  max_quantity: number;
  default_quantity: number;
  optional_accessory_created_timestamp: string;
}

export interface AssetAvailability {
  asset_id: number;
  asset_type_id: number;
  is_advisory: boolean;
  is_asset_owned_by_this_workspace: boolean;
  start_date: string | null;
  end_date: string | null;
  as_of_date: string | null;
  asset_reservation_policy_id: number | null;
  is_available_under_reservation_policy: boolean | null;
  overlapping_reservation_count: number | null;
  policy_conflict_count: number | null;
  is_requested_period_unchanged: boolean | null;
  quantity_available_in_storage: number | null;
  projected_future_balance: number | null;
  storage_locations: AssetAvailabilityStorageLocation[] | null;
}

export interface AssetAvailabilityStorageLocation {
  id: number;
  name: string | null;
  address_display_name: string | null;
  quantity_available_in_storage: number;
  projected_future_balance: number;
}

export interface AssetCostInput {
  amount: number;
}

export interface AssetCustomDateTime {
  start_date: string | null;
  end_date: string | null;
  start_time: string | null;
  end_time: string | null;
  timezone: string | null;
  notes: string | null;
}

export interface AssetCustomField {
  id: number;
  field_type_id: number;
  name: string | null;
  is_multi_line: boolean;
  value: string | null;
  value_state: string | null;
  file: AssetFileMetadata | null;
  date_time: AssetCustomDateTime | null;
  url: AssetCustomUrl | null;
}

export interface AssetCustomFieldDefinition {
  id: number;
  field_type_id: number;
  field_type: string | null;
  name: string | null;
  is_multi_line: boolean;
  display_rank: number;
  options: string[] | null;
  is_hidden: boolean;
  is_filterable: boolean;
}

export interface AssetCustomUrl {
  url: string | null;
  display_name: string | null;
}

export interface AssetFileMetadata {
  id: number;
  filename: string | null;
  description: string | null;
  attachment_created_timestamp: string;
}

export interface AssetImageGalleryWithRecordRevision {
  record_revision: string | null;
  images: AssetImageInfo[] | null;
}

export interface AssetImageInfo {
  asset_id: number;
  image_filename: string | null;
  display_rank: number;
  image_last_update_timestamp: string;
}

export interface AssetImageMetadata {
  display_rank: number;
  image_filename: string | null;
  image_last_update_timestamp: string;
}

export interface AssetLite {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  asset_type_id: number;
  asset_status_id: number;
  asset_status: string | null;
  name: string | null;
  current_status: string | null;
  returns_to_storage: string | null;
  in_progress_reservation_count: number;
  quantity_available_in_storage: number;
  projected_future_balance: number;
  current_storage_footprint: number;
  projected_future_footprint: number;
  dimensions_unit: string | null;
  volume_unit: string | null;
  has_complete_dimensions: boolean;
}

export interface AssetReservation {
  id: number;
  asset_type_id: number;
  asset_id: number;
  event_id: number | null;
  event_name: string | null;
  reservation_date: string | null;
  return_date: string | null;
  storage_location_id: number | null;
  quantity_adjustment: number | null;
  notes: string | null;
  shipping_logistics_id: number;
  quantity: number;
  is_flagged: boolean;
  is_starred: boolean;
  is_checked: boolean;
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
}

export interface AssetReservationAccessory {
  id: number;
  optional_accessory_id: number;
  name: string | null;
  quantity: number;
}

export interface AssetReservationAttachment {
  id: number;
  filename: string | null;
  attachment_created_timestamp: string;
}

export interface AssetReservationCancellationOptionsResponse {
  asset_type_id: number;
  asset_id: number;
  reservation_id: number;
  is_event_reservation: boolean;
  can_cancel: boolean;
  can_choose_inventory_outcome: boolean;
  is_recorded_history: boolean;
  suggested_inventory_outcome: string | null;
  has_suggested_outcome: boolean;
  requires_explicit_inventory_outcome: boolean;
  unavailable_message: string | null;
  inventory_outcomes: AssetReservationCancellationOutcome[] | null;
  can_record_return: boolean;
  suggested_return_quantity: number | null;
  suggested_return_date: string | null;
  suggested_receiving_storage_location_id: number | null;
  receiving_storage_locations: AssetReservationCancellationReceivingLocation[] | null;
}

export interface AssetReservationCancellationOutcome {
  value: string | null;
  label: string | null;
  effect: string | null;
}

export interface AssetReservationCancellationReceivingLocation {
  id: number;
  name: string | null;
}

export interface AssetReservationDetails {
  related_items?: RelatedItemLink[] | null;
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  asset_type_id: number;
  asset_id: number;
  asset_name: string | null;
  is_asset_owned_by_this_workspace: boolean;
  event_id: number | null;
  event_name: string | null;
  reservation_date: string | null;
  return_date: string | null;
  storage_location_id: number | null;
  storage_location_name: string | null;
  quantity: number;
  quantity_adjustment: number | null;
  is_quantity_editable: boolean;
  notes: string | null;
  shipping_logistics_id: number;
  is_flagged: boolean;
  is_starred: boolean;
  is_checked: boolean;
  asset_reservation_created_timestamp: string;
  optional_accessories: AssetReservationAccessory[] | null;
  logistical_records: AssetReservationLogisticalRecord[] | null;
  attachments: AssetReservationAttachment[] | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface AssetReservationLogisticalRecord {
  id: number;
  asset_type_id: number;
  reservation_id: number;
  asset_id: number;
  record_type_id: number;
  record_type: string | null;
  record_date: string | null;
  description: string | null;
  logistical_record_created_by: UserReference | null;
  logistical_record_created_timestamp: string;
}

export interface AssetsReservationsOptionalAccessoriesInputItem {
  optional_accessory_id: number;
  quantity: number;
}

export interface BoothService {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  event_id: number;
  event_name: string | null;
  booth_service_type_id: number;
  booth_service_type: string | null;
  acquisition_status_id: number;
  acquisition_status: string | null;
  description: string | null;
  notes: string | null;
  reserve_by_date: string | null;
  order_date: string | null;
  order_confirmation_number: string | null;
  vendor_name: string | null;
  vendor_point_of_contact: string | null;
  vendor_phone: string | null;
  vendor_email: string | null;
  vendor_website_url: string | null;
  payment_status_id: number;
  payment_status: PaymentStatusReference | null;
  payment_due_date: string | null;
  next_payment_due_date: string | null;
  payment_notes: string | null;
  invoice_attachment: ScopedAttachment | null;
  cost: Cost | null;
  related_items?: RelatedItemLink[] | null;
  audio_video?: BoothServiceAudioVideoFields | null;
  signage?: BoothServiceSignageFields | null;
  flooring?: BoothServiceFlooringFields | null;
  floral?: BoothServiceFloralFields | null;
  furniture?: BoothServiceFurnitureFields | null;
  lead_retrieval?: BoothServiceLeadRetrievalFields | null;
  utility?: BoothServiceUtilityFields | null;
  material_handling?: BoothServiceMaterialHandlingFields | null;
  labor?: BoothServiceLaborFields | null;
  meeting_space?: BoothServiceMeetingSpaceFields | null;
  catering?: BoothServiceCateringFields | null;
  booth_structure?: BoothServiceBoothStructureFields | null;
  media?: BoothServiceMediaFields | null;
  refrigeration?: BoothServiceRefrigerationFields | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface BoothServiceAudioVideoFields {
  equipment_services_required?: string | null;
  display_screen_requirements?: string | null;
  audio_microphone_requirements?: string | null;
  playback_source_requirements?: string | null;
  mounting_placement_requirements?: string | null;
  power_connectivity_requirements?: string | null;
  setup_testing_requirements?: string | null;
}

export interface BoothServiceBoothStructureFields {
  exhibit_structure_type_id?: number | null;
  booth_size_footprint?: string | null;
  structure_components?: string | null;
  configuration_layout_requirements?: string | null;
  height_structural_requirements?: string | null;
  graphics_included?: boolean | null;
  flooring_included?: boolean | null;
  furniture_included?: boolean | null;
  included_components_services?: string | null;
  drawing_rendering_required?: boolean | null;
  drawing_rendering_due_date?: string | null;
  drawing_rendering_approval_status_id?: number | null;
  other_structure_requirements?: string | null;
  installation_dismantle_coverage_id?: number | null;
}

export interface BoothServiceCateringFields {
  service_meal_period?: string | null;
  food_beverage_menu_requirements?: string | null;
  expected_guest_count?: string | null;
  service_style?: string | null;
  dietary_allergy_requirements?: string | null;
  serving_supplies_requirements?: string | null;
  equipment_requirements?: string | null;
  utility_requirements?: string | null;
  service_area_placement?: string | null;
  replenishment_service_requirements?: string | null;
  service_staff_requirements?: string | null;
}

export interface BoothServiceFlooringFields {
  flooring_type?: string | null;
  color_finish?: string | null;
  area_dimensions?: string | null;
  padding_required?: boolean | null;
  edge_transition_requirements?: string | null;
  installation_requirements?: string | null;
  removal_requirements?: string | null;
}

export interface BoothServiceFloralFields {
  arrangement_decor_type?: string | null;
  quantity?: string | null;
  color_theme?: string | null;
  placement?: string | null;
  container_planter_requirements?: string | null;
  refresh_maintenance_requirements?: string | null;
  removal_pickup_requirements?: string | null;
}

export interface BoothServiceFurnitureFields {
  furniture_items_required?: string | null;
  dimensions_size?: string | null;
  color_finish?: string | null;
  placement_area?: string | null;
  assembly_placement_requirements?: string | null;
  return_pickup_requirements?: string | null;
}

export interface BoothServiceLaborFields {
  scope_of_work?: string | null;
  crew_size?: string | null;
  estimated_labor_hours?: string | null;
  work_area?: string | null;
  skill_classification_requirements?: string | null;
  tools_equipment_requirements?: string | null;
  special_instructions?: string | null;
  work_phase_id?: number | null;
  booth_components_materials?: string | null;
  specialty_discipline?: string | null;
  required_credentials?: string | null;
  forklift_type_capacity?: string | null;
  operator_included?: boolean | null;
  lift_material_description?: string | null;
  pickup_placement_requirements?: string | null;
  service_frequency?: string | null;
  transportation_type?: string | null;
  people_materials_transported?: string | null;
  vehicle_capacity_requirements?: string | null;
  pickup_drop_off_requirements?: string | null;
  security_service_type?: string | null;
  access_coverage_requirements?: string | null;
  role_function?: string | null;
  skills_qualifications?: string | null;
  language_requirements?: string | null;
  dress_uniform_requirements?: string | null;
  training_briefing_requirements?: string | null;
  rigging_scope?: string | null;
  suspended_item_structure?: string | null;
  number_of_rigging_points?: string | null;
  height?: string | null;
  motor_hoist_requirements?: string | null;
  engineering_drawing_required?: boolean | null;
  drawing_due_date?: string | null;
  approval_status_id?: number | null;
  cleaning_services_required?: number[] | null;
  forklift_service_hours?: string | null;
  heaviest_load_weight?: string | null;
  total_suspended_weight?: string | null;
}

export interface BoothServiceLeadRetrievalFields {
  provider_platform?: string | null;
  device_license_type?: string | null;
  number_of_devices_licenses?: string | null;
  pickup_delivery_method?: string | null;
  training_requirements?: string | null;
  data_export_integration_requirements?: string | null;
  return_required?: boolean | null;
  return_deadline?: string | null;
  return_drop_off_instructions?: string | null;
  app_access_instructions?: string | null;
}

export interface BoothServiceMaterialHandlingFields {
  material_freight_description?: string | null;
  number_of_pieces?: string | null;
  estimated_weight?: string | null;
  freight_handling_classification?: string | null;
  freight_routing_id?: number | null;
  empty_container_storage_required?: boolean | null;
  return_handling_required?: boolean | null;
  special_equipment_handling_requirements?: string | null;
  storage_retrieval_requirements?: string | null;
}

export interface BoothServiceMediaFields {
  coverage_type_id?: number | null;
  coverage_scope_requirements?: string | null;
  shot_list_key_moments?: string | null;
  estimated_coverage_hours?: number | null;
  deliverables?: string | null;
  editing_post_production_requirements?: string | null;
  delivery_format_resolution?: string | null;
  delivery_due_date?: string | null;
  usage_licensing_requirements?: string | null;
  special_instructions?: string | null;
}

export interface BoothServiceMeetingSpaceFields {
  room_space_name?: string | null;
  capacity?: string | null;
  room_setup_seating_arrangement?: string | null;
  access_credential_requirements?: string | null;
  signage_requirements?: string | null;
  other_space_requirements?: string | null;
  room_space_location?: string | null;
  av_included?: boolean | null;
  internet_included?: boolean | null;
  catering_included?: boolean | null;
  included_services_amenities_details?: string | null;
}

export interface BoothServiceRefrigerationFields {
  equipment_items_required?: string | null;
  capacity_dimension_requirements?: string | null;
  temperature_requirements?: string | null;
  power_requirements?: string | null;
  water_drain_requirements?: string | null;
  placement_installation_requirements?: string | null;
  delivery_pickup_requirements?: string | null;
  return_cleaning_requirements?: string | null;
}

export interface BoothServiceSignageFields {
  sign_graphic_type?: string | null;
  quantity?: string | null;
  dimensions?: string | null;
  material_finish?: string | null;
  placement_location?: string | null;
  mounting_installation_requirements?: string | null;
  artwork_specifications?: string | null;
  artwork_due_date?: string | null;
  artwork_status_id?: number | null;
  delivery_installation_due_date?: string | null;
}

export interface BoothServiceTypeDefinition {
  id: number;
  name: string | null;
  description: string | null;
  details_tab_name: string | null;
}

export interface BoothServiceUtilityFields {
  quantity?: string | null;
  service_location?: string | null;
  installation_requirements?: string | null;
  equipment_served?: string | null;
  service_outlet_type?: string | null;
  voltage?: string | null;
  amperage?: string | null;
  distribution_power_requirements?: string | null;
  water_service_type?: string | null;
  supply_required?: boolean | null;
  drain_required?: boolean | null;
  connection_type?: string | null;
  number_of_connections?: string | null;
  bandwidth_requirement?: string | null;
  dedicated_connection_required?: boolean | null;
  static_ip_required?: boolean | null;
  public_ip_required?: boolean | null;
  utility_requirements?: string | null;
  supply_connection_requirements?: string | null;
  drain_connection_requirements?: string | null;
  pressure_flow_requirements?: string | null;
  utility_type?: string | null;
  twenty_four_hour_power_required?: boolean | null;
  required_air_pressure?: string | null;
  required_airflow?: string | null;
  air_supply_requirements?: string | null;
  service_power_rating?: string | null;
  air_connection_size_type?: string | null;
}

export interface CopiedEventFileOutcome {
  kind: string | null;
  source_record_id: number;
  source_file_id: number;
  filename: string | null;
  status: string | null;
  id: number | null;
  reason: string | null;
}

export interface CopiedEventTaskReference {
  source_task_id: number;
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
}

export interface Cost {
  amount: number;
  cost_center_breakdown: CostCenterBreakdown[] | null;
}

export interface CostCenter {
  id: number | null;
  name: string | null;
}

export interface CostCenterBreakdown {
  cost_center_id: number | null;
  cost_center: string | null;
  charge: number;
}

export interface CostCenterReportRow {
  cost_center_id: number | null;
  cost_center: string | null;
  expense_type: string | null;
  event_id: number | null;
  event_name: string | null;
  booth_reservation: number;
  booth_services: number;
  attendee_registration_and_tickets: number;
  travel_reservations: number;
  giveaways: number;
  shipments: number;
  sponsorships: number;
  event_activities: number;
  misc_expenses_and_credits: number;
  total: number;
}

export interface CostInput {
  amount?: number;
  cost_center_breakdown?: CostInputCostCenterBreakdownItem[];
}

export interface CostInputCostCenterBreakdownItem {
  cost_center_id?: number | null;
  charge: number;
  /** Optional and read-only: the cost center name a read returns, so a cost can be sent back unchanged. It is ignored; the line is saved by cost_center_id, and a name that doesn't match that cost center is explained in a warning. */
  cost_center?: string | null;
}

export interface CreditStatusReference {
  id: number;
  name: string | null;
}

export interface CustomEventFieldReference {
  label: string | null;
  value: string | null;
  notes: string | null;
  field_name: string | null;
  field_type: string | null;
  field_event_tab: string | null;
}

export interface CustomFieldFileAttachment {
  field_name: string | null;
  field_label: string | null;
  is_hidden: boolean;
  file_attachment: ScopedAttachment | null;
}

export interface Event {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  name: string | null;
  start_date: string | null;
  end_date: string | null;
  participation_type_id: number;
  participation_type: string | null;
  format_id: number;
  format: string | null;
  star_rating: number;
  tags: string[] | null;
  website_url: string | null;
  venue_name: string | null;
  venue_address: string | null;
  venue_location_display_name: string | null;
  venue_address_latitude: string | null;
  venue_address_longitude: string | null;
  booth_size: string | null;
  booth_number: string | null;
  booth_reservation_status_id: number;
  booth_reservation_status: string | null;
  booth_reserve_by_date: string | null;
  booth_date_reserved: string | null;
  budget_booth_reservation: number;
  budget_booth_services: number;
  budget_attendee_registrations: number;
  budget_travel: number;
  budget_giveaways: number;
  budget_shipments: number;
  budget_event_activities: number;
  budget_misc_expenses: number;
  budget_sponsorships: number;
  total_sum_event_budgets: number;
  booth_reservation_cost: Cost | null;
  cost_booth_reservation: number;
  booth_reservation_payment_status_id: number | null;
  booth_reservation_payment_status: string | null;
  booth_reservation_payment_due_date: string | null;
  booth_reservation_next_payment_due_date: string | null;
  booth_reservation_payment_notes: string | null;
  booth_reservation_invoice_attachment: ScopedAttachment | null;
  cost_booth_services: number;
  cost_attendee_registrations: number;
  cost_travel_reservations: number;
  cost_giveaways: number;
  cost_shipments: number;
  cost_event_activities: number;
  cost_misc_expenses: number;
  cost_sponsorships: number;
  total_sum_event_costs: number;
  event_notes: string | null;
  booth_notes: string | null;
  budget_notes: string | null;
  roi_notes: string | null;
  roi_num_leads: number;
  roi_num_impressions_booth: number;
  roi_num_impressions_sponsorships: number;
  roi_num_impressions_media: number;
  roi_num_meetings_existing_customers: number;
  roi_num_meetings_new_customers: number;
  roi_amount_actual_sales: number;
  roi_amount_potential_sales: number;
  roo_score: number | null;
  event_created_timestamp: string | null;
  event_last_update_timestamp: string;
  event_created_by: UserReference | null;
  custom_fields: CustomEventFieldReference[] | null;
  task_sections: TaskSectionReference[] | null;
  tasks: TaskReference[] | null;
  misc_expenses_credits: EventMiscExpenseCreditReference[] | null;
  integration_metadata_field_1: string | null;
  integration_metadata_field_2: string | null;
  integration_metadata_field_3: string | null;
  integration_metadata_field_4: string | null;
  integration_metadata_field_5: string | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface EventAttendeeRoleDefinition {
  id: number;
  name: string | null;
  is_custom: boolean;
}

export interface EventCollectionAttachment {
  id: number;
  filename: string | null;
  description: string | null;
  is_invoice: boolean;
  attachment_created_timestamp: string;
}

export interface EventCopyResult {
  source_event_id: number;
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  name: string | null;
  start_date: string | null;
  end_date: string | null;
  tasks_copied: number;
  files_queued: number;
  files_skipped: number;
  tasks: CopiedEventTaskReference[] | null;
  files: CopiedEventFileOutcome[] | null;
}

export interface EventCost {
  id: number;
  cost_type_id: number;
  cost_type: string | null;
  cost_subtype: string | null;
  details: string | null;
  cost: Cost | null;
  amount: number;
  amount_cost_center_breakdown: CostCenterBreakdown[] | null;
  payment_due_date: string | null;
  payment_status: PaymentStatusReference | null;
  next_payment_due_date: string | null;
  next_partial_payment_due_date: string | null;
  payment_notes: string | null;
  event: EventReference | null;
}

export interface EventCostType {
  id: number;
  name: string | null;
}

export interface EventDateGroup {
  event_id: number;
  date_type_id: number;
  date_type: string | null;
  dates: EventDateItem[] | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface EventDateItem {
  date: string | null;
  start_time: string | null;
  end_time: string | null;
  timezone: string | null;
  description: string | null;
}

export interface EventLite {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  name: string | null;
  start_date: string | null;
  end_date: string | null;
  participation_type_id: number;
  participation_type: string | null;
  format_id: number;
  format: string | null;
  star_rating: number;
  event_created_timestamp: string | null;
  event_last_update_timestamp: string;
  integration_metadata_field_1: string | null;
  integration_metadata_field_2: string | null;
  integration_metadata_field_3: string | null;
  integration_metadata_field_4: string | null;
  integration_metadata_field_5: string | null;
}

export interface EventMiscExpenseCredit {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  description: string | null;
  is_credit: boolean;
  expense_date: string | null;
  vendor_payee: string | null;
  reference_number: string | null;
  cost: Cost | null;
  notes: string | null;
  payment_due_date: string | null;
  payment_status: PaymentStatusReference | null;
  next_payment_due_date: string | null;
  next_partial_payment_due_date: string | null;
  payment_notes: string | null;
  expected_credit_date: string | null;
  credit_status: CreditStatusReference | null;
  credit_notes: string | null;
  invoice_attachment: ScopedAttachment | null;
  tagged_users: UserReference[] | null;
  event_id: number | null;
  event: EventReference | null;
  event_misc_expense_credit_created_timestamp: string;
  event_misc_expense_credit_last_update_timestamp: string;
  integration_metadata_field_1: string | null;
  integration_metadata_field_2: string | null;
  integration_metadata_field_3: string | null;
  integration_metadata_field_4: string | null;
  integration_metadata_field_5: string | null;
  related_items?: RelatedItemLink[] | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface EventMiscExpenseCreditReference {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  description: string | null;
  is_credit: boolean;
  cost: Cost | null;
  notes: string | null;
  payment_due_date: string | null;
  payment_status: PaymentStatusReference | null;
  next_payment_due_date: string | null;
  next_partial_payment_due_date: string | null;
  payment_notes: string | null;
  invoice_attachment: ScopedAttachment | null;
  event_misc_expense_credit_created_timestamp: string;
  event_misc_expense_credit_last_update_timestamp: string;
}

export interface EventParticipationType {
  id: number;
  name: string | null;
}

export interface EventReference {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  name: string | null;
  start_date: string | null;
  end_date: string | null;
  participation_type_id: number;
  participation_type: string | null;
  format_id: number;
  format: string | null;
  event_created_timestamp: string | null;
  event_last_update_timestamp: string;
}

export interface EventTabDefinition {
  id: number;
  name: string | null;
}

/** The service's audio video details. */
export interface EventsBoothServicesAudioVideoInput {
  /** Equipment / Services Required. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
  equipment_services_required?: string | null;
  /** Display / Screen Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
  display_screen_requirements?: string | null;
  /** Audio / Microphone Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
  audio_microphone_requirements?: string | null;
  /** Playback / Input Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
  playback_source_requirements?: string | null;
  /** Mounting / Placement Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
  mounting_placement_requirements?: string | null;
  /** Power / Network Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
  power_connectivity_requirements?: string | null;
  /** Installation / Testing Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
  setup_testing_requirements?: string | null;
}

/** The service's booth structure details. */
export interface EventsBoothServicesBoothStructureInput {
  /** Exhibit / Structure Type. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
  exhibit_structure_type_id?: number | null;
  /** Exhibit Footprint / Dimensions. Optional text; up to 400 characters. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  booth_size_footprint?: string | null;
  /** Structural Components Supplied. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
  structure_components?: string | null;
  /** Layout Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
  configuration_layout_requirements?: string | null;
  /** Height / Structural Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
  height_structural_requirements?: string | null;
  /** Graphics Included. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  graphics_included?: boolean | null;
  /** Flooring Included. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  flooring_included?: boolean | null;
  /** Furniture Included. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  furniture_included?: boolean | null;
  /** Included Items / Services. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
  included_components_services?: string | null;
  /** Drawing / Rendering Required. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  drawing_rendering_required?: boolean | null;
  /** Drawing / Rendering Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  drawing_rendering_due_date?: string | null;
  /** Drawing / Rendering Approval Status. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
  drawing_rendering_approval_status_id?: number | null;
  /** Additional Structure Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
  other_structure_requirements?: string | null;
  /** Installation / Dismantle Coverage. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
  installation_dismantle_coverage_id?: number | null;
}

/** The service's catering details. */
export interface EventsBoothServicesCateringInput {
  /** Meal / Service Type. Optional text; up to 400 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  service_meal_period?: string | null;
  /** Food / Beverage / Menu Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
  food_beverage_menu_requirements?: string | null;
  /** Number of People to Serve. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  expected_guest_count?: string | null;
  /** Service Style. Optional text; up to 400 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  service_style?: string | null;
  /** Dietary / Allergy Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
  dietary_allergy_requirements?: string | null;
  /** Serving Supplies Needed. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
  serving_supplies_requirements?: string | null;
  /** Equipment Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
  equipment_requirements?: string | null;
  /** Utility Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
  utility_requirements?: string | null;
  /** Serving / Setup Location. Optional text; up to 400 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  service_area_placement?: string | null;
  /** Vendor Replenishment / Cleanup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
  replenishment_service_requirements?: string | null;
  /** Vendor Service Staff Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
  service_staff_requirements?: string | null;
}

/** The service's flooring details. */
export interface EventsBoothServicesFlooringInput {
  /** Flooring Type. Optional text; up to 400 characters. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  flooring_type?: string | null;
  /** Color / Finish. Optional text; up to 400 characters. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  color_finish?: string | null;
  /** Flooring Area / Dimensions. Optional text; up to 400 characters. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  area_dimensions?: string | null;
  /** Padding Required. Use true, false or JSON null for Not Specified. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  padding_required?: boolean | null;
  /** Edge / Transition Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 4. */
  edge_transition_requirements?: string | null;
  /** Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 4. */
  installation_requirements?: string | null;
  /** Removal Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 4. */
  removal_requirements?: string | null;
}

/** The service's floral details. */
export interface EventsBoothServicesFloralInput {
  /** Arrangement / Decor Type. Optional text; up to 400 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  arrangement_decor_type?: string | null;
  /** Quantity. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  quantity?: string | null;
  /** Color / Theme. Optional text; up to 400 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  color_theme?: string | null;
  /** Placement. Optional text; up to 400 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  placement?: string | null;
  /** Container / Planter Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 5. */
  container_planter_requirements?: string | null;
  /** Refresh / Maintenance Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 5. */
  refresh_maintenance_requirements?: string | null;
  /** Removal / Pickup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 5. */
  removal_pickup_requirements?: string | null;
}

/** The service's furniture details. */
export interface EventsBoothServicesFurnitureInput {
  /** Furniture / Items Needed. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 6. */
  furniture_items_required?: string | null;
  /** Size / Dimensions. Optional text; up to 400 characters. Applies to service type 6. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  dimensions_size?: string | null;
  /** Color / Finish. Optional text; up to 400 characters. Applies to service type 6. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  color_finish?: string | null;
  /** Placement Location. Optional text; up to 400 characters. Applies to service type 6. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  placement_area?: string | null;
  /** Assembly / Placement Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 6. */
  assembly_placement_requirements?: string | null;
  /** Return / Pickup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 6. */
  return_pickup_requirements?: string | null;
}

/** The service's labor details. */
export interface EventsBoothServicesLaborInput {
  /** Scope of Work. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 12, 13, 14, 15, 16, 19, 21. */
  scope_of_work?: string | null;
  /** Vendor Crew Size. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service types 11, 12, 14, 15, 16, 19, 21, 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  crew_size?: string | null;
  /** Estimated Total Labor Hours. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service types 11, 12, 14, 15, 16, 19, 21, 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  estimated_labor_hours?: string | null;
  /** Work Area. Optional text; up to 400 characters. Applies to service types 11, 12, 13, 14, 15, 16, 19, 21, 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  work_area?: string | null;
  /** Required Trade / Skills. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 13, 15, 16, 19, 23. */
  skill_classification_requirements?: string | null;
  /** Tools / Equipment Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 12, 13, 15, 16, 19, 21, 23. */
  tools_equipment_requirements?: string | null;
  /** Additional Vendor Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 12, 13, 14, 15, 16, 19, 21, 23. */
  special_instructions?: string | null;
  /** Work Phase. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
  work_phase_id?: number | null;
  /** Booth Components / Materials Involved. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 11. */
  booth_components_materials?: string | null;
  /** Specialty / Discipline. Optional text; up to 400 characters. Applies to service type 12. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  specialty_discipline?: string | null;
  /** Required Credentials / Certifications. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 12. */
  required_credentials?: string | null;
  /** Forklift Type / Capacity. Optional text; up to 400 characters. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  forklift_type_capacity?: string | null;
  /** Operator Included. Use true, false or JSON null for Not Specified. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  operator_included?: boolean | null;
  /** Items / Materials to Be Lifted. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 13. */
  lift_material_description?: string | null;
  /** Pickup / Placement Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 13. */
  pickup_placement_requirements?: string | null;
  /** Cleaning Frequency. Optional text; up to 400 characters. Applies to service type 14. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  service_frequency?: string | null;
  /** Transport Method. Optional text; up to 400 characters. Applies to service type 15. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  transportation_type?: string | null;
  /** Materials / Equipment Being Transported. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 15. */
  people_materials_transported?: string | null;
  /** Transport Equipment / Capacity Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 15. */
  vehicle_capacity_requirements?: string | null;
  /** Pickup / Drop-off Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 15. */
  pickup_drop_off_requirements?: string | null;
  /** Security Service Type. Optional text; up to 400 characters. Applies to service type 16. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  security_service_type?: string | null;
  /** Access / Coverage Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 16. */
  access_coverage_requirements?: string | null;
  /** Staff Role(s). Optional text; up to 400 characters. Applies to service type 21. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  role_function?: string | null;
  /** Skills / Qualifications. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 21. */
  skills_qualifications?: string | null;
  /** Language Requirements. Optional text; up to 400 characters. Applies to service type 21. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  language_requirements?: string | null;
  /** Dress / Uniform Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 21. */
  dress_uniform_requirements?: string | null;
  /** Training / Briefing Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 21. */
  training_briefing_requirements?: string | null;
  /** Rigging Scope. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 23. */
  rigging_scope?: string | null;
  /** Suspended Item / Structure. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 23. */
  suspended_item_structure?: string | null;
  /** Number of Rigging Points. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  number_of_rigging_points?: string | null;
  /** Required Hanging Height. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  height?: string | null;
  /** Motor / Hoist Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 23. */
  motor_hoist_requirements?: string | null;
  /** Engineering / Rigging Drawing Required. Use true, false or JSON null for Not Specified. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  engineering_drawing_required?: boolean | null;
  /** Drawing Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  drawing_due_date?: string | null;
  /** Rigging Drawing Approval Status. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
  approval_status_id?: number | null;
  /** Cleaning Services Required. Send an array of JSON integers. JSON null or an empty array leaves the selection empty. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
  cleaning_services_required?: number[] | null;
  /** Estimated Forklift Service Hours. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  forklift_service_hours?: string | null;
  /** Heaviest Load Weight. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  heaviest_load_weight?: string | null;
  /** Estimated Total Suspended Weight. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  total_suspended_weight?: string | null;
}

/** The service's lead retrieval details. */
export interface EventsBoothServicesLeadRetrievalInput {
  /** Platform / System. Optional text; up to 400 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  provider_platform?: string | null;
  /** Device / License Type. Optional text; up to 400 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  device_license_type?: string | null;
  /** Number of Devices / Licenses. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  number_of_devices_licenses?: string | null;
  /** Device Delivery / Pickup Method. Optional text; up to 400 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  pickup_delivery_method?: string | null;
  /** Training Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7. */
  training_requirements?: string | null;
  /** Data Export / Integration Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7. */
  data_export_integration_requirements?: string | null;
  /** Device Return Required. Use true, false or JSON null for Not Specified. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  return_required?: boolean | null;
  /** Device Return Deadline. Use YYYY-MM-DD without a time or time zone. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  return_deadline?: string | null;
  /** Device Return / Drop-off Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7. */
  return_drop_off_instructions?: string | null;
  /** App / Access Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7. */
  app_access_instructions?: string | null;
}

/** The service's material handling details. */
export interface EventsBoothServicesMaterialHandlingInput {
  /** Material / Freight Description. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 10. */
  material_freight_description?: string | null;
  /** Number of Pieces. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  number_of_pieces?: string | null;
  /** Estimated Total Weight. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  estimated_weight?: string | null;
  /** Freight Packaging / Handling Category. Optional text; up to 400 characters. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  freight_handling_classification?: string | null;
  /** Inbound Freight Route. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
  freight_routing_id?: number | null;
  /** Empty Container Storage Required. Use true, false or JSON null for Not Specified. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  empty_container_storage_required?: boolean | null;
  /** Outbound Handling Required. Use true, false or JSON null for Not Specified. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  return_handling_required?: boolean | null;
  /** Special Equipment / Handling Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 10. */
  special_equipment_handling_requirements?: string | null;
  /** Storage / Retrieval Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 10. */
  storage_retrieval_requirements?: string | null;
}

/** The service's media details. */
export interface EventsBoothServicesMediaInput {
  /** Coverage Type. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
  coverage_type_id?: number | null;
  /** Coverage Scope / Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
  coverage_scope_requirements?: string | null;
  /** Subjects / Shot List / Key Moments. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
  shot_list_key_moments?: string | null;
  /** Estimated Coverage Hours. Use a nonnegative number up to 9,999,999.99 with at most two decimal places. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  estimated_coverage_hours?: number | null;
  /** Deliverables. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
  deliverables?: string | null;
  /** Editing / Post-Production Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
  editing_post_production_requirements?: string | null;
  /** Delivery Format / Resolution. Optional text; up to 400 characters. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  delivery_format_resolution?: string | null;
  /** Media Delivery Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  delivery_due_date?: string | null;
  /** Usage / Licensing Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
  usage_licensing_requirements?: string | null;
  /** Special Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
  special_instructions?: string | null;
}

/** The service's meeting space details. */
export interface EventsBoothServicesMeetingSpaceInput {
  /** Room / Space Name. Optional text; up to 400 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  room_space_name?: string | null;
  /** Room Capacity. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  capacity?: string | null;
  /** Room Setup / Seating Arrangement. Optional text; up to 400 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  room_setup_seating_arrangement?: string | null;
  /** Access / Credential Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20. */
  access_credential_requirements?: string | null;
  /** Room Signage Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20. */
  signage_requirements?: string | null;
  /** Other Space Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20. */
  other_space_requirements?: string | null;
  /** Room / Space Location. Optional text; up to 400 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  room_space_location?: string | null;
  /** A/V Included. Use true, false or JSON null for Not Specified. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  av_included?: boolean | null;
  /** Internet Included. Use true, false or JSON null for Not Specified. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  internet_included?: boolean | null;
  /** Catering Included. Use true, false or JSON null for Not Specified. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  catering_included?: boolean | null;
  /** Included Services / Amenities Details. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20. */
  included_services_amenities_details?: string | null;
}

/** The service's refrigeration details. */
export interface EventsBoothServicesRefrigerationInput {
  /** Equipment / Items Required. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
  equipment_items_required?: string | null;
  /** Capacity / Dimension Requirements. Optional text; up to 400 characters. Applies to service type 27. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  capacity_dimension_requirements?: string | null;
  /** Temperature Requirements. Optional text; up to 400 characters. Applies to service type 27. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  temperature_requirements?: string | null;
  /** Power Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
  power_requirements?: string | null;
  /** Water / Drain Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
  water_drain_requirements?: string | null;
  /** Placement / Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
  placement_installation_requirements?: string | null;
  /** Delivery / Pickup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
  delivery_pickup_requirements?: string | null;
  /** Return / Cleaning Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
  return_cleaning_requirements?: string | null;
}

/** The service's signage details. */
export interface EventsBoothServicesSignageInput {
  /** Graphic / Printed Item Type. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  sign_graphic_type?: string | null;
  /** Quantity. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  quantity?: string | null;
  /** Finished Dimensions. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  dimensions?: string | null;
  /** Material / Finish. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  material_finish?: string | null;
  /** Display / Placement Location. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  placement_location?: string | null;
  /** Delivery / Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 3. */
  mounting_installation_requirements?: string | null;
  /** Artwork File Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 3. */
  artwork_specifications?: string | null;
  /** Artwork Submission Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  artwork_due_date?: string | null;
  /** Artwork Approval Status. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
  artwork_status_id?: number | null;
  /** Delivery / Installation Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  delivery_installation_due_date?: string | null;
}

/** The service's utility details. */
export interface EventsBoothServicesUtilityInput {
  /** Number of Outlets / Power Drops. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  quantity?: string | null;
  /** Power Connection Location(s). Optional text; up to 400 characters. Applies to service types 8, 9, 17, 18, 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  service_location?: string | null;
  /** Power Drop / Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 8, 9, 17, 18, 26. */
  installation_requirements?: string | null;
  /** Equipment Being Powered. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 8, 9, 17, 18, 26. */
  equipment_served?: string | null;
  /** Service / Outlet Type. Optional text; up to 400 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  service_outlet_type?: string | null;
  /** Voltage (V). Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  voltage?: string | null;
  /** Amperage (A). Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  amperage?: string | null;
  /** Power Distribution Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 8. */
  distribution_power_requirements?: string | null;
  /** Water Service Type. Optional text; up to 400 characters. Applies to service type 9. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  water_service_type?: string | null;
  /** Water Supply Required. Use true, false or JSON null for Not Specified. Applies to service type 9. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  supply_required?: boolean | null;
  /** Drain Connection Required. Use true, false or JSON null for Not Specified. Applies to service type 9. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  drain_required?: boolean | null;
  /** Connection Type. Optional text; up to 400 characters. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  connection_type?: string | null;
  /** Number of Water / Drain Connections. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service types 9, 17, 18, 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  number_of_connections?: string | null;
  /** Bandwidth / Speed Requirement. Optional text; up to 400 characters. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  bandwidth_requirement?: string | null;
  /** Dedicated Connection Required. Use true, false or JSON null for Not Specified. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  dedicated_connection_required?: boolean | null;
  /** Static IP Required. Use true, false or JSON null for Not Specified. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  static_ip_required?: boolean | null;
  /** Public IP Required. Use true, false or JSON null for Not Specified. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  public_ip_required?: boolean | null;
  /** Utility Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 17. */
  utility_requirements?: string | null;
  /** Water Supply Connection Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 9. */
  supply_connection_requirements?: string | null;
  /** Drain Connection Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 9. */
  drain_connection_requirements?: string | null;
  /** Pressure / Flow Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 9. */
  pressure_flow_requirements?: string | null;
  /** Utility Type. Optional text; up to 400 characters. Applies to service type 17. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  utility_type?: string | null;
  /** 24-Hour Power Required. Use true, false or JSON null for Not Specified. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  twenty_four_hour_power_required?: boolean | null;
  /** Required Air Pressure. Optional text; up to 300 characters. Applies to service type 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  required_air_pressure?: string | null;
  /** Required Airflow. Optional text; up to 300 characters. Applies to service type 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  required_airflow?: string | null;
  /** Air Supply Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 26. */
  air_supply_requirements?: string | null;
  /** Service Power Rating (W / kW). Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
  service_power_rating?: string | null;
  /** Connection Size / Type. Optional text; up to 300 characters. Applies to service type 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
  air_connection_size_type?: string | null;
}

export interface EventsDatesDatesInputItem {
  date: string;
  start_time?: string | null;
  end_time?: string | null;
  timezone?: string | null;
  description?: string | null;
}

/** The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
export interface EventsPlaybookActivitiesBoothOperationsInput {
  /** Area Or Station. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  area_or_station?: string | null;
  /** Required Headcount. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  required_headcount?: string | null;
  /** Team Staffing Requirements. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  team_staffing_requirements?: string | null;
  /** On Site Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  on_site_contact_name?: string | null;
  /** On Site Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  on_site_contact_phone?: string | null;
  /** On Site Contact Email. Optional text, up to 320 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  on_site_contact_email?: string | null;
  /** Materials Equipment. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  materials_equipment?: string | null;
  /** Handoff Instructions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  handoff_instructions?: string | null;
  /** Blocking Issue. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
  blocking_issue?: string | null;
  /** Inspection Result. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  inspection_result_id?: number | null;
  /** Inspection Scope Type. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  inspection_scope_type?: string | null;
  /** Issues Deficiencies. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  issues_deficiencies?: string | null;
  /** Corrective Action Followup. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  corrective_action_follow_up?: string | null;
  /** Execution Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  execution_status_id?: number | null;
  /** Staffing Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  staffing_status_id?: number | null;
}

/** The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
export interface EventsPlaybookActivitiesMealBreakInput {
  /** Purpose. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  purpose_id?: number | null;
  /** Host Or Sponsor. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  host_or_sponsor?: string | null;
  /** Reservation Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  reservation_status_id?: number | null;
  /** Reservation Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  reservation_name?: string | null;
  /** Reservation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  reservation_number?: string | null;
  /** Party Size. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  party_size?: string | null;
  /** Dietary Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  dietary_requirements?: string | null;
  /** Restaurant Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  restaurant_contact_name?: string | null;
  /** Restaurant Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  restaurant_contact_phone?: string | null;
  /** Seating Arrangement. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  seating_arrangement_id?: number | null;
  /** Guests Attendees. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  guests_attendees?: string | null;
  /** Reservation Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  reservation_deadline?: string | null;
}

/** The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
export interface EventsPlaybookActivitiesMeetingInput {
  /** Meeting Format. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  meeting_format_id?: number | null;
  /** Organization. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  organization?: string | null;
  /** Virtual Meeting URL. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  virtual_meeting_url?: string | null;
  /** Purpose. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
  purpose?: string | null;
  /** Agenda. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
  agenda?: string | null;
  /** Preparation Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  preparation_requirements?: string | null;
  /** Desired Outcome. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
  desired_outcome?: string | null;
  /** Actual Outcome. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
  actual_outcome?: string | null;
  /** Next Steps. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
  next_steps?: string | null;
  /** Follow Up Date. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  follow_up_date?: string | null;
  /** External Attendees. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  external_attendees?: string | null;
}

/** The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
export interface EventsPlaybookActivitiesNetworkingInput {
  /** Host Or Sponsor. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  host_or_sponsor?: string | null;
  /** Preparation Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  preparation_requirements?: string | null;
  /** RSVP Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  rsvp_status_id?: number | null;
  /** Access Level. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  access_level_id?: number | null;
  /** Attendance Priority. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  attendance_priority_id?: number | null;
  /** Internal Objective. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  internal_objective?: string | null;
  /** Invited Audience. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  invited_audience?: string | null;
  /** Dress Code. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  dress_code_id?: number | null;
  /** Confirmation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  confirmation_number?: string | null;
  /** Guest Allowance. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  guest_allowance?: string | null;
  /** Meeting Point. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  meeting_point?: string | null;
  /** RSVP Registration URL. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  rsvp_registration_url?: string | null;
  /** Expected Attendance. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  expected_attendance?: string | null;
  /** Team Meet Up Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  team_meet_up_time?: string | null;
  /** Admission Registration Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  admission_registration_required?: boolean | null;
  /** Admission Ticket Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  admission_ticket_required?: boolean | null;
  /** Admission Invitation Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  admission_invitation_required?: boolean | null;
  /** Admission Credential Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  admission_credential_required?: boolean | null;
  /** Rsvp Registration Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  rsvp_registration_deadline?: string | null;
}

/** The Planning fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
export interface EventsPlaybookActivitiesPlanningInput {
  /** Planning Notes. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
  notes?: string | null;
  /** Planning Contacts. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  contacts?: string | null;
}

/** The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
export interface EventsPlaybookActivitiesPresentationInput {
  /** Session Number. Optional text, up to 100 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  session_number?: string | null;
  /** Track. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  track?: string | null;
  /** Organizer. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  organizer?: string | null;
  /** Report Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  report_time?: string | null;
  /** Room Access Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  room_access_time?: string | null;
  /** Audience. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  audience?: string | null;
  /** Expected Attendance. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  expected_attendance?: string | null;
  /** Room Setup. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  room_setup_id?: number | null;
  /** Session Abstract. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  session_abstract?: string | null;
  /** Learning Objectives. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  learning_objectives?: string | null;
  /** A/V Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  av_requirements?: string | null;
  /** Material Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  material_requirements?: string | null;
  /** Submission Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  submission_deadline?: string | null;
  /** Rehearsal Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  rehearsal_required?: boolean | null;
  /** Speaker Preparation Notes. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  speaker_preparation_notes?: string | null;
  /** Speakers Participants. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  speakers_participants?: string | null;
  /** Submission Portal Link. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  submission_portal_url?: string | null;
  /** Report Location. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  report_location?: string | null;
  /** Recording Audio. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  recording_audio?: boolean | null;
  /** Recording Video. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  recording_video?: boolean | null;
  /** Recording Livestream. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  recording_livestream?: boolean | null;
  /** Recording Photography. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  recording_photography?: boolean | null;
  /** Q&A Live Audience Questions. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  qa_live_audience_questions?: boolean | null;
  /** Q&A Moderated. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  qa_moderated?: boolean | null;
  /** Q&A Pre Submitted. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  qa_pre_submitted?: boolean | null;
  /** Submission Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  submission_status_id?: number | null;
  /** Rehearsal Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  rehearsal_status_id?: number | null;
  /** Materials Due Date. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  materials_due_date?: string | null;
  /** Session Format. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  session_format_id?: number | null;
  /** Session Join Link. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  session_join_url?: string | null;
}

/** The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
export interface EventsPlaybookActivitiesRegistrationInput {
  /** Credential Details. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  credential_details?: string | null;
  /** Confirmation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  confirmation_number?: string | null;
  /** Required Documents Items. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  required_documents_items?: string | null;
  /** Escalation Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  escalation_contact_name?: string | null;
  /** Escalation Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  escalation_contact_phone?: string | null;
  /** Escalation Contact Email. Optional text, up to 320 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  escalation_contact_email?: string | null;
  /** Issue Notes. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
  issue_notes?: string | null;
  /** Status. Check-in / Registration offers 6 Not Checked In, 7 Checked In and 12 Issue / Blocked. Other offers 1 Not Started, 2 In Progress, 11 Completed and 12 Issue / Blocked. Send a JSON integer from the current activity type's choices, or JSON null for no choice. */
  status_id?: number | null;
}

/** The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
export interface EventsPlaybookActivitiesSpecialEventInput {
  /** Required Headcount. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  required_headcount?: string | null;
  /** Staffing Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  staffing_status_id?: number | null;
  /** Participant Registration Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  participant_registration_status_id?: number | null;
  /** Participant Waiver Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  participant_waiver_status_id?: number | null;
  /** Organizer. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  organizer?: string | null;
  /** Ticket Confirmation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  ticket_confirmation_number?: string | null;
  /** Participation Instructions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  participation_instructions?: string | null;
  /** Attire Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  attire_requirements?: string | null;
  /** Capacity Group Size. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  capacity_group_size?: string | null;
  /** Waiver Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  waiver_required?: boolean | null;
  /** Waiver Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  waiver_status_id?: number | null;
  /** Eligibility Restrictions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  eligibility_restrictions?: string | null;
  /** Weather Dependent. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  weather_dependent?: boolean | null;
  /** Contingency Plan. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  contingency_plan?: string | null;
  /** Safety Instructions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  safety_instructions?: string | null;
  /** Emergency Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  emergency_contact_name?: string | null;
  /** Emergency Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  emergency_contact_phone?: string | null;
  /** On Site Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  on_site_contact_name?: string | null;
  /** On Site Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  on_site_contact_phone?: string | null;
  /** On Site Contact Email. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  on_site_contact_email?: string | null;
  /** Report Checkin Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  report_checkin_time?: string | null;
  /** Meeting Checkin Point. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  meeting_checkin_point?: string | null;
  /** Participants Guests. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  participants_guests?: string | null;
  /** Admission Registration Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  admission_registration_required?: boolean | null;
  /** Admission Ticket Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  admission_ticket_required?: boolean | null;
  /** Admission Invitation Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  admission_invitation_required?: boolean | null;
  /** Admission Credential Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  admission_credential_required?: boolean | null;
  /** Registration Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
  registration_status_id?: number | null;
  /** Registration Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  registration_deadline?: string | null;
  /** Registration URL. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  registration_url?: string | null;
  /** Waiver Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
  waiver_deadline?: string | null;
  /** Preparation Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  preparation_requirements?: string | null;
  /** Floor Walk Exhibitors Areas. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  floor_walk_exhibitors_areas?: string | null;
  /** Floor Walk Visit Focus. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
  floor_walk_visit_focus?: string | null;
}

export interface EventsShipmentsComponentsInputItem {
  /** The existing component id, only on PATCH. It must belong to this Shipment. Omit it for a new component, or to match an unchanged component by all its values. */
  id?: number | null;
  /** An optional Shipment component type id (Shipment Item Type) from GET /v1/references/shipment_component_types. Null means Not Specified. */
  component_type_id?: number | null;
  /** Optional literal text up to 100 characters. At least one component detail must be supplied. */
  description?: string | null;
  /** Optional literal tracking number up to 125 characters. */
  tracking_number?: string | null;
  /** Optional nonnegative length with at most two decimal places, in the workspace measurement units returned with the Shipment. */
  dimensions_length?: number | null;
  /** Optional nonnegative width with at most two decimal places, in the workspace measurement units returned with the Shipment. */
  dimensions_width?: number | null;
  /** Optional nonnegative height with at most two decimal places, in the workspace measurement units returned with the Shipment. */
  dimensions_height?: number | null;
  /** Optional nonnegative weight with at most two decimal places, in the workspace measurement units returned with the Shipment. */
  weight?: number | null;
}

export interface Giveaway {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  event_id: number;
  event_name: string | null;
  name: string | null;
  item_source_id: number | null;
  acquisition_status_id: number | null;
  acquire_by_date: string | null;
  supplier_source: string | null;
  contact_name: string | null;
  contact_email: string | null;
  contact_phone: string | null;
  product_order_url: string | null;
  acquired_date: string | null;
  order_reference_number: string | null;
  planned_quantity: string | null;
  entry_method_id: number | null;
  entry_rules_url: string | null;
  selection_distribution_method_id: number | null;
  number_of_winners_recipients: string | null;
  must_be_present_to_win: boolean | null;
  payment_status_id: number;
  payment_due_date: string | null;
  next_payment_due_date: string | null;
  payment_notes: string | null;
  invoice_attachment: ScopedAttachment | null;
  notes: string | null;
  item_package_details: string | null;
  branding_customization: string | null;
  preparation_requirements: string | null;
  handling_storage_requirements: string | null;
  intended_use_recipients: string | null;
  eligibility_restrictions: string | null;
  fulfillment_instructions: string | null;
  results_follow_up: string | null;
  item_source: string | null;
  acquisition_status: string | null;
  entry_method: string | null;
  selection_distribution_method: string | null;
  payment_status: PaymentStatusReference | null;
  cost: Cost | null;
  related_items?: RelatedItemLink[] | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface IdValuePair {
  id: string | null;
  value: string | null;
}

export interface ImportedTaskReference {
  source_task_id: number;
  id: number;
}

export interface InformationDocument {
  field_name: string | null;
  url: string | null;
  file_attachment: ScopedAttachment | null;
}

export interface InventoryAdjustmentDetails {
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  id: number;
  asset_id: number;
  asset_name: string | null;
  storage_location_id: number | null;
  storage_location_name: string | null;
  effective_date: string | null;
  return_date: string | null;
  quantity_adjustment: number;
  quantity: number;
  is_increase: boolean;
  is_quantity_editable: boolean;
  description: string | null;
  shipping_logistics_id: number;
  is_flagged: boolean;
  is_starred: boolean;
  is_checked: boolean;
  inventory_adjustment_created_timestamp: string;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface MiscAnnualExpenseCost {
  id: number;
  budget_year: number;
  description: string | null;
  planned_amount: number;
  cost: Cost | null;
  actual_amount: number;
  actual_amount_cost_center_breakdown: CostCenterBreakdown[] | null;
}

export interface ObjectiveEntry {
  id: number;
  event_id: number;
  event_name: string | null;
  objective_type_id: number;
  objective_type: string | null;
  name: string | null;
  importance_id: number;
  importance: string | null;
  achievement_rating: number | null;
  objective_created_timestamp: string;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface ObjectiveTypeDefinition {
  id: number;
  name: string | null;
  is_custom: boolean;
}

export interface PaymentStatusReference {
  id: number;
  name: string | null;
}

export interface PermissionOrContentRestriction {
  type: string | null;
  permission_id?: number | null;
  content_restriction?: string | null;
  name: string | null;
  requires_permission_ids: number[] | null;
  allowed_with_permission_ids?: number[] | null;
  turns_on?: string[] | null;
  roles: AccessRoleOption[] | null;
}

export interface PlaybookActivity {
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  related_items?: RelatedItemLink[] | null;
  id: number;
  event_id: number;
  event_name: string | null;
  title: string | null;
  description: string | null;
  activity_type_id: number;
  activity_status_id: number;
  our_role_id: number | null;
  day_type_id: number;
  day_number: number;
  is_all_day: boolean;
  start_time: string | null;
  end_time: string | null;
  timezone: string | null;
  location: string | null;
  tagged_users: UserReference[] | null;
  created_by: UserReference | null;
  booth_operations: PlaybookBoothOperationFields | null;
  meeting: PlaybookMeetingFields | null;
  presentation: PlaybookPresentationFields | null;
  networking: PlaybookNetworkingFields | null;
  meal_break: PlaybookMealBreakFields | null;
  registration: PlaybookRegistrationFields | null;
  special_event: PlaybookSpecialEventFields | null;
  planning: PlaybookPlanningFields | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface PlaybookActivityCost {
  id: number;
  event_id: number;
  event_name: string | null;
  playbook_activity_id: number;
  description: string | null;
  vendor_payee: string | null;
  reference_number: string | null;
  expense_date: string | null;
  notes: string | null;
  payment_status_id: number;
  payment_status: PaymentStatusReference | null;
  payment_due_date: string | null;
  next_payment_due_date: string | null;
  payment_notes: string | null;
  invoice_attachment: ScopedAttachment | null;
  cost: Cost | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface PlaybookActivityTypeDefinition {
  id: number;
  name: string | null;
  description: string | null;
  category_id: number;
  category: string | null;
  display_rank: number;
}

export interface PlaybookBoothOperationFields {
  area_or_station: string | null;
  required_headcount: string | null;
  team_staffing_requirements: string | null;
  on_site_contact_name: string | null;
  on_site_contact_phone: string | null;
  on_site_contact_email: string | null;
  materials_equipment: string | null;
  handoff_instructions: string | null;
  blocking_issue: string | null;
  inspection_result_id: number | null;
  inspection_scope_type: string | null;
  issues_deficiencies: string | null;
  corrective_action_follow_up: string | null;
  execution_status_id: number | null;
  staffing_status_id: number | null;
}

export interface PlaybookMealBreakFields {
  purpose_id: number | null;
  host_or_sponsor: string | null;
  reservation_status_id: number | null;
  reservation_name: string | null;
  reservation_number: string | null;
  party_size: string | null;
  dietary_requirements: string | null;
  restaurant_contact_name: string | null;
  restaurant_contact_phone: string | null;
  seating_arrangement_id: number | null;
  guests_attendees: string | null;
  reservation_deadline: string | null;
}

export interface PlaybookMeetingFields {
  meeting_format_id: number | null;
  organization: string | null;
  virtual_meeting_url: string | null;
  purpose: string | null;
  agenda: string | null;
  preparation_requirements: string | null;
  desired_outcome: string | null;
  actual_outcome: string | null;
  next_steps: string | null;
  follow_up_date: string | null;
  external_attendees: string | null;
}

export interface PlaybookNetworkingFields {
  host_or_sponsor: string | null;
  preparation_requirements: string | null;
  rsvp_status_id: number | null;
  access_level_id: number | null;
  attendance_priority_id: number | null;
  internal_objective: string | null;
  invited_audience: string | null;
  dress_code_id: number | null;
  confirmation_number: string | null;
  guest_allowance: string | null;
  meeting_point: string | null;
  rsvp_registration_url: string | null;
  expected_attendance: string | null;
  team_meet_up_time: string | null;
  admission_registration_required: boolean | null;
  admission_ticket_required: boolean | null;
  admission_invitation_required: boolean | null;
  admission_credential_required: boolean | null;
  rsvp_registration_deadline: string | null;
}

export interface PlaybookPlanningFields {
  notes: string | null;
  contacts: string | null;
}

export interface PlaybookPresentationFields {
  session_number: string | null;
  track: string | null;
  organizer: string | null;
  report_time: string | null;
  room_access_time: string | null;
  audience: string | null;
  expected_attendance: string | null;
  room_setup_id: number | null;
  session_abstract: string | null;
  learning_objectives: string | null;
  av_requirements: string | null;
  material_requirements: string | null;
  submission_deadline: string | null;
  rehearsal_required: boolean | null;
  speaker_preparation_notes: string | null;
  speakers_participants: string | null;
  submission_portal_url: string | null;
  report_location: string | null;
  recording_audio: boolean | null;
  recording_video: boolean | null;
  recording_livestream: boolean | null;
  recording_photography: boolean | null;
  qa_live_audience_questions: boolean | null;
  qa_moderated: boolean | null;
  qa_pre_submitted: boolean | null;
  submission_status_id: number | null;
  rehearsal_status_id: number | null;
  materials_due_date: string | null;
  session_format_id: number | null;
  session_join_url: string | null;
}

export interface PlaybookRegistrationFields {
  credential_details: string | null;
  confirmation_number: string | null;
  required_documents_items: string | null;
  escalation_contact_name: string | null;
  escalation_contact_phone: string | null;
  escalation_contact_email: string | null;
  issue_notes: string | null;
  status_id: number | null;
}

export interface PlaybookSpecialEventFields {
  required_headcount: string | null;
  staffing_status_id: number | null;
  participant_registration_status_id: number | null;
  participant_waiver_status_id: number | null;
  organizer: string | null;
  ticket_confirmation_number: string | null;
  participation_instructions: string | null;
  attire_requirements: string | null;
  capacity_group_size: string | null;
  waiver_required: boolean | null;
  waiver_status_id: number | null;
  eligibility_restrictions: string | null;
  weather_dependent: boolean | null;
  contingency_plan: string | null;
  safety_instructions: string | null;
  emergency_contact_name: string | null;
  emergency_contact_phone: string | null;
  on_site_contact_name: string | null;
  on_site_contact_phone: string | null;
  on_site_contact_email: string | null;
  report_checkin_time: string | null;
  meeting_checkin_point: string | null;
  participants_guests: string | null;
  admission_registration_required: boolean | null;
  admission_ticket_required: boolean | null;
  admission_invitation_required: boolean | null;
  admission_credential_required: boolean | null;
  registration_status_id: number | null;
  registration_deadline: string | null;
  registration_url: string | null;
  waiver_deadline: string | null;
  preparation_requirements: string | null;
  floor_walk_exhibitors_areas: string | null;
  floor_walk_visit_focus: string | null;
}

export interface RelatedItemLink {
  id: number;
  related_item_id: number;
  related_item_exhibitday_url: string | null;
  related_item_type_id: number;
  related_item_type: string | null;
  related_item_asset_type_id: number | null;
  related_item_name: string | null;
  related_item_created_timestamp: string;
}

export interface RelatedItemLinkDetail {
  id: number;
  event_id: number;
  source_item_id: number;
  source_item_exhibitday_url: string | null;
  source_item_type_id: number;
  source_item_type: string | null;
  source_item_asset_type_id: number | null;
  source_item_name: string | null;
  related_item_id: number;
  related_item_exhibitday_url: string | null;
  related_item_type_id: number;
  related_item_type: string | null;
  related_item_asset_type_id: number | null;
  related_item_name: string | null;
  related_item_created_timestamp: string;
}

export interface RelatedItemTypeDefinition {
  id: number;
  name: string | null;
  uses_asset_type_id: boolean;
  can_link_to_type_ids: number[] | null;
}

export interface RelatedItemsLinkResult {
  changed: boolean;
  list_data: RelatedItemLink[] | null;
}

export interface RelatedItemsRelatedItemsInputItem {
  /** The type of the record to link, from GET /v1/references/related_item_types: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration. */
  related_item_type_id: number;
  /** The ID of the record to link, for the type in related_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services); 4 Shipment: the Shipment ID (GET /v1/events/shipments) */
  related_item_id: number;
  /** Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type. */
  related_item_asset_type_id?: number | null;
}

export interface RelatedItemsUnlinkResult {
  changed: boolean;
  removed_ids: number[] | null;
}

export interface ScopedAttachment {
  id: number;
  filename: string | null;
  attachment_created_timestamp: string;
}

export interface ScopedInvoiceAttachment {
  invoice_attachment: ScopedAttachment | null;
}

export interface SearchResult {
  record_type: string | null;
  matched_on: string | null;
  api_url: string | null;
  event: EventLite | null;
  task: TaskLite | null;
  asset: AssetLite | null;
  user: UserReference | null;
}

export interface Shipment {
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  related_items?: RelatedItemLink[] | null;
  id: number;
  event_id: number;
  event_name: string | null;
  carrier: string | null;
  tracking_url: string | null;
  shipment_status: string | null;
  payment_status: PaymentStatusReference | null;
  dimensions_unit: string | null;
  weight_unit: string | null;
  components: ShipmentComponent[] | null;
  cost: Cost | null;
  name: string | null;
  tracking_number: string | null;
  carrier_id: number | null;
  other_carrier_name: string | null;
  pickup_date: string | null;
  delivery_date: string | null;
  pickup_location: string | null;
  delivery_location: string | null;
  notes: string | null;
  payment_status_id: number;
  payment_due_date: string | null;
  next_payment_due_date: string | null;
  payment_notes: string | null;
  invoice_attachment: ScopedAttachment | null;
  shipment_status_id: number | null;
  service_level: string | null;
  shipment_reference_number: string | null;
  pickup_contact_name: string | null;
  pickup_contact_email: string | null;
  pickup_contact_phone: string | null;
  pickup_instructions: string | null;
  delivery_contact_name: string | null;
  delivery_contact_email: string | null;
  delivery_contact_phone: string | null;
  delivery_instructions: string | null;
  packing_handling_requirements: string | null;
  received_by: string | null;
  delivery_exception_notes: string | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface ShipmentCarrierDefinition {
  id: number;
  name: string | null;
  display_name: string | null;
  is_active: boolean;
  display_rank: number;
  allows_carrier_name: boolean;
  carrier_name_max_length: number | null;
}

export interface ShipmentComponent {
  id: number;
  component_type_id: number | null;
  component_type: string | null;
  description: string | null;
  tracking_number: string | null;
  dimensions_length: number | null;
  dimensions_width: number | null;
  dimensions_height: number | null;
  weight: number | null;
}

export interface ShipmentComponentTypeDefinition {
  id: number;
  name: string | null;
}

export interface Sponsorship {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  event_id: number;
  event_name: string | null;
  name: string | null;
  acquisition_status_id: number;
  acquisition_status: string | null;
  acquire_by_date: string | null;
  acquired_date: string | null;
  agreement_confirmation_number: string | null;
  organizer_provider: string | null;
  contact_name: string | null;
  contact_email: string | null;
  contact_phone: string | null;
  portal_url: string | null;
  benefits_inclusions: string | null;
  coverage_placement_details: string | null;
  conditions_restrictions: string | null;
  materials_contributions_required: string | null;
  submission_delivery_instructions: string | null;
  key_dates_deadlines: string | null;
  benefits_received_outstanding: string | null;
  notes: string | null;
  payment_status_id: number;
  payment_status: PaymentStatusReference | null;
  payment_due_date: string | null;
  next_payment_due_date: string | null;
  payment_notes: string | null;
  invoice_attachment: ScopedAttachment | null;
  cost: Cost | null;
  related_items?: RelatedItemLink[] | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface StaffEntry {
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  related_items?: RelatedItemLink[] | null;
  id: number;
  event_id: number;
  event_name: string | null;
  attendee: UserReference | null;
  attendee_role_id: number;
  attendee_role: string | null;
  attendance_format_id: number | null;
  attendance_format: string | null;
  registration_type: string | null;
  registration_confirmation_number: string | null;
  registration_url: string | null;
  notes: string | null;
  payment_status_id: number;
  payment_status: PaymentStatusReference | null;
  payment_due_date: string | null;
  next_payment_due_date: string | null;
  payment_notes: string | null;
  invoice_attachment: ScopedAttachment | null;
  cost: Cost | null;
  created_by: UserReference | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface StatusResponse {
  status_code: number;
  status: string | null;
  message: string | null;
  /** Errors only: what kind of error this is. invalid_request (400): A parameter is missing or has an invalid value (error_params names it when the API can tell). */
  error_code?: string | null;
  errors: string[] | null;
  /** Errors only: the request parameters the errors refer to ([] when the API cannot tell). */
  error_params?: string[] | null;
  /** Warnings for unknown, unsupported, ignored or defaulted parameters, and for empty values sent on an update (on a create, an empty value means no value). Warnings can also report attachments that could not be copied to an inventory return. A successful response can include warnings */
  warnings?: string[] | null;
  /** Errors only: this request's id, also in the X-Request-Id header. Quote it when you contact support. */
  request_id?: string | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface StorageCollateralTransaction {
  id: number;
  asset_id: number;
  asset_name: string | null;
  asset_status_id: number;
  storage_location_id: number;
  storage_location_name: string | null;
  effective_date: string | null;
  return_date: string | null;
  quantity_adjustment: number;
  quantity: number;
  is_quantity_editable: boolean;
  inventory_balance_on_date: number;
  is_event_reservation: boolean;
  reservation_id: number | null;
  inventory_adjustment_id: number | null;
  event_id: number | null;
  event_name: string | null;
  notes: string | null;
  shipping_logistics_id: number;
  is_flagged: boolean;
  is_starred: boolean;
  is_checked: boolean;
  collateral_transaction_created_timestamp: string;
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
}

export interface StorageLocationDetails {
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  id: number;
  name: string | null;
  address: string | null;
  address_display_name: string | null;
  point_of_contact_name: string | null;
  point_of_contact_phone: string | null;
  point_of_contact_email: string | null;
  storage_location_created_timestamp: string;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface Task {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  event_task_section_id: number | null;
  event_task_section: string | null;
  display_rank: number;
  name: string | null;
  due_date: string | null;
  assignee: UserReference | null;
  assigned_by?: UserReference | null;
  contributors?: UserReference[] | null;
  is_completed: boolean;
  task_completed_timestamp: string | null;
  task_completed_by: UserReference | null;
  details: string | null;
  comments: TaskCommentReference[] | null;
  event: EventReference | null;
  task_created_by: UserReference | null;
  task_created_timestamp: string;
  task_last_update_timestamp: string;
  integration_metadata_field_1: string | null;
  integration_metadata_field_2: string | null;
  integration_metadata_field_3: string | null;
  integration_metadata_field_4: string | null;
  integration_metadata_field_5: string | null;
  related_items?: RelatedItemLink[] | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface TaskComment {
  id: number;
  comment: string | null;
  comment_created_timestamp: string;
  comment_last_update_timestamp: string;
  commenter: UserReference | null;
  event_id: number | null;
  task_id: number | null;
  task: TaskReference | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface TaskCommentReference {
  id: number;
  comment: string | null;
  comment_created_timestamp: string;
  comment_last_update_timestamp: string;
  commenter: UserReference | null;
}

export interface TaskImportResult {
  source_event_id: number;
  event_id: number;
  tasks_copied: number;
  tasks: ImportedTaskReference[] | null;
}

export interface TaskLite {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  display_rank: number;
  name: string | null;
  due_date: string | null;
  assignee_user_id: string | null;
  assignee_display_name: string | null;
  is_completed: boolean;
  task_completed_timestamp_est: string | null;
  task_completed_by_user_id: string | null;
  event: EventReference | null;
  task_created_by_user_id: string | null;
  task_created_timestamp: string;
  task_last_update_timestamp: string;
  integration_metadata_field_1: string | null;
  integration_metadata_field_2: string | null;
  integration_metadata_field_3: string | null;
  integration_metadata_field_4: string | null;
  integration_metadata_field_5: string | null;
}

export interface TaskReference {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url: string | null;
  event_task_section_id: number | null;
  event_task_section: string | null;
  display_rank: number;
  name: string | null;
  due_date: string | null;
  assignee: UserReference | null;
  is_completed: boolean;
  task_completed_timestamp: string | null;
  task_created_timestamp: string;
  task_last_update_timestamp: string;
}

export interface TaskSectionDetail {
  id: number;
  event_id: number;
  event_name: string | null;
  name: string | null;
  display_rank: number;
  task_section_created_timestamp: string | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface TaskSectionReference {
  id: number;
  name: string | null;
  display_rank: number;
}

export interface TravelReservation {
  id: number;
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  event_id: number;
  event_name: string | null;
  reservation_type_id: number | null;
  booking_status_id: number | null;
  book_by_date: string | null;
  date_booked: string | null;
  booking_url: string | null;
  cancellation_instructions: string | null;
  vehicle_drop_off_location: string | null;
  reservation_number: string | null;
  origin_vendor_name: string | null;
  origin_flight_number: string | null;
  origin_reservation_item_info: string | null;
  origin_checkin_location: string | null;
  origin_checkin_date: string | null;
  origin_checkin_time: string | null;
  origin_reservation_details: string | null;
  origin_destination_location: string | null;
  origin_destination_date: string | null;
  origin_destination_time: string | null;
  origin_reservation_final_details: string | null;
  return_vendor_name: string | null;
  return_flight_number: string | null;
  return_reservation_item_info: string | null;
  return_checkin_location: string | null;
  return_checkin_date: string | null;
  return_checkin_time: string | null;
  return_reservation_details: string | null;
  return_destination_location: string | null;
  return_destination_date: string | null;
  return_destination_time: string | null;
  return_reservation_final_details: string | null;
  origin_vendor_address: string | null;
  notes: string | null;
  payment_status_id: number | null;
  payment_due_date: string | null;
  next_payment_due_date: string | null;
  payment_notes: string | null;
  invoice_attachment: ScopedAttachment | null;
  reservation_type: string | null;
  reservation_group: string | null;
  booking_status: string | null;
  payment_status: PaymentStatusReference | null;
  cost: Cost | null;
  tagged_users: UserReference[] | null;
  created_by: UserReference | null;
  related_items?: RelatedItemLink[] | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface TravelReservationTypeDefinition {
  id: number;
  name: string | null;
  group_id: number;
  group: string | null;
}

export interface User {
  id: string | null;
  /** The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution). */
  exhibitday_url: string | null;
  type: string | null;
  role: string | null;
  can_have_tasks_assigned: boolean;
  display_name: string | null;
  last_name: string | null;
  first_name: string | null;
  email: string | null;
  phone_number: string | null;
  organization: string | null;
  title: string | null;
  admin_notes: string | null;
}

export interface UserReference {
  id: string | null;
  /** The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution). */
  exhibitday_url: string | null;
  first_name: string | null;
  last_name: string | null;
  display_name: string | null;
  email: string | null;
  type: string | null;
  workspace_role: string | null;
  is_active: boolean | null;
}

export interface WorkspaceContentRestrictions {
  only_my_events: boolean;
  only_my_travel: boolean;
  only_my_playbook: boolean;
  only_my_activity: boolean;
  only_accessible_related_items: boolean;
}

export interface WorkspaceCustomEventFieldSetting {
  field_name: string | null;
  event_tab: string | null;
  field_type: string | null;
  field_label: string | null;
  options: string[] | null;
  is_hidden: boolean;
  is_filterable: boolean;
  id: number;
}

export interface WorkspaceDefaultAttendeeRole {
  id: number;
  name: string | null;
  state: string | null;
}

export interface WorkspaceInfo {
  id: number;
  name: string | null;
  num_events: number;
  num_tasks: number;
  num_assets: number;
}

export interface WorkspaceInvitation {
  id: number;
  email: string | null;
  status_id: number;
  status: string | null;
  workspace_role_id: number;
  workspace_role: string | null;
  invited_by: UserReference | null;
  invitation_created_timestamp: string | null;
  invitation_accepted_timestamp: string | null;
}

export interface WorkspaceInvitationCreated {
  id: number;
  email: string | null;
  status_id: number;
  status: string | null;
  workspace_role_id: number;
  workspace_role: string | null;
  invited_by: UserReference | null;
  invitation_created_timestamp: string | null;
  invitation_accepted_timestamp: string | null;
  permission_denials: WorkspaceInvitationPermissionDenial[] | null;
  content_restrictions: WorkspaceContentRestrictions | null;
  send_invitation_email: boolean | null;
  record_revision: string | null;
}

export interface WorkspaceInvitationInfo {
  id: number;
  email: string | null;
  status_id: number;
  status: string | null;
  workspace_role_id: number;
  workspace_role: string | null;
  invited_by: UserReference | null;
  invitation_created_timestamp: string | null;
  invitation_accepted_timestamp: string | null;
  permission_denials: WorkspaceInvitationPermissionDenial[] | null;
  content_restrictions: WorkspaceContentRestrictions | null;
  send_invitation_email: boolean | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface WorkspaceInvitationPermissionDenial {
  id: number;
  name: string | null;
}

export interface WorkspaceLog {
  id: number;
  log_entry_created_timestamp: string;
  actor_user_id: string | null;
  actor_display_name: string | null;
  log_entry: string | null;
  event_id: number | null;
  event_name: string | null;
  event_tab_id: number;
  task_id: number | null;
  task_name: string | null;
  asset_id: number | null;
  asset_name: string | null;
  storage_location_id: number | null;
  storage_location_name: string | null;
}

export interface WorkspaceMember {
  id: string | null;
  /** The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution). */
  exhibitday_url: string | null;
  is_resource: boolean;
  first_name: string | null;
  last_name: string | null;
  display_name: string | null;
  email: string | null;
  organization: string | null;
  title: string | null;
  phone_number: string | null;
  profile_photo_url: string | null;
  workspace_role_id: number;
  workspace_role: string | null;
  workspace_member_joined_timestamp: string | null;
  permissions: WorkspaceMemberAccess | null;
}

export interface WorkspaceMemberAccess {
  is_customization_available: boolean;
  grants: WorkspacePermission[] | null;
  content_restrictions: WorkspaceContentRestrictions | null;
}

export interface WorkspaceMemberInfo {
  id: string | null;
  /** The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution). */
  exhibitday_url: string | null;
  is_resource: boolean;
  first_name: string | null;
  last_name: string | null;
  display_name: string | null;
  email: string | null;
  organization: string | null;
  title: string | null;
  phone_number: string | null;
  profile_photo_url: string | null;
  workspace_role_id: number;
  workspace_role: string | null;
  workspace_member_joined_timestamp: string | null;
  permissions: WorkspaceMemberAccess | null;
  admin_notes: string | null;
  default_event_attendee_role: WorkspaceDefaultAttendeeRole | null;
}

export interface WorkspaceMemberInvolvement {
  involvements: string[] | null;
  event: EventLite | null;
}

export interface WorkspacePermission {
  id: number;
  name: string | null;
  is_allowed: boolean;
}

export interface WorkspaceSettings {
  name: string | null;
  timezone_id: string | null;
  workspace_currency_id: number;
  workspace_currency_code: string | null;
  workspace_currency_symbol: string | null;
  user_display_name_format_id: number;
  attendee_double_book_warning_mode_id: number;
  is_activity_feed_enabled: boolean;
  is_event_id_display_enabled: boolean;
  event_cards_view_mode_id: number;
  user_permission_denial_behavior_type_id: number;
  related_items_summary_mode_id: number;
  asset_weight_unit_type_id: number;
  asset_dimensions_unit_type_id: number;
  workspace_fiscal_year_start_month: number;
  ai_chatbot_availability_type_id: number | null;
  mcp_server_availability_type_id: number | null;
  is_mcp_deletion_allowed: boolean | null;
  available_options: WorkspaceSettingsAvailableOptions | null;
  /** The record's page in ExhibitDay. */
  exhibitday_url?: string | null;
  /** Identifies this version of the record. Included when you ask for it. */
  record_revision?: string | null;
}

export interface WorkspaceSettingsAvailableOptions {
  currencies: WorkspaceSettingsCurrencyOption[] | null;
  timezones: WorkspaceSettingsTimezoneOption[] | null;
  fiscal_year_start_months: WorkspaceSettingsMonthOption[] | null;
}

export interface WorkspaceSettingsCurrencyOption {
  id: number;
  name: string | null;
  code: string | null;
  symbol: string | null;
}

export interface WorkspaceSettingsMonthOption {
  id: number;
  name: string | null;
}

export interface WorkspaceSettingsTimezoneOption {
  id: string | null;
  name: string | null;
  utc_offset_minutes: number;
}

/** Team Member or Guest only. An object with any of only_my_events, only_my_travel, only_my_playbook, only_my_activity and only_accessible_related_items, each true or false. Leave a setting out for false. only_my_events, only_my_travel and only_my_playbook also turn on only_my_activity. */
export interface WorkspaceSettingsUsersInvitationsContentRestrictionsInput {
  only_my_events?: boolean;
  only_my_travel?: boolean;
  only_my_playbook?: boolean;
  only_my_activity?: boolean;
  only_accessible_related_items?: boolean;
}
