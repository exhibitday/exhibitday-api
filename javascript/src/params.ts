// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
import type { FileInput } from "./core.js";
import type { Asset, AssetCostInput, AssetsReservationsOptionalAccessoriesInputItem, Cost, CostInput, Event, EventsBoothServicesAudioVideoInput, EventsBoothServicesBoothStructureInput, EventsBoothServicesCateringInput, EventsBoothServicesFlooringInput, EventsBoothServicesFloralInput, EventsBoothServicesFurnitureInput, EventsBoothServicesLaborInput, EventsBoothServicesLeadRetrievalInput, EventsBoothServicesMaterialHandlingInput, EventsBoothServicesMediaInput, EventsBoothServicesMeetingSpaceInput, EventsBoothServicesRefrigerationInput, EventsBoothServicesSignageInput, EventsBoothServicesUtilityInput, EventsDatesDatesInputItem, EventsPlaybookActivitiesBoothOperationsInput, EventsPlaybookActivitiesMealBreakInput, EventsPlaybookActivitiesMeetingInput, EventsPlaybookActivitiesNetworkingInput, EventsPlaybookActivitiesPlanningInput, EventsPlaybookActivitiesPresentationInput, EventsPlaybookActivitiesRegistrationInput, EventsPlaybookActivitiesSpecialEventInput, EventsShipmentsComponentsInputItem, Giveaway, RelatedItemsRelatedItemsInputItem, Shipment, Sponsorship, Task, User, WorkspaceSettingsUsersInvitationsContentRestrictionsInput } from "./types.js";

/** Values for `events.boothServices.invoice.upload`. */
export interface EventsBoothServicesInvoiceUploadParams {
  /** The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response. */
  booth_service_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.boothServices.invoice.replace`. */
export interface EventsBoothServicesInvoiceReplaceParams {
  /** The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response. */
  booth_service_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.boothServices.attachments.list`. */
export interface EventsBoothServicesAttachmentsListParams {
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `events.boothServices.attachments.upload`. */
export interface EventsBoothServicesAttachmentsUploadParams {
  /** The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response. */
  booth_service_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `events.staff.invoice.upload`. */
export interface EventsStaffInvoiceUploadParams {
  /** The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response. */
  staff_entry_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.staff.invoice.replace`. */
export interface EventsStaffInvoiceReplaceParams {
  /** The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response. */
  staff_entry_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.staff.attachments.list`. */
export interface EventsStaffAttachmentsListParams {
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `events.staff.attachments.upload`. */
export interface EventsStaffAttachmentsUploadParams {
  /** The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response. */
  staff_entry_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `events.travelReservations.invoice.upload`. */
export interface EventsTravelReservationsInvoiceUploadParams {
  /** The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response. */
  travel_reservation_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.travelReservations.invoice.replace`. */
export interface EventsTravelReservationsInvoiceReplaceParams {
  /** The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response. */
  travel_reservation_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.travelReservations.attachments.list`. */
export interface EventsTravelReservationsAttachmentsListParams {
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `events.travelReservations.attachments.upload`. */
export interface EventsTravelReservationsAttachmentsUploadParams {
  /** The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response. */
  travel_reservation_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `events.giveaways.invoice.upload`. */
export interface EventsGiveawaysInvoiceUploadParams {
  /** The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response. */
  giveaway_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.giveaways.invoice.replace`. */
export interface EventsGiveawaysInvoiceReplaceParams {
  /** The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response. */
  giveaway_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.giveaways.attachments.list`. */
export interface EventsGiveawaysAttachmentsListParams {
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `events.giveaways.attachments.upload`. */
export interface EventsGiveawaysAttachmentsUploadParams {
  /** The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response. */
  giveaway_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `events.shipments.invoice.upload`. */
export interface EventsShipmentsInvoiceUploadParams {
  /** The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response. */
  shipment_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.shipments.invoice.replace`. */
export interface EventsShipmentsInvoiceReplaceParams {
  /** The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response. */
  shipment_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.shipments.attachments.list`. */
export interface EventsShipmentsAttachmentsListParams {
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `events.shipments.attachments.upload`. */
export interface EventsShipmentsAttachmentsUploadParams {
  /** The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response. */
  shipment_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `events.sponsorships.invoice.upload`. */
export interface EventsSponsorshipsInvoiceUploadParams {
  /** The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response. */
  sponsorship_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.sponsorships.invoice.replace`. */
export interface EventsSponsorshipsInvoiceReplaceParams {
  /** The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response. */
  sponsorship_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.sponsorships.attachments.list`. */
export interface EventsSponsorshipsAttachmentsListParams {
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `events.sponsorships.attachments.upload`. */
export interface EventsSponsorshipsAttachmentsUploadParams {
  /** The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response. */
  sponsorship_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `events.playbookActivities.attachments.list`. */
export interface EventsPlaybookActivitiesAttachmentsListParams {
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `events.playbookActivities.attachments.upload`. */
export interface EventsPlaybookActivitiesAttachmentsUploadParams {
  /** The ID of the Playbook activity, from Retrieve Playbook Activities (GET /v1/events/playbook_activities) or its add response. */
  playbook_activity_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `events.playbookActivityCosts.invoice.upload`. */
export interface EventsPlaybookActivityCostsInvoiceUploadParams {
  /** The ID of the Playbook cost entry. */
  playbook_activity_cost_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.playbookActivityCosts.invoice.replace`. */
export interface EventsPlaybookActivityCostsInvoiceReplaceParams {
  /** The ID of the Playbook cost entry. */
  playbook_activity_cost_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.miscExpensesCredits.invoice.upload`. */
export interface EventsMiscExpensesCreditsInvoiceUploadParams {
  /** The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response. */
  misc_expense_credit_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.miscExpensesCredits.invoice.replace`. */
export interface EventsMiscExpensesCreditsInvoiceReplaceParams {
  /** The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response. */
  misc_expense_credit_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.miscExpensesCredits.attachments.list`. */
export interface EventsMiscExpensesCreditsAttachmentsListParams {
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `events.miscExpensesCredits.attachments.upload`. */
export interface EventsMiscExpensesCreditsAttachmentsUploadParams {
  /** The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response. */
  misc_expense_credit_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `assets.storageLocations.capitalAssets.list`. */
export interface AssetsStorageLocationsCapitalAssetsListParams {
  /** The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`. */
  filter_by_asset_id?: number;
  /** Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets. */
  filter_by_asset_status_id?: number;
  /** Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters. */
  filter_by_asset_name_contains_text?: string;
  /** The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored. */
  filter_by_asset_tag?: string;
  /** The value to match in integration metadata field 1. */
  filter_by_integration_metadata_field_1?: string;
  /** The value to match in integration metadata field 2. */
  filter_by_integration_metadata_field_2?: string;
  /** The value to match in integration metadata field 3. */
  filter_by_integration_metadata_field_3?: string;
  /** The value to match in integration metadata field 4. */
  filter_by_integration_metadata_field_4?: string;
  /** The value to match in integration metadata field 5. */
  filter_by_integration_metadata_field_5?: string;
  /** The ID of a visible Asset text or dropdown custom field in your workspace. */
  filter_by_custom_field_value_setting_id?: number;
  /** The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field. */
  filter_by_custom_field_value_setting_value?: string;
  /** How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. */
  filter_by_custom_field_value_setting_match?: string;
  /** The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral. */
  filter_by_reservation_date_greater_than_or_equal_to?: string;
  /** The latest checkout date for Capital Assets or the latest Reservation Date for Collateral. */
  filter_by_reservation_date_smaller_than_or_equal_to?: string;
  /** The earliest reservation return date. Capital Assets only. */
  filter_by_reservation_return_date_greater_than_or_equal_to?: string;
  /** The latest reservation return date. Capital Assets only. */
  filter_by_reservation_return_date_smaller_than_or_equal_to?: string;
  /** The first day of the period you want to check. Send both overlap dates. Capital Assets only. */
  filter_by_reservation_overlaps_start_date?: string;
  /** The last day of the period you want to check. Send both overlap dates. Capital Assets only. */
  filter_by_reservation_overlaps_end_date?: string;
  /** Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused. */
  result_sort?: string;
  /** Maximum number of Assets to return. Omit to return all remaining matches. */
  limit?: number;
  /** Number of matching Assets to skip. */
  offset?: number;
  /** Set to `true` to include all reservations you can access for each full Asset result. */
  hydrate_reservations?: boolean;
}

/** Values for `assets.storageLocations.capitalAssets.listLites`. */
export interface AssetsStorageLocationsCapitalAssetsListLitesParams {
  /** The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`. */
  filter_by_asset_id?: number;
  /** Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets. */
  filter_by_asset_status_id?: number;
  /** Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters. */
  filter_by_asset_name_contains_text?: string;
  /** The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored. */
  filter_by_asset_tag?: string;
  /** The value to match in integration metadata field 1. */
  filter_by_integration_metadata_field_1?: string;
  /** The value to match in integration metadata field 2. */
  filter_by_integration_metadata_field_2?: string;
  /** The value to match in integration metadata field 3. */
  filter_by_integration_metadata_field_3?: string;
  /** The value to match in integration metadata field 4. */
  filter_by_integration_metadata_field_4?: string;
  /** The value to match in integration metadata field 5. */
  filter_by_integration_metadata_field_5?: string;
  /** The ID of a visible Asset text or dropdown custom field in your workspace. */
  filter_by_custom_field_value_setting_id?: number;
  /** The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field. */
  filter_by_custom_field_value_setting_value?: string;
  /** How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. */
  filter_by_custom_field_value_setting_match?: string;
  /** The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral. */
  filter_by_reservation_date_greater_than_or_equal_to?: string;
  /** The latest checkout date for Capital Assets or the latest Reservation Date for Collateral. */
  filter_by_reservation_date_smaller_than_or_equal_to?: string;
  /** The earliest reservation return date. Capital Assets only. */
  filter_by_reservation_return_date_greater_than_or_equal_to?: string;
  /** The latest reservation return date. Capital Assets only. */
  filter_by_reservation_return_date_smaller_than_or_equal_to?: string;
  /** The first day of the period you want to check. Send both overlap dates. Capital Assets only. */
  filter_by_reservation_overlaps_start_date?: string;
  /** The last day of the period you want to check. Send both overlap dates. Capital Assets only. */
  filter_by_reservation_overlaps_end_date?: string;
  /** Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused. */
  result_sort?: string;
  /** Maximum number of Assets to return. Omit to return all remaining matches. */
  limit?: number;
  /** Number of matching Assets to skip. */
  offset?: number;
  /** Set to `true` to include all reservations you can access for each full Asset result. */
  hydrate_reservations?: boolean;
}

/** Values for `assets.storageLocations.collateralTransactions.list`. */
export interface AssetsStorageLocationsCollateralTransactionsListParams {
  /** Only return transactions for this Collateral item. */
  filter_by_asset_id?: number;
  /** Only return transactions for Assets with the selected status. Omit to include both Active and Archived Assets. */
  filter_by_asset_status_id?: number;
  /** Only return transactions for Assets whose names contain this text. */
  filter_by_asset_name_contains_text?: string;
  /** Choose Event reservations or manual inventory changes. */
  filter_by_event_reservations_only?: boolean;
  /** Only return transactions effective on or after this date. */
  filter_by_effective_date_greater_than_or_equal_to?: string;
  /** Only return transactions effective on or before this date. */
  filter_by_effective_date_smaller_than_or_equal_to?: string;
  /** Order transactions by effective date or ID. Omit for effective date descending. Date ties use ID in the same direction. Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
  /** The maximum number of matching transactions to return. */
  limit?: number;
  /** The number of matching transactions to skip. */
  offset?: number;
}

/** Values for `assets.storageLocations.logs.list`. */
export interface AssetsStorageLocationsLogsListParams {
  /** Only return entries written by this user. */
  filter_by_actor_user_id?: string;
  /** Only return entries containing this text. */
  filter_by_log_entry_contains_text?: string;
  /** Only return entries at or after this timestamp. */
  filter_by_create_timestamp_greater_than_or_equal_to?: string;
  /** Only return entries at or before this timestamp. */
  filter_by_create_timestamp_smaller_than_or_equal_to?: string;
  /** Only return entries filed under this Event ID in your workspace’s history. */
  filter_by_event_id?: number;
  /** Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs. */
  filter_by_event_tab_id?: number;
  /** Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive. */
  filter_by_context_type?: string;
  /** Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
  /** The maximum number of matching entries to return. */
  limit?: number;
  /** The number of matching entries to skip. */
  offset?: number;
}

/** Values for `assets.reservations.attachments.list`. */
export interface AssetsReservationsAttachmentsListParams {
  /** The type of Asset being reserved. Capital tracks one item; Collateral tracks quantities. */
  asset_type_id: number;
  /** The ID of the Asset Reservation, from Retrieve Asset Reservations (GET /v1/assets/reservations) or its add response. */
  reservation_id: number;
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `assets.reservations.attachments.upload`. */
export interface AssetsReservationsAttachmentsUploadParams {
  /** The type of Asset being reserved. Capital tracks one item; Collateral tracks quantities. */
  asset_type_id: number;
  /** The ID of the Asset Reservation, from Retrieve Asset Reservations (GET /v1/assets/reservations) or its add response. */
  reservation_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `assets.reservations.logisticalRecords.list`. */
export interface AssetsReservationsLogisticalRecordsListParams {
  /** The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID. */
  asset_type_id: number;
  /** The ID of the reservation for the selected Asset type. */
  reservation_id: number;
  /** Only return the record with this ID on the selected reservation. */
  filter_by_logistical_record_id?: number;
  /** Only return records with this Record Type ID. */
  filter_by_record_type_id?: number;
  /** Only return records dated on or after this date. */
  filter_by_record_date_greater_than_or_equal_to?: string;
  /** Only return records dated on or before this date. */
  filter_by_record_date_smaller_than_or_equal_to?: string;
  /** Order records by record date, creation time or ID. Omit for record date ascending. Date and time ties use ID ascending. Unsupported values are refused. */
  result_sort?: string;
  /** The maximum number of matching records to return. */
  limit?: number;
  /** The number of matching records to skip. */
  offset?: number;
}

/** Values for `assets.reservations.logisticalRecords.create`. */
export interface AssetsReservationsLogisticalRecordsCreateParams {
  /** The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID. */
  asset_type_id: number;
  /** The ID of the reservation for the selected Asset type. */
  reservation_id: number;
  /** The current Record Type ID for this Logistical Record. */
  record_type_id: number;
  /** The date when this logistical action took place. */
  record_date: string;
  /** A short description of the Logistical Record. */
  description?: string;
}

/** Values for `assets.reservations.logisticalRecords.update`. */
export interface AssetsReservationsLogisticalRecordsUpdateParams {
  /** The ID of the Logistical Record. */
  id: number;
  /** The current Record Type ID for this Logistical Record. */
  record_type_id?: number;
  /** The date when this logistical action took place. */
  record_date?: string;
  /** A short description of the Logistical Record. */
  description?: string | null;
  /** The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.reservations.logisticalRecords.delete`. */
export interface AssetsReservationsLogisticalRecordsDeleteParams {
  /** The record_revision from the reservation's Info response. Include it to delete the record only if that reservation and its Logistical Records are unchanged since your read. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `workspaceSettings.users.involvements.list`. */
export interface WorkspaceSettingsUsersInvolvementsListParams {
  /** Only return Events where the member has this involvement. Leave it out to match any involvement. Use the exact lower-case value. */
  filter_by_involvement?: string;
  /** Only include Events that have ended, or Events that are upcoming or in progress. Leave it out for both. This uses the full Event date range and your workspace time zone. Surrounding spaces and letter case are ignored. Sending JSON null is the same as leaving this filter out. */
  filter_by_event_date_category?: string;
  /** The most matching records to return (a whole number of 1 or more). Leave it out to return all remaining matching records. */
  limit?: number;
  /** How many matching records to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
  offset?: number;
  /** Sort by Event start date. If you omit this option, past Events sort newest first and other results sort oldest first. Event ID breaks ties in the same direction. */
  result_sort?: string;
}

/** Values for `workspaceSettings.users.logs.list`. */
export interface WorkspaceSettingsUsersLogsListParams {
  /** The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries. */
  limit?: number;
  /** How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
  offset?: number;
  /** Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
  /** Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information. */
  filter_by_actor_user_id?: string;
  /** Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards. */
  filter_by_log_entry_contains_text?: string;
  /** Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second. */
  filter_by_create_timestamp_greater_than_or_equal_to?: string;
  /** Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound. */
  filter_by_create_timestamp_smaller_than_or_equal_to?: string;
  /** Only include entries filed under this Event id in your workspace history. */
  filter_by_event_id?: number;
  /** Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs. */
  filter_by_event_tab_id?: number;
  /** Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive. */
  filter_by_context_type?: string;
}

/** Values for `workspaceSettings.users.invitations.get`. */
export interface WorkspaceSettingsUsersInvitationsGetParams {
  /** Set to true to include record_revision. Use that value as expected_revision when revoking or re-sending this invitation. */
  include_record_revision?: boolean;
}

/** Values for `workspaceSettings.users.invitations.list`. */
export interface WorkspaceSettingsUsersInvitationsListParams {
  /** Select one open status. Leave it out for both. Accepted means the person accepted the invitation but has not yet joined. */
  filter_by_status?: string;
  /** Only include invitations sent to this email address, for example to check whether someone already has an open invitation before you invite them. The whole address must match; letter case, accents and surrounding spaces are ignored. */
  filter_by_email?: string;
  /** The most invitations to return, as a positive whole number. Omit it for all remaining matching invitations. */
  limit?: number;
  /** How many matching invitations to skip: 0 or more. The default is 0. */
  offset?: number;
  /** Order invitations by their IDs. Omit for oldest first; request descending order for newest first. Unsupported choices are refused. */
  result_sort?: string;
}

/** Values for `workspaceSettings.users.invitations.create`. */
export interface WorkspaceSettingsUsersInvitationsCreateParams {
  /** The email address of the person to invite. */
  email: string;
  /** Choose the intended workspace role. This choice is required. */
  workspace_role_id: number;
  /** Whether to email the invitation right away and send the automatic reminder. Default: true. Set it to false to save the invitation without those emails. You can still send it whenever you choose with Resend, through the API or in the web app; that sends the email without changing this preference. */
  send_invitation_email?: boolean;
  /** Team Member or Guest only. A JSON array of the permission IDs to deny. Get the IDs, each role's defaults and the rules from GET /v1/references/permissions_and_content_restrictions. Omit it to use the role's defaults. [] denies nothing the role can choose */
  permission_denial_ids?: number[];
  /** Team Member or Guest only. An object with any of only_my_events, only_my_travel, only_my_playbook, only_my_activity and only_accessible_related_items, each true or false. Leave a setting out for false. only_my_events, only_my_travel and only_my_playbook also turn on only_my_activity. */
  content_restrictions?: WorkspaceSettingsUsersInvitationsContentRestrictionsInput;
}

/** Values for `workspaceSettings.users.invitations.delete`. */
export interface WorkspaceSettingsUsersInvitationsDeleteParams {
  /** The record_revision from this invitation's Info response. Include it to revoke only if its recipient, intended access, status and notification preference still match that read. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `workspaceSettings.users.invitations.resend`. */
export interface WorkspaceSettingsUsersInvitationsResendParams {
  /** The invitation ID from the open invitation list, Info response or creation receipt. */
  id: number;
  /** The record_revision from this invitation's Info response. Include it to re-send the invitation only if its recipient, intended access, status and notification preference still match that read. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `events.dates.list`. */
export interface EventsDatesListParams {
  /** The Dates and Hours group to retrieve. Omit or leave blank to return every group, including empty groups. */
  filter_by_date_type_id?: number;
  /** The most Dates and Hours groups to return. */
  limit?: number;
  /** How many matching groups to skip. */
  offset?: number;
  /** Set to true to include a record_revision on each returned group. */
  include_record_revision?: boolean;
}

/** Values for `events.dates.update`. */
export interface EventsDatesUpdateParams {
  /** The ID of the Event whose dates you want to update. */
  event_id: number;
  /** The Dates and Hours group whose schedule is replaced. Other groups stay unchanged. */
  date_type_id: number;
  /** The complete list of dates and hours to keep in this group. */
  dates?: EventsDatesDatesInputItem[] | null;
  /** The record_revision from your last read. Send it to avoid overwriting a later change. */
  expected_revision?: string;
}

/** Values for `events.binder.export`. */
export interface EventsBinderExportParams {
  /** The document format. Leave it out to get a PDF. Word requires a plan that includes Event Binders. Values are not case-sensitive. A blank value is refused unless $ignore_params_with_empty_values is true. */
  format?: string;
  /** Include the cover page. */
  include_cover_page?: boolean;
  /** Include Event Information. */
  include_info?: boolean;
  /** Include the workspace's Special tab. */
  include_special_tab?: boolean;
  /** Include the Booth section. */
  include_booth?: boolean;
  /** Include permitted Booth cost and payment details. */
  include_booth_costs?: boolean;
  /** Include Booth Services. */
  include_booth_services?: boolean;
  /** Include permitted Booth Service cost and payment details. */
  include_booth_services_costs?: boolean;
  /** Include Staff. */
  include_staff?: boolean;
  /** Include permitted Staff cost and payment details. */
  include_staff_costs?: boolean;
  /** Include Travel Reservations. */
  include_travel?: boolean;
  /** Include permitted Travel cost and payment details. */
  include_travel_costs?: boolean;
  /** Include Asset Reservations and their Optional Accessories. */
  include_asset_reservations?: boolean;
  /** Include Giveaways. */
  include_giveaways?: boolean;
  /** Include permitted Giveaway cost and payment details. */
  include_giveaways_costs?: boolean;
  /** Include Shipments. */
  include_shipments?: boolean;
  /** Include permitted Shipment cost and payment details. */
  include_shipments_costs?: boolean;
  /** Include Sponsorships. */
  include_sponsorships?: boolean;
  /** Include permitted Sponsorship cost and payment details. */
  include_sponsorships_costs?: boolean;
  /** Include Tasks in the Event's section order. */
  include_tasks?: boolean;
  /** Include Playbook Activities. */
  include_playbook?: boolean;
  /** Include permitted Playbook cost and payment details. */
  include_playbook_costs?: boolean;
  /** Include Miscellaneous Expenses and Credits. */
  include_misc_expenses_credits?: boolean;
  /** Include permitted Miscellaneous Expense and Credit amounts and payment details. */
  include_misc_expenses_credits_costs?: boolean;
  /** Include the Event Budget summary when available. */
  include_budget?: boolean;
  /** Include the Event's ROI summary when available. */
  include_roi?: boolean;
  /** Include the Event's Objectives and ROO summary when available. */
  include_roo?: boolean;
}

/** Values for `events.attachments.list`. */
export interface EventsAttachmentsListParams {
  /** The most files to return (a whole number of 1 or more). Leave this out to return all matching files. */
  limit?: number;
  /** How many files to skip before the first result (a whole number of 0 or more). Use this with $limit to read the next page. */
  offset?: number;
  /** Send true to include only files marked as invoices, or false to include only the other general files. Omit this option or leave it blank to include both kinds. Files marked as invoices need financial access; without it they are left out before paging and counts. */
  filter_by_is_invoice?: boolean;
}

/** Values for `events.attachments.upload`. */
export interface EventsAttachmentsUploadParams {
  /** The id of the event whose files you would like to retrieve or add to. The Event must belong to your workspace. */
  event_id: number;
  /** The file to attach. Send exactly one complete multipart/form-data part named file. The file size, extension and complete request limits shown here apply. */
  file: FileInput;
  /** A description of this attachment, just like the required Description field in the Event's Attachments tab. Surrounding spaces are ignored. The description must contain 1 to 70 characters; a missing, blank or longer description is refused without adding a file. */
  description: string;
  /** Send true to mark this file as an invoice, or false to upload it as an ordinary file. The default is false when omitted or blank. Current financial invoice access is required for an invoice file. This does not attach a file to any individual cost or change payment details. */
  is_invoice?: boolean;
}

/** Values for `events.customFieldFiles.list`. */
export interface EventsCustomFieldFilesListParams {
  /** The most populated fields to return. Use a positive whole number; omit this parameter to return all readable matching fields. */
  limit?: number;
  /** How many results to skip. The default is zero. Use a nonnegative whole number. */
  offset?: number;
}

/** Values for `events.customFieldFiles.upload`. */
export interface EventsCustomFieldFilesUploadParams {
  /** The ID of the Event. */
  event_id: number;
  /** The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields. */
  field_name: string;
  /** One complete multipart/form-data file part named file. The supported extensions, 25 MiB file limit and complete-request limit apply. A website link is not accepted. */
  file: FileInput;
}

/** Values for `events.customFieldFiles.delete`. */
export interface EventsCustomFieldFilesDeleteParams {
  /** The ID of the Event. */
  event_id: number;
  /** The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields. */
  field_name: string;
}

/** Values for `events.customFieldFiles.download`. */
export interface EventsCustomFieldFilesDownloadParams {
  /** The ID of the Event. */
  event_id: number;
  /** The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields. */
  field_name: string;
}

/** Values for `events.informationFiles.get`. */
export interface EventsInformationFilesGetParams {
  /** The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace. */
  event_id: number;
  /** The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive. */
  field_name: string;
}

/** Values for `events.informationFiles.upload`. */
export interface EventsInformationFilesUploadParams {
  /** The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace. */
  event_id: number;
  /** The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive. */
  field_name: string;
  /** Send one complete file, or use url with no file part. The same supported file types and size limit as the Web app apply, including documents, images, email files and ZIP files; these fields are not limited to PDF and images. The full extension list and size limit are shown below. */
  file?: FileInput;
  /** An HTTP(S) link in multipart form data, with no file part. http:// is added if omitted. The link must fit within 2,000 characters. Use DELETE to clear the field; null or empty url is invalid here. The server does not open the link. */
  url?: string;
}

/** Values for `events.informationFiles.replace`. */
export interface EventsInformationFilesReplaceParams {
  /** The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace. */
  event_id: number;
  /** The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive. */
  field_name: string;
  /** Send one complete file, or use url with no file part. The same supported file types and size limit as the Web app apply, including documents, images, email files and ZIP files; these fields are not limited to PDF and images. The full extension list and size limit are shown below. */
  file?: FileInput;
  /** An HTTP(S) link in multipart form data, with no file part. http:// is added if omitted. The link must fit within 2,000 characters. Use DELETE to clear the field; null or empty url is invalid here. The server does not open the link. */
  url?: string;
}

/** Values for `events.informationFiles.delete`. */
export interface EventsInformationFilesDeleteParams {
  /** The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace. */
  event_id: number;
  /** The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive. */
  field_name: string;
}

/** Values for `events.informationFiles.download`. */
export interface EventsInformationFilesDownloadParams {
  /** The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace. */
  event_id: number;
  /** The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive. */
  field_name: string;
}

/** Values for `events.boothInvoice.upload`. */
export interface EventsBoothInvoiceUploadParams {
  /** The ID of the Event. */
  event_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.boothInvoice.replace`. */
export interface EventsBoothInvoiceReplaceParams {
  /** The ID of the Event. */
  event_id: number;
  /** The Invoice Attachment to upload. */
  file: FileInput;
}

/** Values for `events.boothServices.get`. */
export interface EventsBoothServicesGetParams {
  /** Whether to include record_revision in the response. */
  include_record_revision?: boolean;
}

/** Values for `events.boothServices.list`. */
export interface EventsBoothServicesListParams {
  /** Return records for this Event only. Omit for all readable Events in your workspace. */
  filter_by_event_id?: number;
  /** The most services to return, as a whole number of 1 or more. Omit it to return all remaining matching services. */
  limit?: number;
  /** How many services to skip, as a whole number of 0 or more; 0 by default. */
  offset?: number;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
}

/** Values for `events.boothServices.create`. */
export interface EventsBoothServicesCreateParams {
  /** The ID of the Event. */
  event_id: number;
  /** The type of Booth Service. Choose an ID from this supported set that is also present in the current GET /v1/references/booth_service_types lookup; use that lookup for the current names. The selected type determines which service-detail object and members apply. Required when adding a service. */
  booth_service_type_id: number;
  /** Whether the service still needs to be reserved. Required when adding a service; blank or null is refused as missing. Order date and confirmation number apply only to Already Reserved. */
  acquisition_status_id: number;
  /** A description of this service. */
  description?: string;
  /** Notes about this Booth Service. */
  notes?: string;
  /** The date by which this service should be reserved or ordered. */
  reserve_by_date?: string;
  /** The date the service was ordered. */
  order_date?: string;
  /** The order confirmation or reference number. */
  order_confirmation_number?: string;
  /** The service vendor's name. */
  vendor_name?: string;
  /** The vendor contact's name. */
  vendor_point_of_contact?: string;
  /** The vendor contact's phone number. */
  vendor_phone?: string;
  /** The vendor contact's email address. */
  vendor_email?: string;
  /** The vendor's website or portal link. */
  vendor_website_url?: string;
  /** The service's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number;
  /** The service payment due date. */
  payment_due_date?: string;
  /** The next partial payment due date. */
  next_payment_due_date?: string;
  /** Notes about the service payment. */
  payment_notes?: string;
  /** The service's audio video details. */
  audio_video?: EventsBoothServicesAudioVideoInput | null;
  /** The service's signage details. */
  signage?: EventsBoothServicesSignageInput | null;
  /** The service's flooring details. */
  flooring?: EventsBoothServicesFlooringInput | null;
  /** The service's floral details. */
  floral?: EventsBoothServicesFloralInput | null;
  /** The service's furniture details. */
  furniture?: EventsBoothServicesFurnitureInput | null;
  /** The service's lead retrieval details. */
  lead_retrieval?: EventsBoothServicesLeadRetrievalInput | null;
  /** The service's utility details. */
  utility?: EventsBoothServicesUtilityInput | null;
  /** The service's material handling details. */
  material_handling?: EventsBoothServicesMaterialHandlingInput | null;
  /** The service's labor details. */
  labor?: EventsBoothServicesLaborInput | null;
  /** The service's meeting space details. */
  meeting_space?: EventsBoothServicesMeetingSpaceInput | null;
  /** The service's catering details. */
  catering?: EventsBoothServicesCateringInput | null;
  /** The service's booth structure details. */
  booth_structure?: EventsBoothServicesBoothStructureInput | null;
  /** The service's media details. */
  media?: EventsBoothServicesMediaInput | null;
  /** The service's refrigeration details. */
  refrigeration?: EventsBoothServicesRefrigerationInput | null;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
}

/** Values for `events.boothServices.update`. */
export interface EventsBoothServicesUpdateParams {
  /** The ID of the Booth Service. */
  id: number;
  /** The type of Booth Service. Choose an ID from this supported set that is also present in the current GET /v1/references/booth_service_types lookup; use that lookup for the current names. The selected type determines which service-detail object and members apply. Omit or leave blank to keep it; `null` cannot clear it. */
  booth_service_type_id?: number;
  /** Whether the service still needs to be reserved. Omit or leave blank to keep it; null cannot clear it. Choosing Need to Reserve clears the order date and confirmation number. */
  acquisition_status_id?: number;
  /** A description of this service. */
  description?: string | null;
  /** Notes about this Booth Service. */
  notes?: string | null;
  /** The date by which this service should be reserved or ordered. */
  reserve_by_date?: string | null;
  /** The date the service was ordered. */
  order_date?: string | null;
  /** The order confirmation or reference number. */
  order_confirmation_number?: string | null;
  /** The service vendor's name. */
  vendor_name?: string | null;
  /** The vendor contact's name. */
  vendor_point_of_contact?: string | null;
  /** The vendor contact's phone number. */
  vendor_phone?: string | null;
  /** The vendor contact's email address. */
  vendor_email?: string | null;
  /** The vendor's website or portal link. */
  vendor_website_url?: string | null;
  /** The service's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number | null;
  /** The service payment due date. */
  payment_due_date?: string | null;
  /** The next partial payment due date. */
  next_payment_due_date?: string | null;
  /** Notes about the service payment. */
  payment_notes?: string | null;
  /** The service's audio video details. */
  audio_video?: EventsBoothServicesAudioVideoInput | null;
  /** The service's signage details. */
  signage?: EventsBoothServicesSignageInput | null;
  /** The service's flooring details. */
  flooring?: EventsBoothServicesFlooringInput | null;
  /** The service's floral details. */
  floral?: EventsBoothServicesFloralInput | null;
  /** The service's furniture details. */
  furniture?: EventsBoothServicesFurnitureInput | null;
  /** The service's lead retrieval details. */
  lead_retrieval?: EventsBoothServicesLeadRetrievalInput | null;
  /** The service's utility details. */
  utility?: EventsBoothServicesUtilityInput | null;
  /** The service's material handling details. */
  material_handling?: EventsBoothServicesMaterialHandlingInput | null;
  /** The service's labor details. */
  labor?: EventsBoothServicesLaborInput | null;
  /** The service's meeting space details. */
  meeting_space?: EventsBoothServicesMeetingSpaceInput | null;
  /** The service's catering details. */
  catering?: EventsBoothServicesCateringInput | null;
  /** The service's booth structure details. */
  booth_structure?: EventsBoothServicesBoothStructureInput | null;
  /** The service's media details. */
  media?: EventsBoothServicesMediaInput | null;
  /** The service's refrigeration details. */
  refrigeration?: EventsBoothServicesRefrigerationInput | null;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** The record_revision from an earlier read of this Booth Service. */
  expected_revision?: string;
}

/** Values for `events.staff.get`. */
export interface EventsStaffGetParams {
  /** Whether to include record_revision in the response. */
  include_record_revision?: boolean;
}

/** Values for `events.staff.list`. */
export interface EventsStaffListParams {
  /** Return records for this Event only. Omit for all readable Events in your workspace. */
  filter_by_event_id?: number;
  /** Return entries assigned to any of these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no user filter. Duplicate IDs collapse. */
  filter_by_attendee_user_ids?: string[];
  /** The most registrations to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead. */
  limit?: number;
  /** How many matching registrations to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused. */
  offset?: number;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
}

/** Values for `events.staff.create`. */
export interface EventsStaffCreateParams {
  /** The ID of the Event. */
  event_id: number;
  /** The person or resource assigned to this registration. */
  attendee_user_id?: string;
  /** The assigned person's attendee role. */
  attendee_role_id?: number;
  /** Whether the assigned person attends onsite or remotely. Null means Not Specified. For an assigned person, omission uses the workspace's default. An unassigned entry always has no attendance format; a value sent for one is ignored, and the response includes a warning saying so. */
  attendance_format_id?: number | null;
  /** Notes about this attendee or registration. */
  notes?: string;
  /** The registration or ticket link. */
  registration_url?: string;
  /** The registration or ticket type. */
  registration_type?: string;
  /** The registration confirmation or reference number. */
  registration_confirmation_number?: string;
  /** The registration's payment status. Omit or send null for N/A. A status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number;
  /** The registration payment due date. */
  payment_due_date?: string;
  /** The next partial payment due date. */
  next_payment_due_date?: string;
  /** Notes about the registration payment. */
  payment_notes?: string;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** Whether to send the usual assignment email to a newly assigned person. */
  notify_attendee?: boolean;
}

/** Values for `events.staff.update`. */
export interface EventsStaffUpdateParams {
  /** The ID of the attendee / registration record. */
  id: number;
  /** The person or resource assigned to this registration. */
  attendee_user_id?: string | null;
  /** The assigned person's attendee role. */
  attendee_role_id?: number;
  /** Whether the assigned person attends onsite or remotely. Omit or leave blank to keep it; null means Not Specified. An unassigned entry always has no attendance format; a value sent for one is ignored, and the response includes a warning saying so. */
  attendance_format_id?: number | null;
  /** Notes about this attendee or registration. */
  notes?: string | null;
  /** The registration or ticket link. */
  registration_url?: string | null;
  /** The registration or ticket type. */
  registration_type?: string | null;
  /** The registration confirmation or reference number. */
  registration_confirmation_number?: string | null;
  /** The registration's payment status. Omit or leave blank to keep it; null cannot clear it. A status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number;
  /** The registration payment due date. */
  payment_due_date?: string | null;
  /** The next partial payment due date. */
  next_payment_due_date?: string | null;
  /** Notes about the registration payment. */
  payment_notes?: string | null;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** Whether to send the usual assignment email to a newly assigned person. */
  notify_attendee?: boolean;
  /** The record_revision from an earlier read of this registration. */
  expected_revision?: string;
}

/** Values for `events.travelReservations.get`. */
export interface EventsTravelReservationsGetParams {
  /** Whether to include record_revision in the response. */
  include_record_revision?: boolean;
}

/** Values for `events.travelReservations.list`. */
export interface EventsTravelReservationsListParams {
  /** Return records for this Event only. Omit for all readable Events in your workspace. */
  filter_by_event_id?: number;
  /** Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse. */
  filter_by_tagged_user_ids?: string[];
  /** How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging. */
  filter_by_tagged_user_ids_match_type?: string;
  /** The most Travel Reservations to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead. */
  limit?: number;
  /** How many matching Travel Reservations to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused. */
  offset?: number;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
}

/** Values for `events.travelReservations.create`. */
export interface EventsTravelReservationsCreateParams {
  /** The ID of the Event. */
  event_id: number;
  /** The transportation or lodging type. Required when adding a reservation. Choose a type currently returned by GET /v1/references/travel_reservation_types. The selected type determines which travel-detail fields apply; blank or null is refused as missing. */
  reservation_type_id: number;
  /** The reservation's booking status. Omit or send null for Not Specified. */
  booking_status_id?: number;
  /** The date by which you want to book the reservation. */
  book_by_date?: string;
  /** The date the reservation was booked. */
  date_booked?: string;
  /** A link to book or manage the reservation. */
  booking_url?: string;
  /** Instructions for canceling the reservation. */
  cancellation_instructions?: string;
  /** The drop-off location for Automobile or Other Transportation. */
  vehicle_drop_off_location?: string;
  /** The confirmation or reservation number. */
  reservation_number?: string;
  /** The outbound airline, transport operator, rental company or lodging name. */
  origin_vendor_name?: string;
  /** The outbound flight number. */
  origin_flight_number?: string;
  /** The outbound class or seat information, vehicle type or lodging room information. */
  origin_reservation_item_info?: string;
  /** The outbound departure airport or station. */
  origin_checkin_location?: string;
  /** The outbound departure, vehicle pickup or lodging check-in date. */
  origin_checkin_date?: string;
  /** The local outbound departure, vehicle pickup or lodging check-in time. */
  origin_checkin_time?: string;
  /** Outbound layover or connection information. */
  origin_reservation_details?: string;
  /** The outbound arrival airport or station. */
  origin_destination_location?: string;
  /** The outbound arrival date. */
  origin_destination_date?: string;
  /** The local outbound arrival time. */
  origin_destination_time?: string;
  /** Outbound arrival information, pickup notes or lodging check-in information. */
  origin_reservation_final_details?: string;
  /** The return airline or transport operator. */
  return_vendor_name?: string;
  /** The return flight number. */
  return_flight_number?: string;
  /** The return class, cabin or seat information. */
  return_reservation_item_info?: string;
  /** The return departure airport or station. */
  return_checkin_location?: string;
  /** The return departure, vehicle drop-off or lodging check-out date. */
  return_checkin_date?: string;
  /** The local return departure, vehicle drop-off or lodging check-out time. */
  return_checkin_time?: string;
  /** Return layover or connection information. */
  return_reservation_details?: string;
  /** The return arrival airport or station. */
  return_destination_location?: string;
  /** The return arrival date. */
  return_destination_date?: string;
  /** The local return arrival time. */
  return_destination_time?: string;
  /** Return arrival information, drop-off notes or lodging check-out information. */
  return_reservation_final_details?: string;
  /** The pickup or lodging address. */
  origin_vendor_address?: string;
  /** Notes about this Travel Reservation. */
  notes?: string;
  /** The reservation's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number;
  /** The reservation payment due date. */
  payment_due_date?: string;
  /** The next partial payment due date. */
  next_payment_due_date?: string;
  /** Notes about the reservation payment. */
  payment_notes?: string;
  /** The people associated with this reservation. */
  tagged_user_ids?: string[] | null;
  /** Whether to notify newly tagged people. */
  notify_tagged_users?: boolean;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
}

/** Values for `events.travelReservations.update`. */
export interface EventsTravelReservationsUpdateParams {
  /** The ID of the Travel Reservation. */
  id: number;
  /** The transportation or lodging type. Choose a type currently returned by GET /v1/references/travel_reservation_types. Omit or leave blank to keep it; null cannot clear it. Changing type clears details not used by the new type. */
  reservation_type_id?: number;
  /** The reservation's booking status. Omit or leave blank to keep it; null means Not Specified. */
  booking_status_id?: number | null;
  /** The date by which you want to book the reservation. */
  book_by_date?: string | null;
  /** The date the reservation was booked. */
  date_booked?: string | null;
  /** A link to book or manage the reservation. */
  booking_url?: string | null;
  /** Instructions for canceling the reservation. */
  cancellation_instructions?: string | null;
  /** The drop-off location for Automobile or Other Transportation. */
  vehicle_drop_off_location?: string | null;
  /** The confirmation or reservation number. */
  reservation_number?: string | null;
  /** The outbound airline, transport operator, rental company or lodging name. */
  origin_vendor_name?: string | null;
  /** The outbound flight number. */
  origin_flight_number?: string | null;
  /** The outbound class or seat information, vehicle type or lodging room information. */
  origin_reservation_item_info?: string | null;
  /** The outbound departure airport or station. */
  origin_checkin_location?: string | null;
  /** The outbound departure, vehicle pickup or lodging check-in date. */
  origin_checkin_date?: string | null;
  /** The local outbound departure, vehicle pickup or lodging check-in time. */
  origin_checkin_time?: string | null;
  /** Outbound layover or connection information. */
  origin_reservation_details?: string | null;
  /** The outbound arrival airport or station. */
  origin_destination_location?: string | null;
  /** The outbound arrival date. */
  origin_destination_date?: string | null;
  /** The local outbound arrival time. */
  origin_destination_time?: string | null;
  /** Outbound arrival information, pickup notes or lodging check-in information. */
  origin_reservation_final_details?: string | null;
  /** The return airline or transport operator. */
  return_vendor_name?: string | null;
  /** The return flight number. */
  return_flight_number?: string | null;
  /** The return class, cabin or seat information. */
  return_reservation_item_info?: string | null;
  /** The return departure airport or station. */
  return_checkin_location?: string | null;
  /** The return departure, vehicle drop-off or lodging check-out date. */
  return_checkin_date?: string | null;
  /** The local return departure, vehicle drop-off or lodging check-out time. */
  return_checkin_time?: string | null;
  /** Return layover or connection information. */
  return_reservation_details?: string | null;
  /** The return arrival airport or station. */
  return_destination_location?: string | null;
  /** The return arrival date. */
  return_destination_date?: string | null;
  /** The local return arrival time. */
  return_destination_time?: string | null;
  /** Return arrival information, drop-off notes or lodging check-out information. */
  return_reservation_final_details?: string | null;
  /** The pickup or lodging address. */
  origin_vendor_address?: string | null;
  /** Notes about this Travel Reservation. */
  notes?: string | null;
  /** The reservation's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number | null;
  /** The reservation payment due date. */
  payment_due_date?: string | null;
  /** The next partial payment due date. */
  next_payment_due_date?: string | null;
  /** Notes about the reservation payment. */
  payment_notes?: string | null;
  /** The people associated with this reservation. */
  tagged_user_ids?: string[] | null;
  /** Whether to notify newly tagged people. */
  notify_tagged_users?: boolean;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** The record_revision from an earlier read of this Travel Reservation. */
  expected_revision?: string;
}

/** Values for `events.giveaways.get`. */
export interface EventsGiveawaysGetParams {
  /** Whether to include record_revision in the response. */
  include_record_revision?: boolean;
}

/** Values for `events.giveaways.list`. */
export interface EventsGiveawaysListParams {
  /** Return records for this Event only. Omit for all readable Events in your workspace. */
  filter_by_event_id?: number;
  /** The most Giveaways to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead. */
  limit?: number;
  /** How many matching Giveaways to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused. */
  offset?: number;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
}

/** Values for `events.giveaways.create`. */
export interface EventsGiveawaysCreateParams {
  /** The ID of the Event. */
  event_id: number;
  /** A name for the Giveaway, such as Welcome kits. */
  name: string;
  /** Where the giveaway items will come from. Omit to use From a Supplier / Vendor. See Choosing a source below for supplier fields and linked inventory. */
  item_source_id?: number;
  /** Whether the supplier items have been acquired. This applies only when Source includes a supplier. Omit for Need to Acquire. Null resets supplier items to Need to Acquire. Existing Inventory clears this status. */
  acquisition_status_id?: number;
  /** The deadline to purchase or secure the supplier items. */
  acquire_by_date?: string;
  /** The supplier or source of purchased items. */
  supplier_source?: string;
  /** The supplier contact's name. */
  contact_name?: string;
  /** The supplier contact's email address. */
  contact_email?: string;
  /** The supplier contact's phone number. */
  contact_phone?: string;
  /** A link to order the items or manage the purchase. */
  product_order_url?: string;
  /** The date the supplier purchase or arrangement was confirmed. */
  acquired_date?: string;
  /** The supplier's order or reference number. */
  order_reference_number?: string;
  /** How many items or packages you plan to use. */
  planned_quantity?: string;
  /** What someone needs to do to enter or qualify. Omit or send null for Not Specified. */
  entry_method_id?: number;
  /** A link to the giveaway's entry rules. */
  entry_rules_url?: string;
  /** How winners are chosen or the items are distributed. Omit or send null for Not Specified. See Distribution rules below. */
  selection_distribution_method_id?: number;
  /** How many people will win or receive the giveaway. */
  number_of_winners_recipients?: string;
  /** Whether a winner must be present when selected. */
  must_be_present_to_win?: boolean;
  /** The Giveaway's payment status. Omit for N/A. Choosing a status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number;
  /** The Giveaway payment due date. */
  payment_due_date?: string;
  /** The next partial payment due date. */
  next_payment_due_date?: string;
  /** Notes about the giveaway payment. */
  payment_notes?: string;
  /** General notes about this Giveaway. */
  notes?: string;
  /** What is included in each item or package. */
  item_package_details?: string;
  /** How the items should be branded or customized. */
  branding_customization?: string;
  /** What needs to be prepared before the giveaway. */
  preparation_requirements?: string;
  /** How the items should be handled or stored. */
  handling_storage_requirements?: string;
  /** Who the giveaway is intended for and how they will use it. */
  intended_use_recipients?: string;
  /** Who is eligible to enter or receive the giveaway. */
  eligibility_restrictions?: string;
  /** How the items should be delivered or handed out. */
  fulfillment_instructions?: string;
  /** Results to record and follow-up work after the giveaway. */
  results_follow_up?: string;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
}

/** Values for `events.giveaways.update`. */
export interface EventsGiveawaysUpdateParams {
  /** The ID of the Giveaway. */
  id: number;
  /** A name for the Giveaway, such as Welcome kits. */
  name?: string;
  /** Where the giveaway items will come from. Omit or leave blank to keep it; null cannot clear it. Older unspecified Sources can remain unchanged. See Choosing a source below for supplier fields and linked inventory. */
  item_source_id?: number;
  /** Whether the supplier items have been acquired. This applies only when Source includes a supplier. Omit or leave blank to keep it unless its source group changes. Null resets supplier items to Need to Acquire. Existing Inventory clears this status. */
  acquisition_status_id?: number | null;
  /** The deadline to purchase or secure the supplier items. */
  acquire_by_date?: string | null;
  /** The supplier or source of purchased items. */
  supplier_source?: string | null;
  /** The supplier contact's name. */
  contact_name?: string | null;
  /** The supplier contact's email address. */
  contact_email?: string | null;
  /** The supplier contact's phone number. */
  contact_phone?: string | null;
  /** A link to order the items or manage the purchase. */
  product_order_url?: string | null;
  /** The date the supplier purchase or arrangement was confirmed. */
  acquired_date?: string | null;
  /** The supplier's order or reference number. */
  order_reference_number?: string | null;
  /** How many items or packages you plan to use. */
  planned_quantity?: string | null;
  /** What someone needs to do to enter or qualify. Null means Not Specified. Omit or leave blank to keep it. */
  entry_method_id?: number | null;
  /** A link to the giveaway's entry rules. */
  entry_rules_url?: string | null;
  /** How winners are chosen or the items are distributed. Null means Not Specified. Omit or leave blank to keep it. See Distribution rules below. */
  selection_distribution_method_id?: number | null;
  /** How many people will win or receive the giveaway. */
  number_of_winners_recipients?: string | null;
  /** Whether a winner must be present when selected. */
  must_be_present_to_win?: boolean | null;
  /** The Giveaway's payment status. Omit or leave blank to keep it; null resets it to N/A. Choosing a status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number | null;
  /** The Giveaway payment due date. */
  payment_due_date?: string | null;
  /** The next partial payment due date. */
  next_payment_due_date?: string | null;
  /** Notes about the giveaway payment. */
  payment_notes?: string | null;
  /** General notes about this Giveaway. */
  notes?: string | null;
  /** What is included in each item or package. */
  item_package_details?: string | null;
  /** How the items should be branded or customized. */
  branding_customization?: string | null;
  /** What needs to be prepared before the giveaway. */
  preparation_requirements?: string | null;
  /** How the items should be handled or stored. */
  handling_storage_requirements?: string | null;
  /** Who the giveaway is intended for and how they will use it. */
  intended_use_recipients?: string | null;
  /** Who is eligible to enter or receive the giveaway. */
  eligibility_restrictions?: string | null;
  /** How the items should be delivered or handed out. */
  fulfillment_instructions?: string | null;
  /** Results to record and follow-up work after the giveaway. */
  results_follow_up?: string | null;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** The record_revision from an earlier read of this Giveaway. */
  expected_revision?: string;
}

/** Values for `events.shipments.get`. */
export interface EventsShipmentsGetParams {
  /** Whether to include record_revision in the response. */
  include_record_revision?: boolean;
}

/** Values for `events.shipments.list`. */
export interface EventsShipmentsListParams {
  /** Return records for this Event only. Omit for all readable Events in your workspace. */
  filter_by_event_id?: number;
  /** The most Shipments to return, as a whole number of 1 or more. Omit it to return all remaining matching Shipments. */
  limit?: number;
  /** How many Shipments to skip, as a whole number of 0 or more; 0 by default. */
  offset?: number;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
}

/** Values for `events.shipments.create`. */
export interface EventsShipmentsCreateParams {
  /** The ID of the Event. */
  event_id: number;
  /** A name describing what is being sent. */
  name: string;
  /** The carrier's tracking number for the Shipment. */
  tracking_number?: string;
  /** The carrier handling the Shipment. */
  carrier_id?: number;
  /** The carrier's name when carrier_id is Other (1). */
  other_carrier_name?: string;
  /** The planned or recorded pickup date. */
  pickup_date?: string;
  /** The planned or recorded delivery date. */
  delivery_date?: string;
  /** Where the Shipment will be picked up. */
  pickup_location?: string;
  /** Where the Shipment should be delivered. */
  delivery_location?: string;
  /** General notes about this Shipment. */
  notes?: string;
  /** The Shipment's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number;
  /** The Shipment payment due date. */
  payment_due_date?: string;
  /** The next partial payment due date. */
  next_payment_due_date?: string;
  /** Notes about the Shipment payment. */
  payment_notes?: string;
  /** The Shipment's current status. Omit or send null for Not Specified. Pickup/delivery dates, costs and tracking do not automatically change this status. */
  shipment_status_id?: number;
  /** The carrier service or delivery speed, such as overnight. */
  service_level?: string;
  /** Your reference number for the Shipment. */
  shipment_reference_number?: string;
  /** The name of the person arranging pickup. */
  pickup_contact_name?: string;
  /** The pickup contact's email address. */
  pickup_contact_email?: string;
  /** The pickup contact's phone number. */
  pickup_contact_phone?: string;
  /** Instructions for collecting the Shipment. */
  pickup_instructions?: string;
  /** The name of the person receiving delivery. */
  delivery_contact_name?: string;
  /** The delivery contact's email address. */
  delivery_contact_email?: string;
  /** The delivery contact's phone number. */
  delivery_contact_phone?: string;
  /** Instructions for delivering the Shipment. */
  delivery_instructions?: string;
  /** Packing, handling, temperature, equipment or documentation requirements. */
  packing_handling_requirements?: string;
  /** The name of the person who received the Shipment. */
  received_by?: string;
  /** Problems or exceptions to record about the delivery. */
  delivery_exception_notes?: string;
  /** The complete list of Shipment Components: the individual packages or pieces that make up your shipment. */
  components?: EventsShipmentsComponentsInputItem[] | null;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
}

/** Values for `events.shipments.update`. */
export interface EventsShipmentsUpdateParams {
  /** The ID of the Shipment. */
  id: number;
  /** A name describing what is being sent. */
  name?: string;
  /** The carrier's tracking number for the Shipment. */
  tracking_number?: string | null;
  /** The carrier handling the Shipment. */
  carrier_id?: number | null;
  /** The carrier's name when carrier_id is Other (1). */
  other_carrier_name?: string | null;
  /** The planned or recorded pickup date. */
  pickup_date?: string | null;
  /** The planned or recorded delivery date. */
  delivery_date?: string | null;
  /** Where the Shipment will be picked up. */
  pickup_location?: string | null;
  /** Where the Shipment should be delivered. */
  delivery_location?: string | null;
  /** General notes about this Shipment. */
  notes?: string | null;
  /** The Shipment's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. */
  payment_status_id?: number | null;
  /** The Shipment payment due date. */
  payment_due_date?: string | null;
  /** The next partial payment due date. */
  next_payment_due_date?: string | null;
  /** Notes about the Shipment payment. */
  payment_notes?: string | null;
  /** The Shipment's current status. Omit or leave blank to keep it; null means Not Specified. Pickup/delivery dates, costs and tracking do not automatically change this status. */
  shipment_status_id?: number | null;
  /** The carrier service or delivery speed, such as overnight. */
  service_level?: string | null;
  /** Your reference number for the Shipment. */
  shipment_reference_number?: string | null;
  /** The name of the person arranging pickup. */
  pickup_contact_name?: string | null;
  /** The pickup contact's email address. */
  pickup_contact_email?: string | null;
  /** The pickup contact's phone number. */
  pickup_contact_phone?: string | null;
  /** Instructions for collecting the Shipment. */
  pickup_instructions?: string | null;
  /** The name of the person receiving delivery. */
  delivery_contact_name?: string | null;
  /** The delivery contact's email address. */
  delivery_contact_email?: string | null;
  /** The delivery contact's phone number. */
  delivery_contact_phone?: string | null;
  /** Instructions for delivering the Shipment. */
  delivery_instructions?: string | null;
  /** Packing, handling, temperature, equipment or documentation requirements. */
  packing_handling_requirements?: string | null;
  /** The name of the person who received the Shipment. */
  received_by?: string | null;
  /** Problems or exceptions to record about the delivery. */
  delivery_exception_notes?: string | null;
  /** The complete list of Shipment Components: the individual packages or pieces that make up your shipment. */
  components?: EventsShipmentsComponentsInputItem[] | null;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** The record_revision from an earlier read of this Shipment. */
  expected_revision?: string;
}

/** Values for `events.sponsorships.get`. */
export interface EventsSponsorshipsGetParams {
  /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
  include_record_revision?: boolean;
}

/** Values for `events.sponsorships.list`. */
export interface EventsSponsorshipsListParams {
  /** Return records for this Event only. Omit for all readable Events in your workspace. */
  filter_by_event_id?: number;
  /** The most Sponsorships to return (a whole number of 1 or more). Leave it out to return all remaining matching records. */
  limit?: number;
  /** How many matching Sponsorships to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
  offset?: number;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
}

/** Values for `events.sponsorships.create`. */
export interface EventsSponsorshipsCreateParams {
  /** The id of the Event in your workspace to add the Sponsorship to. */
  event_id: number;
  /** The Sponsorship name, up to 300 characters. It can't be blank. */
  name: string;
  /** Whether the Sponsorship still needs to be acquired. Optional when adding a Sponsorship: omitted, blank or null means Need to Acquire. Choosing Need to Acquire clears the acquisition date and agreement or confirmation number, while keeping financial details. */
  acquisition_status_id?: number;
  /** Send plain text for notes; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  notes?: string;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status. */
  acquire_by_date?: string;
  /** The Sponsorship's payment status. Omit for N/A; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. Payment status can be recorded for either acquisition status. */
  payment_status_id?: number;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status. */
  payment_due_date?: string;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date. */
  next_payment_due_date?: string;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  payment_notes?: string;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the acquisition status is Already Acquired (`acquisition_status_id=2`). */
  acquired_date?: string;
  /** The agreement or confirmation number, up to 200 characters. This applies only to Already Acquired (acquisition_status_id=2); otherwise it is cleared when the acquisition status, date or agreement information is supplied. On PATCH, an omitted or blank value keeps it; null clears it. */
  agreement_confirmation_number?: string;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  organizer_provider?: string;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  contact_name?: string;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  contact_email?: string;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  contact_phone?: string;
  /** Up to 2000 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  portal_url?: string;
  /** Send plain text for benefits inclusions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  benefits_inclusions?: string;
  /** Send plain text for coverage placement details; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  coverage_placement_details?: string;
  /** Send plain text for conditions restrictions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  conditions_restrictions?: string;
  /** Send plain text for materials contributions required; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  materials_contributions_required?: string;
  /** Send plain text for submission delivery instructions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  submission_delivery_instructions?: string;
  /** Send plain text for key dates deadlines; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  key_dates_deadlines?: string;
  /** Send plain text for benefits received outstanding; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  benefits_received_outstanding?: string;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
}

/** Values for `events.sponsorships.update`. */
export interface EventsSponsorshipsUpdateParams {
  /** The ID of the Sponsorship to update. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response. */
  id: number;
  /** The Sponsorship name, up to 300 characters. Omit or leave blank to keep the current name. The name can't be cleared. */
  name?: string;
  /** Whether the Sponsorship still needs to be acquired. Omit or leave blank to keep it; null is refused. Choosing Need to Acquire clears the acquisition date and agreement or confirmation number, while keeping financial details. */
  acquisition_status_id?: number;
  /** Send plain text for notes; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  notes?: string | null;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status. */
  acquire_by_date?: string | null;
  /** The Sponsorship's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. Payment status can be recorded for either acquisition status. */
  payment_status_id?: number | null;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status. */
  payment_due_date?: string | null;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date. */
  next_payment_due_date?: string | null;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  payment_notes?: string | null;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the acquisition status is Already Acquired (`acquisition_status_id=2`). */
  acquired_date?: string | null;
  /** The agreement or confirmation number, up to 200 characters. This applies only to Already Acquired (acquisition_status_id=2); otherwise it is cleared when the acquisition status, date or agreement information is supplied. On PATCH, an omitted or blank value keeps it; null clears it. */
  agreement_confirmation_number?: string | null;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  organizer_provider?: string | null;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  contact_name?: string | null;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  contact_email?: string | null;
  /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  contact_phone?: string | null;
  /** Up to 2000 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
  portal_url?: string | null;
  /** Send plain text for benefits inclusions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  benefits_inclusions?: string | null;
  /** Send plain text for coverage placement details; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  coverage_placement_details?: string | null;
  /** Send plain text for conditions restrictions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  conditions_restrictions?: string | null;
  /** Send plain text for materials contributions required; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  materials_contributions_required?: string | null;
  /** Send plain text for submission delivery instructions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  submission_delivery_instructions?: string | null;
  /** Send plain text for key dates deadlines; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  key_dates_deadlines?: string | null;
  /** Send plain text for benefits received outstanding; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
  benefits_received_outstanding?: string | null;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `events.playbookActivities.get`. */
export interface EventsPlaybookActivitiesGetParams {
  /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
  include_record_revision?: boolean;
}

/** Values for `events.playbookActivities.list`. */
export interface EventsPlaybookActivitiesListParams {
  /** Return records for this Event only. Omit for all readable Events in your workspace. */
  filter_by_event_id?: number;
  /** Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse. */
  filter_by_tagged_user_ids?: string[];
  /** How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging. */
  filter_by_tagged_user_ids_match_type?: string;
  /** The most records to return, as a positive whole number. Omit for all remaining records. */
  limit?: number;
  /** How many records to skip: a whole number of 0 or more; 0 by default. */
  offset?: number;
}

/** Values for `events.playbookActivities.create`. */
export interface EventsPlaybookActivitiesCreateParams {
  /** The ID of the Event in your workspace. */
  event_id: number;
  /** A short title for the scheduled activity, up to 500 characters. This is required on create and cannot be cleared. */
  title: string;
  /** Where the scheduled day falls relative to the Event. Required when adding an activity; combine it with day_number and choose a day currently available in the Event's Playbook. All Pages is a display choice and cannot be saved. */
  day_type_id: number;
  /** The positive day number within the selected day type. New activities and day changes must use a day available in this event's Playbook. An existing activity may keep its own older unresolved day while you edit other fields. */
  day_number: number;
  /** Accepts plain text; line breaks are retained. The saved text and its representation in the ExhibitDay editor must each fit within 30,000 characters, including formatting and encoded characters. Older text over the limit may be kept or shortened, but cannot grow. */
  description?: string;
  /** The activity location, up to 200 characters. */
  location?: string;
  /** The time-zone label displayed beside the activity's times, up to 20 characters. This does not convert the clock readings. All-day activities clear this label. */
  timezone?: string;
  /** Use an id from GET /v1/references/playbook_activity_types. The default on create is General — Other (1). */
  activity_type_id?: number;
  /** Whether the activity is Confirmed (1), Tentative (2) or Canceled (3). The default on create is Confirmed. This is independent of proposal, registration and payment statuses. */
  activity_status_id?: number;
  /** Your team's role in the activity. The available choices depend on the activity type. Omit to use that type's default. A supplied role that does not apply, including null, becomes the type's default; types with no role store no role. */
  our_role_id?: number;
  /** Use true for an all-day activity, or false for a specific start and end time. The default on create is true. All-day activities have no start time, end time or time zone. */
  is_all_day?: boolean;
  /** A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity. */
  start_time?: string;
  /** A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity. */
  end_time?: string;
  /** The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  booth_operations?: EventsPlaybookActivitiesBoothOperationsInput | null;
  /** The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  meeting?: EventsPlaybookActivitiesMeetingInput | null;
  /** The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  presentation?: EventsPlaybookActivitiesPresentationInput | null;
  /** The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  networking?: EventsPlaybookActivitiesNetworkingInput | null;
  /** The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  meal_break?: EventsPlaybookActivitiesMealBreakInput | null;
  /** The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  registration?: EventsPlaybookActivitiesRegistrationInput | null;
  /** The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  special_event?: EventsPlaybookActivitiesSpecialEventInput | null;
  /** The Planning fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  planning?: EventsPlaybookActivitiesPlanningInput | null;
  /** The full list of people tagged in this activity, as an array of unique user IDs from your workspace's active users and resources. Omit it to keep the current people; null or [] removes all tags. Existing tags keep their notification state. */
  tagged_user_ids?: string[] | null;
  /** Whether newly tagged people may receive the usual assignment email. Omit this option or leave it blank for true. Send false to suppress the new notifications from this request. Existing tags keep their notification state; this option does not resend or cancel earlier notifications. */
  notify_tagged_users?: boolean;
}

/** Values for `events.playbookActivities.update`. */
export interface EventsPlaybookActivitiesUpdateParams {
  /** The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response. */
  id: number;
  /** A short title for the scheduled activity, up to 500 characters. This is required on create and cannot be cleared. */
  title?: string;
  /** Accepts plain text; line breaks are retained. The saved text and its representation in the ExhibitDay editor must each fit within 30,000 characters, including formatting and encoded characters. Older text over the limit may be kept or shortened, but cannot grow. */
  description?: string | null;
  /** The activity location, up to 200 characters. */
  location?: string | null;
  /** The time-zone label displayed beside the activity's times, up to 20 characters. This does not convert the clock readings. All-day activities clear this label. */
  timezone?: string | null;
  /** Use an id from GET /v1/references/playbook_activity_types. The default on create is General — Other (1). */
  activity_type_id?: number;
  /** Whether the activity is Confirmed (1), Tentative (2) or Canceled (3). The default on create is Confirmed. This is independent of proposal, registration and payment statuses. */
  activity_status_id?: number;
  /** Your team's role in the activity. The available choices depend on the activity type. Omit or leave blank to keep it unless the activity type changes. A supplied role that does not apply, including null, becomes the type's default; types with no role store no role. */
  our_role_id?: number | null;
  /** Where the scheduled day falls relative to the Event. Combine it with day_number and choose a day currently available in the Event's Playbook. Omit or leave blank to keep it; null cannot clear it. An unchanged older unresolved day may remain while editing other fields. All Pages is a display choice and cannot be saved. */
  day_type_id?: number;
  /** The positive day number within the selected day type. New activities and day changes must use a day available in this event's Playbook. An existing activity may keep its own older unresolved day while you edit other fields. */
  day_number?: number;
  /** Use true for an all-day activity, or false for a specific start and end time. The default on create is true. All-day activities have no start time, end time or time zone. */
  is_all_day?: boolean;
  /** A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity. */
  start_time?: string | null;
  /** A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity. */
  end_time?: string | null;
  /** The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  booth_operations?: EventsPlaybookActivitiesBoothOperationsInput | null;
  /** The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  meeting?: EventsPlaybookActivitiesMeetingInput | null;
  /** The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  presentation?: EventsPlaybookActivitiesPresentationInput | null;
  /** The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  networking?: EventsPlaybookActivitiesNetworkingInput | null;
  /** The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  meal_break?: EventsPlaybookActivitiesMealBreakInput | null;
  /** The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  registration?: EventsPlaybookActivitiesRegistrationInput | null;
  /** The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  special_event?: EventsPlaybookActivitiesSpecialEventInput | null;
  /** The Planning fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
  planning?: EventsPlaybookActivitiesPlanningInput | null;
  /** The full list of people tagged in this activity, as an array of unique user IDs from your workspace's active users and resources. Omit it to keep the current people; null or [] removes all tags. Existing tags keep their notification state. */
  tagged_user_ids?: string[] | null;
  /** Whether newly tagged people may receive the usual assignment email. Omit this option or leave it blank for true. Send false to suppress the new notifications from this request. Existing tags keep their notification state; this option does not resend or cancel earlier notifications. */
  notify_tagged_users?: boolean;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `events.playbookActivityCosts.get`. */
export interface EventsPlaybookActivityCostsGetParams {
  /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
  include_record_revision?: boolean;
}

/** Values for `events.playbookActivityCosts.list`. */
export interface EventsPlaybookActivityCostsListParams {
  /** Optional: only list the costs of this Playbook activity in that Event. */
  filter_by_playbook_activity_id?: number;
  /** The most records to return, as a positive whole number. Omit for all remaining records. */
  limit?: number;
  /** How many records to skip: a whole number of 0 or more; 0 by default. */
  offset?: number;
}

/** Values for `events.playbookActivityCosts.create`. */
export interface EventsPlaybookActivityCostsCreateParams {
  /** The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response. */
  playbook_activity_id: number;
  /** A description for this cost, up to 400 characters. This is required on create and cannot be cleared. */
  description: string;
  /** Vendor Payee, up to 200 characters. */
  vendor_payee?: string;
  /** Reference Number, up to 200 characters. */
  reference_number?: string;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. */
  expense_date?: string;
  /** Plain-text Notes, up to 80,000 characters as saved, including formatting and encoded characters. Line breaks are retained. An over-limit value is refused, never shortened. On PATCH, an omitted or blank value keeps the current Notes; null clears them. */
  notes?: string;
  /** The cost's payment status. Omit or send null for N/A. This does not change the recorded amount or attach an invoice. */
  payment_status_id?: number;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. */
  payment_due_date?: string;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date. */
  next_payment_due_date?: string;
  /** Payment Notes, up to 200 characters. */
  payment_notes?: string;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
}

/** Values for `events.playbookActivityCosts.update`. */
export interface EventsPlaybookActivityCostsUpdateParams {
  /** The ID of the cost in that activity. Use its ID from the cost list, Info or Create response; this is not an invoice or cost-allocation ID. */
  id: number;
  /** A description for this cost, up to 400 characters. This is required on create and cannot be cleared. */
  description?: string;
  /** Vendor Payee, up to 200 characters. */
  vendor_payee?: string | null;
  /** Reference Number, up to 200 characters. */
  reference_number?: string | null;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. */
  expense_date?: string | null;
  /** Plain-text Notes, up to 80,000 characters as saved, including formatting and encoded characters. Line breaks are retained. An over-limit value is refused, never shortened. On PATCH, an omitted or blank value keeps the current Notes; null clears them. */
  notes?: string | null;
  /** The cost's payment status. Omit or leave blank to keep it; null cannot clear it. This does not change the recorded amount or attach an invoice. */
  payment_status_id?: number;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. */
  payment_due_date?: string | null;
  /** A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date. */
  next_payment_due_date?: string | null;
  /** Payment Notes, up to 200 characters. */
  payment_notes?: string | null;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `events.miscExpensesCredits.get`. */
export interface EventsMiscExpensesCreditsGetParams {
  /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
  include_record_revision?: boolean;
}

/** Values for `events.miscExpensesCredits.list`. */
export interface EventsMiscExpensesCreditsListParams {
  /** Only include miscellaneous expenses/credits for a given event. */
  filter_by_event_id?: number;
  /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_1?: string;
  /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_2?: string;
  /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_3?: string;
  /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_4?: string;
  /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_5?: string;
  /** Only include miscellaneous expenses/credits that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give event_misc_expense_credit_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged */
  filter_by_last_update_timestamp_greater_than_or_equal_to?: string;
  /** The most miscellaneous expenses/credits to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching miscellaneous expense/credit and has_more is true while more pages follow (the X-Total-Count header carries the total too). */
  limit?: number;
  /** How many miscellaneous expenses/credits to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of miscellaneous expenses/credits you received to $offset. */
  offset?: number;
  /** Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse. */
  filter_by_tagged_user_ids?: string[];
  /** How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging. */
  filter_by_tagged_user_ids_match_type?: string;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
}

/** Values for `events.miscExpensesCredits.create`. */
export interface EventsMiscExpensesCreditsCreateParams {
  /** The id of the event you would like to add the miscellaneous expense/credit to. */
  event_id: number;
  /** A short description of the miscellaneous expense or credit, up to 400 characters. A longer description is refused, and the entry isn't added. */
  description: string;
  /** The is_credit flag indicates whether or not the miscellaneous expense/credit you’re adding is a credit. For example, if you’re adding a partial credit the event organizer issued for a booth service, set the is_credit flag to true. Use true or false. If omitted or blank, the default is false. */
  is_credit?: boolean;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** The Payment Status Id for the miscellaneous expense/credit. Note: Payment status only applies to miscellaneous expenses. If you pass in a payment_status_id for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
  payment_status_id?: number;
  /** Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
  payment_due_date?: string;
  /** The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error. */
  next_payment_due_date?: string;
  /** Notes about the payment for the expense. Note: Payment notes only apply to miscellaneous expenses. If you pass in a payment_notes for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
  payment_notes?: string;
  /** Notes about the miscellaneous expense/credit. Only accepts plain text. Any html tags in the value you pass in will be stripped. New line characters will get replaced with a <br/> tag, and the text is stored HTML-encoded, so it is returned as HTML (a < b comes back as a &lt; b). */
  notes?: string;
  /** The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date). */
  expense_date?: string;
  /** Who was paid, up to 200 characters. On a credit this is who the credit is from (the website shows it as Credit From). Line breaks become spaces. A longer value is refused. */
  vendor_payee?: string;
  /** A reference such as an invoice, order or receipt number, up to 200 characters. A longer value is refused. */
  reference_number?: string;
  /** The full list of people tagged on this expense or credit, as a JSON array of unique user or Resource IDs from your workspace's active users and Resources. Omit it to tag nobody. Existing tags keep their notification state. */
  tagged_user_ids?: string[] | null;
  /** Whether people newly tagged by this request receive the usual tagging email, subject to their email settings. True when omitted or blank. False suppresses the email only for tags added by this request; existing tags are unchanged. This option is not stored on the record. JSON null is refused. */
  notify_tagged_users?: boolean;
  /** Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning. */
  expected_credit_date?: string;
  /** Credits only: the credit status. One of 1 (Not Credited Yet), 2 (Partially Credited), 3 (Credited in Full). Sent for an expense, it is ignored with a warning. */
  credit_status_id?: number;
  /** Credits only: notes about the credit, up to 200 characters. Line breaks become spaces. A longer value is refused. Sent for an expense, it is ignored with a warning. */
  credit_notes?: string;
  /** The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_1?: string;
  /** The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_2?: string;
  /** The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_3?: string;
  /** The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_4?: string;
  /** The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_5?: string;
}

/** Values for `events.miscExpensesCredits.update`. */
export interface EventsMiscExpensesCreditsUpdateParams {
  /** The id of the event miscellaneous expense/credit you would like to update. */
  id: number;
  /** A short description of the miscellaneous expense or credit, up to 400 characters. A longer description is refused, and nothing is changed. If a saved description is already over the limit, an update can keep or shorten it but can't make it longer. */
  description?: string;
  /** Whether this record is a credit. Use true or false. Blank leaves the current type unchanged. An actual expense/credit conversion clears financial details belonging to the previous type while preserving amount, allocations, description and other applicable fields. */
  is_credit?: boolean;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** The Payment Status Id for the miscellaneous expense/credit. Note: Payment status only applies to miscellaneous expenses. If you pass in a payment_status_id for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
  payment_status_id?: number | null;
  /** Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
  payment_due_date?: string | null;
  /** The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error. */
  next_payment_due_date?: string | null;
  /** Notes about the payment for the expense. Note: Payment notes only apply to miscellaneous expenses. If you pass in a payment_notes for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
  payment_notes?: string | null;
  /** Notes about the miscellaneous expense/credit. Only accepts plain text. Any html tags in the value you pass in will be stripped. New line characters will get replaced with a <br/> tag, and the text is stored HTML-encoded, so it is returned as HTML (a < b comes back as a &lt; b). */
  notes?: string | null;
  /** The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date). An empty value leaves it unchanged; null clears it. */
  expense_date?: string | null;
  /** Who was paid, up to 200 characters. On a credit this is who the credit is from (the website shows it as Credit From). Line breaks become spaces. A longer value is refused. An empty value leaves it unchanged; null clears it. */
  vendor_payee?: string | null;
  /** A reference such as an invoice, order or receipt number, up to 200 characters. A longer value is refused. An empty value leaves it unchanged; null clears it. */
  reference_number?: string | null;
  /** The full list of people tagged on this expense or credit, as a JSON array of unique user or Resource IDs from your workspace's active users and Resources. Omit it (or send an empty value) to keep the current people; null or [] removes all tags. Existing tags keep their notification state. */
  tagged_user_ids?: string[] | null;
  /** Whether people newly tagged by this request receive the usual tagging email, subject to their email settings. True when omitted or blank. False suppresses the email only for tags added by this request; existing tags are unchanged. This option is not stored on the record. JSON null is refused. */
  notify_tagged_users?: boolean;
  /** Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it. */
  expected_credit_date?: string | null;
  /** Credits only: the credit status. One of 1 (Not Credited Yet), 2 (Partially Credited), 3 (Credited in Full). Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it. */
  credit_status_id?: number | null;
  /** Credits only: notes about the credit, up to 200 characters. Line breaks become spaces. A longer value is refused. Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it. */
  credit_notes?: string | null;
  /** The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_1?: string | null;
  /** The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_2?: string | null;
  /** The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_3?: string | null;
  /** The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_4?: string | null;
  /** The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
  integration_metadata_field_5?: string | null;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `events.objectives.get`. */
export interface EventsObjectivesGetParams {
  /** Whether to include a record_revision for a later update. */
  include_record_revision?: boolean;
}

/** Values for `events.objectives.list`. */
export interface EventsObjectivesListParams {
  /** Only include Objectives from this Event. */
  filter_by_event_id?: number;
  /** The most Objectives to return. */
  limit?: number;
  /** The number of Objectives to skip. */
  offset?: number;
}

/** Values for `events.objectives.create`. */
export interface EventsObjectivesCreateParams {
  /** The ID of the Event. */
  event_id: number;
  /** The type of Objective to add. */
  objective_type_id: number;
  /** The name of an Other Objective. */
  name?: string;
  /** How important this Objective is. Omit or send null for Medium. Choose an importance currently available in the workspace. */
  importance_id?: number;
  /** How well this Objective was achieved. */
  achievement_rating?: number | null;
}

/** Values for `events.objectives.update`. */
export interface EventsObjectivesUpdateParams {
  /** The ID of the Event Objective. */
  id: number;
  /** How important this Objective is. Omit or leave blank to keep it; null cannot clear it. Choose an importance currently available in the workspace. */
  importance_id?: number;
  /** How well this Objective was achieved. */
  achievement_rating?: number | null;
  /** The record_revision from a previous read of this Objective. */
  expected_revision?: string;
}

/** Values for `events.logs.list`. */
export interface EventsLogsListParams {
  /** The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries. */
  limit?: number;
  /** How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
  offset?: number;
  /** Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
  /** Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information. */
  filter_by_actor_user_id?: string;
  /** Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards. */
  filter_by_log_entry_contains_text?: string;
  /** Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second. */
  filter_by_create_timestamp_greater_than_or_equal_to?: string;
  /** Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound. */
  filter_by_create_timestamp_smaller_than_or_equal_to?: string;
  /** Only include entries filed under this Event id in your workspace history. */
  filter_by_event_id?: number;
  /** Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs. */
  filter_by_event_tab_id?: number;
  /** Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive. */
  filter_by_context_type?: string;
}

/** Values for `tasks.sections.get`. */
export interface TasksSectionsGetParams {
  /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
  include_record_revision?: boolean;
}

/** Values for `tasks.sections.list`. */
export interface TasksSectionsListParams {
  /** Return records for this Event only. Omit for all readable Events in your workspace. */
  filter_by_event_id?: number;
  /** The most sections to return, as a positive whole number. Leave this out for all remaining sections. */
  limit?: number;
  /** How many sections to skip: 0 or more, with 0 as the default. */
  offset?: number;
}

/** Values for `tasks.sections.create`. */
export interface TasksSectionsCreateParams {
  /** The existing Event in your workspace whose task sections you want to use. */
  event_id: number;
  /** The section name, up to 100 UTF-16 characters. It can't be blank. Uncategorized and its reserved variants represent tasks without a saved section. Duplicate section names are allowed. */
  name: string;
}

/** Values for `tasks.sections.update`. */
export interface TasksSectionsUpdateParams {
  /** The ID of the Task Section you want to update. */
  id: number;
  /** The new name, such as High Priority or In Progress. Omit it to keep the current name. */
  name?: string;
  /** The `record_revision` returned when you last retrieved this Task Section. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `tasks.sections.delete`. */
export interface TasksSectionsDeleteParams {
  /** Omit this option, leave it blank, or send true to keep this section's tasks and move them to Uncategorized after its current tasks. Send false only to permanently delete the section's tasks, comments, attachments and related-item links. This does not send assignment emails. JSON null is refused. */
  keep_tasks?: boolean;
}

/** Values for `tasks.attachments.list`. */
export interface TasksAttachmentsListParams {
  /** The most File Attachments to return. */
  limit?: number;
  /** The number of matching File Attachments to skip. */
  offset?: number;
}

/** Values for `tasks.attachments.upload`. */
export interface TasksAttachmentsUploadParams {
  /** The ID of the Task, from Retrieve Tasks (GET /v1/tasks) or its add response. */
  task_id: number;
  /** The File Attachments to upload. */
  file: FileInput | FileInput[];
}

/** Values for `tasks.comments.get`. */
export interface TasksCommentsGetParams {
  /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
  include_record_revision?: boolean;
}

/** Values for `tasks.comments.list`. */
export interface TasksCommentsListParams {
  /** Only include task comments for tasks from this given event. */
  filter_by_event_id?: number;
  /** Only include task comments for this specific task. */
  filter_by_task_id?: number;
  /** Set to `true` to include the Task object with each comment. This increases response size and can slow the request. */
  hydrate_task?: boolean;
  /** Only include the comments made by this user. Use the user's id from /v1/references/users_and_resources. */
  filter_by_commenter_user_id?: string;
  /** Sorts comments by when they were created or last updated. Omit, or use an unrecognized value, to group comments by Task in the Retrieve Tasks order, oldest first within each Task. */
  result_sort?: string;
  /** Only include task comments that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give comment_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged */
  filter_by_last_update_timestamp_greater_than_or_equal_to?: string;
  /** The most task comments to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task comment and has_more is true while more pages follow (the X-Total-Count header carries the total too). */
  limit?: number;
  /** How many task comments to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of task comments you received to $offset. */
  offset?: number;
}

/** Values for `tasks.comments.create`. */
export interface TasksCommentsCreateParams {
  /** The id of the task you would like to add the comment to. */
  task_id: number;
  /** The text of the comment you would like to add. Only accepts plain text. Any HTML tags will be stripped. Newline characters are displayed as line breaks in ExhibitDay and remain newline characters in API responses. Accepts up to 15,000 characters (some symbols count as two characters). */
  comment: string;
}

/** Values for `tasks.comments.update`. */
export interface TasksCommentsUpdateParams {
  /** The Id of the task comment you would like to update. */
  id: number;
  /** The text that will replace the existing comment, including any formatting previously applied in ExhibitDay. Only accepts plain text. Any HTML tags will be stripped. Newline characters are displayed as line breaks in ExhibitDay and remain newline characters in API responses. */
  comment: string;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `tasks.history.list`. */
export interface TasksHistoryListParams {
  /** The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries. */
  limit?: number;
  /** How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
  offset?: number;
  /** Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
  /** Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information. */
  filter_by_actor_user_id?: string;
  /** Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards. */
  filter_by_log_entry_contains_text?: string;
  /** Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second. */
  filter_by_create_timestamp_greater_than_or_equal_to?: string;
  /** Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound. */
  filter_by_create_timestamp_smaller_than_or_equal_to?: string;
  /** Only include entries recorded under this Event ID. Useful when the Task has moved between Events. */
  filter_by_event_id?: number;
  /** Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs. */
  filter_by_event_tab_id?: number;
}

/** Values for `assets.customFieldFiles.get`. */
export interface AssetsCustomFieldFilesGetParams {
  /** The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response. */
  asset_id: number;
  /** The custom File field to retrieve or change. */
  field_name: string;
}

/** Values for `assets.customFieldFiles.upload`. */
export interface AssetsCustomFieldFilesUploadParams {
  /** The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response. */
  asset_id: number;
  /** The custom File field to retrieve or change. */
  field_name: string;
  /** The Asset Custom File Attachment to upload. */
  file: FileInput;
}

/** Values for `assets.customFieldFiles.replace`. */
export interface AssetsCustomFieldFilesReplaceParams {
  /** The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response. */
  asset_id: number;
  /** The custom File field to retrieve or change. */
  field_name: string;
  /** The Asset Custom File Attachment to upload. */
  file: FileInput;
}

/** Values for `assets.customFieldFiles.delete`. */
export interface AssetsCustomFieldFilesDeleteParams {
  /** The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response. */
  asset_id: number;
  /** The custom File field to retrieve or change. */
  field_name: string;
}

/** Values for `assets.customFieldFiles.download`. */
export interface AssetsCustomFieldFilesDownloadParams {
  /** The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response. */
  asset_id: number;
  /** The custom File field to retrieve or change. */
  field_name: string;
}

/** Values for `assets.storageLocations.get`. */
export interface AssetsStorageLocationsGetParams {
  /** Set to `true` to include a `record_revision` for checking later updates. */
  include_record_revision?: boolean;
}

/** Values for `assets.storageLocations.list`. */
export interface AssetsStorageLocationsListParams {
  /** Only return this Storage Location. */
  filter_by_storage_location_id?: number;
  /** Order locations by name, ID or creation time. Omit for name ascending. Name ties use ID descending; creation-time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
  /** The maximum number of locations to return. */
  limit?: number;
  /** The number of matching locations to skip. */
  offset?: number;
}

/** Values for `assets.storageLocations.create`. */
export interface AssetsStorageLocationsCreateParams {
  /** The name of the Storage Location. */
  name: string;
  /** The full street address of the Storage Location. */
  address: string;
  /** The name of the contact for this location. */
  point_of_contact_name?: string;
  /** The contact phone number for this location. */
  point_of_contact_phone?: string;
  /** The contact email text for this location. */
  point_of_contact_email?: string;
}

/** Values for `assets.storageLocations.update`. */
export interface AssetsStorageLocationsUpdateParams {
  /** The ID of the Storage Location you want to update. */
  id: number;
  /** The name of the Storage Location. */
  name?: string;
  /** The full street address of the Storage Location. */
  address?: string;
  /** The name of the contact for this location. */
  point_of_contact_name?: string | null;
  /** The contact phone number for this location. */
  point_of_contact_phone?: string | null;
  /** The contact email text for this location. */
  point_of_contact_email?: string | null;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.storageLocations.delete`. */
export interface AssetsStorageLocationsDeleteParams {
  /** The ID of the Storage Location that will receive the Assets and inventory records. It must be a different location in your workspace. */
  transfer_to_storage_location_id?: number;
  /** The name of the Storage Location you want to create. */
  new_storage_location_name?: string;
  /** The full street address of the new Storage Location. */
  new_storage_location_address?: string;
}

/** Values for `assets.inventoryAdjustments.get`. */
export interface AssetsInventoryAdjustmentsGetParams {
  /** Set to `true` to include a `record_revision` for checking a later update. */
  include_record_revision?: boolean;
}

/** Values for `assets.inventoryAdjustments.list`. */
export interface AssetsInventoryAdjustmentsListParams {
  /** Only return this manual inventory adjustment. */
  filter_by_inventory_adjustment_id?: number;
  /** Only return adjustments for this Collateral item. */
  filter_by_asset_id?: number;
  /** Only return adjustments at this Storage Location. */
  filter_by_storage_location_id?: number;
  /** Only return adjustments effective on or after this date. */
  filter_by_effective_date_greater_than_or_equal_to?: string;
  /** Only return adjustments effective on or before this date. */
  filter_by_effective_date_smaller_than_or_equal_to?: string;
  /** Order adjustments by effective date, creation time or ID. Omit for effective date ascending. Date and time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
  /** The maximum number of matching adjustments to return. */
  limit?: number;
  /** The number of matching adjustments to skip. */
  offset?: number;
}

/** Values for `assets.inventoryAdjustments.create`. */
export interface AssetsInventoryAdjustmentsCreateParams {
  /** The ID of the Active Collateral/Multi-quantity item whose inventory you want to adjust. Capital Assets are not accepted. */
  asset_id: number;
  /** The size of the increase or decrease. */
  quantity: number;
  /** Set to `true` to add stock, or `false` to remove stock. */
  is_increase: boolean;
  /** The description explaining this inventory change. */
  description: string;
  /** Set to `true` to use today, or `false` when choosing an Effective Date. */
  is_effective_immediately?: boolean;
  /** The date when this inventory change should take effect. */
  effective_date?: string;
  /** The Storage Location for this inventory change. */
  storage_location_id?: number;
  /** The name of a new Storage Location for this increase. */
  new_storage_location_name?: string;
  /** The full street address of the new Storage Location. */
  new_storage_location_address?: string;
  /** The Shipping Logistics choice to record for this adjustment. Omit for Unspecified. */
  shipping_logistics_id?: number;
  /** Whether to flag this inventory entry. */
  is_flagged?: boolean;
  /** Whether to star this inventory entry. */
  is_starred?: boolean;
  /** Whether to mark this inventory entry as checked. */
  is_checked?: boolean;
}

/** Values for `assets.inventoryAdjustments.update`. */
export interface AssetsInventoryAdjustmentsUpdateParams {
  /** The ID of the manual inventory adjustment you want to update. */
  id: number;
  /** The date the adjustment affects inventory. Omit to keep the saved date and any previously stored time of day. */
  effective_date?: string;
  /** The ID of the Storage Location for the adjustment. To move the adjustment, choose another Storage Location in your workspace. */
  storage_location_id?: number;
  /** The corrected number of units for this adjustment. Use `is_increase` to set the direction. */
  quantity?: number;
  /** Set to `true` for an inventory increase or `false` for a decrease. Omit to keep the saved direction. */
  is_increase?: boolean;
  /** The reason for the adjustment, in plain text. An older description that exceeds a limit can retain its existing length. */
  description?: string;
  /** The Shipping Logistics choice. Omit to keep the current choice. */
  shipping_logistics_id?: number;
  /** Set to `true` to flag the adjustment or `false` to remove the flag. */
  is_flagged?: boolean;
  /** Set to `true` to star the adjustment or `false` to remove the star. */
  is_starred?: boolean;
  /** Set to `true` to mark the adjustment as checked or `false` to uncheck it. */
  is_checked?: boolean;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.inventoryAdjustments.delete`. */
export interface AssetsInventoryAdjustmentsDeleteParams {
  /** The record_revision returned when you retrieved this adjustment. Include it to delete the adjustment only if it is unchanged since that read. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.reservations.get`. */
export interface AssetsReservationsGetParams {
  /** The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID. */
  asset_type_id: number;
  /** The reservation ID for the selected Asset type. */
  id: number;
  /** Set to `false` to skip the Capital reservation’s Optional Accessories and quantities. */
  hydrate_optional_accessories?: boolean;
  /** Set to `false` to skip the reservation’s Logistical Records. */
  hydrate_logistical_records?: boolean;
  /** Set to `false` to skip the attachment metadata. */
  hydrate_attachment_metadata?: boolean;
  /** Set to `true` to include a `record_revision` for checking a later update. */
  include_record_revision?: boolean;
}

/** Values for `assets.reservations.list`. */
export interface AssetsReservationsListParams {
  /** Only return this reservation for the selected type. */
  filter_by_reservation_id?: number;
  /** Only return reservations for this Asset. */
  filter_by_asset_id?: number;
  /** Return records for this Event only. Omit for all readable Events in your workspace. */
  filter_by_event_id?: number;
  /** Set to `true` to load Optional Accessories and quantities for each Capital reservation. */
  hydrate_optional_accessories?: boolean;
  /** Set to `true` to load Logistical Records for each returned reservation. */
  hydrate_logistical_records?: boolean;
  /** Set to `true` to load attachment metadata you can read for each returned reservation. */
  hydrate_attachment_metadata?: boolean;
  /** Only return reservations with this Shipping Logistics ID. */
  filter_by_shipping_logistics_id?: number;
  /** Only return reservations matching this flag status. */
  filter_by_is_flagged?: boolean;
  /** Only return reservations matching this star status. */
  filter_by_is_starred?: boolean;
  /** Only return reservations matching this checked status. */
  filter_by_is_checked?: boolean;
  /** Only return reservations dated on or after this date. */
  filter_by_reservation_date_greater_than_or_equal_to?: string;
  /** Only return reservations dated on or before this date. */
  filter_by_reservation_date_smaller_than_or_equal_to?: string;
  /** Only return Capital reservations with a saved Return Date on or after this date. */
  filter_by_reservation_return_date_greater_than_or_equal_to?: string;
  /** Only return Capital reservations with a saved Return Date on or before this date. */
  filter_by_reservation_return_date_smaller_than_or_equal_to?: string;
  /** The first date of a period that a Capital reservation must overlap. */
  filter_by_reservation_overlaps_start_date?: string;
  /** The last date of the overlap period. */
  filter_by_reservation_overlaps_end_date?: string;
  /** The maximum number of matching reservations to return. */
  limit?: number;
  /** The number of matching reservations to skip. */
  offset?: number;
  /** Order reservations by reservation date, creation time or ID. Omit for reservation date ascending. Date and time ties use ID ascending. Unsupported values are refused. */
  result_sort?: string;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
}

/** Values for `assets.reservations.create`. */
export interface AssetsReservationsCreateParams {
  /** The type of Asset to reserve. Capital tracks one item; Collateral tracks quantities. Supply this with the Asset ID. */
  asset_type_id: number;
  /** The ID of the Asset to reserve. */
  asset_id: number;
  /** The checkout date. */
  reservation_date: string;
  /** The Event for the new reservation. */
  event_id?: number;
  /** The reservation’s return date. */
  return_date?: string;
  /** The Storage Location from which to reserve Collateral. */
  storage_location_id?: number;
  /** The quantity of Collateral to reserve. */
  quantity?: number;
  /** The Shipping Logistics choice. Omit for Unspecified. */
  shipping_logistics_id?: number;
  /** Reservation Notes, or the description of an Other Purpose reservation. */
  notes?: string;
  /** Whether to flag this reservation. */
  is_flagged?: boolean;
  /** Whether to star this reservation. */
  is_starred?: boolean;
  /** Whether to mark this reservation as checked. */
  is_checked?: boolean;
  /** The complete Optional Accessory selection for a Capital reservation. */
  optional_accessories?: AssetsReservationsOptionalAccessoriesInputItem[];
  /** Whether to notify eligible Storage Location followers. */
  notify_new_reservation?: boolean;
}

/** Values for `assets.reservations.update`. */
export interface AssetsReservationsUpdateParams {
  /** The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID. */
  asset_type_id: number;
  /** The reservation’s ID. */
  id: number;
  /** A new Event for this reservation, or null for Other Purpose. */
  new_event_id?: number | null;
  /** A replacement checkout date. */
  reservation_date?: string;
  /** The reservation’s return date. */
  return_date?: string | null;
  /** The Storage Location from which to reserve Collateral. */
  storage_location_id?: number;
  /** The quantity of Collateral to reserve. */
  quantity?: number;
  /** The Shipping Logistics choice. Omit to keep the current choice. */
  shipping_logistics_id?: number;
  /** Reservation Notes, or the description of an Other Purpose reservation. */
  notes?: string | null;
  /** Whether to flag this reservation. */
  is_flagged?: boolean;
  /** Whether to star this reservation. */
  is_starred?: boolean;
  /** Whether to mark this reservation as checked. */
  is_checked?: boolean;
  /** The complete Optional Accessory selection for a Capital reservation. */
  optional_accessories?: AssetsReservationsOptionalAccessoriesInputItem[];
  /** Whether to notify eligible followers about a meaningful reservation change. */
  notify_reservation_update?: boolean;
  /** The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.reservations.cancellationInventoryOptions`. */
export interface AssetsReservationsCancellationInventoryOptionsParams {
  /** The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID. */
  asset_type_id: number;
  /** The reservation’s ID. */
  id: number;
}

/** Values for `assets.reservations.cancel`. */
export interface AssetsReservationsCancelParams {
  /** The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID. */
  asset_type_id: number;
  /** The reservation’s ID. */
  id: number;
  /** The exact outcome value to apply from the current options response. */
  inventory_outcome?: string;
  /** The quantity actually returned. */
  return_quantity?: number;
  /** The actual return date. */
  return_date?: string;
  /** The Storage Location receiving the return. */
  receiving_storage_location_id?: number;
  /** Whether to notify eligible followers of the affected locations. */
  notify_reservation_cancellation?: boolean;
  /** The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.pullSheet.export`. */
export interface AssetsPullSheetExportParams {
  /** Choose a printable Pull Sheet or an editable Word document. Omit for a PDF. Values are case-insensitive; a supplied blank, null or unsupported value is refused. */
  file_format?: string;
  /** An optional heading for this Pull Sheet. */
  title?: string;
  /** Optional special instructions printed at the top. */
  instructions?: string;
  /** Whether to include the Asset’s internal identifier. */
  include_internal_identifier?: boolean;
  /** Whether to include the type, make or model. */
  include_make_or_model?: boolean;
  /** Whether to include item weight. */
  include_weight?: boolean;
  /** Whether to include packaged weight. */
  include_packaged_weight?: boolean;
  /** Whether to include item dimensions. */
  include_dimensions?: boolean;
  /** Whether to include packaged dimensions. */
  include_packaged_dimensions?: boolean;
  /** Whether to include the Storage Location. */
  include_storage_location?: boolean;
  /** Whether to include the storage area. */
  include_storage_area?: boolean;
  /** Whether to include pull notes. */
  include_pull_notes?: boolean;
  /** Whether to include Shipping Logistics. */
  include_shipping_logistics?: boolean;
  /** Whether to include reservation and return dates. */
  include_reservation_date?: boolean;
  /** Whether to include reservation notes. */
  include_reservation_notes?: boolean;
  /** Whether to print a Pulled checkbox for each reservation and Optional Accessory. */
  include_pulled_checkboxes?: boolean;
  /** Whether to print a Returned checkbox for each reservation and Optional Accessory. */
  include_returned_checkboxes?: boolean;
  /** Only include selected Asset types. Send a comma-separated string or a JSON array of the IDs; omit it for both types. A supplied list must be nonempty and contain no duplicates. */
  filter_by_asset_type_ids?: string[];
  /** Only include these Shipping Logistics choices. */
  filter_by_shipping_logistics_ids?: string[];
  /** Only include selected reservations associated with these Storage Location IDs. */
  filter_by_storage_location_ids?: string[];
  /** Only include reservations matching any selected marker. Send comma-separated choices or a JSON array of them; omit this filter to include all markers. Values are case-insensitive; a supplied list must be nonempty and contain no duplicates. */
  flags?: string;
}

/** Values for `assets.images.upload`. */
export interface AssetsImagesUploadParams {
  /** The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response. */
  asset_id: number;
  /** One PNG, JPEG or GIF image. */
  file: FileInput;
  /** An optional crop rectangle in the uploaded image's raw pixels. */
  crop?: string;
}

/** Values for `assets.images.delete`. */
export interface AssetsImagesDeleteParams {
  /** The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response. */
  asset_id: number;
  /** The image_filename from this Asset's image list. */
  image_filename: string;
  /** The record_revision returned by GET /v1/assets/images with $include_record_revision=true. Include it to avoid overwriting changes to its image gallery. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.images.reorder`. */
export interface AssetsImagesReorderParams {
  /** The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response. */
  asset_id: number;
  /** Every current image filename, once each, in the desired order. */
  image_filenames: string[];
  /** The record_revision returned by GET /v1/assets/images with $include_record_revision=true. Include it to avoid overwriting changes to its image gallery. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.images.download`. */
export interface AssetsImagesDownloadParams {
  /** The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response. */
  asset_id: number;
  /** The image_filename from this Asset's image list. */
  image_filename: string;
}

/** Values for `assets.logs.list`. */
export interface AssetsLogsListParams {
  /** Only return entries written by this user. */
  filter_by_actor_user_id?: string;
  /** Only return entries containing this text. */
  filter_by_log_entry_contains_text?: string;
  /** Only return entries at or after this timestamp. */
  filter_by_create_timestamp_greater_than_or_equal_to?: string;
  /** Only return entries at or before this timestamp. */
  filter_by_create_timestamp_smaller_than_or_equal_to?: string;
  /** Only return entries filed under this Event ID in your workspace’s history. */
  filter_by_event_id?: number;
  /** Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs. */
  filter_by_event_tab_id?: number;
  /** Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive. */
  filter_by_context_type?: string;
  /** Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
  /** The maximum number of matching entries to return. */
  limit?: number;
  /** The number of matching entries to skip. */
  offset?: number;
}

/** Values for `financials.annualBudgets.list`. */
export interface FinancialsAnnualBudgetsListParams {
  /** Return only the saved budget for this year. Omit to list all saved budget years. A year that hasn't been set up returns an empty list. */
  filter_by_budget_year?: number;
  /** The maximum number of rows to return. Omit to return all remaining matching rows. */
  limit?: number;
  /** How many matching rows to skip. */
  offset?: number;
  /** Set to `true` to include each year's `record_revision`. Send that value as `expected_revision` when you update the same year to check for conflicting changes. Changes to formatting saved in ExhibitDay can change the revision even when the Notes look the same. */
  include_record_revision?: boolean;
}

/** Values for `financials.annualBudgets.update`. */
export interface FinancialsAnnualBudgetsUpdateParams {
  /** The budget year to update. To set up an eligible year, supply at least one budget field and omit `expected_revision`. A saved budget cannot be moved to a different year. */
  budget_year: number;
  /** The planned number of Events, as a whole number from 0 through 2,147,483,647. Omit or leave blank to keep the current number. This field cannot be cleared. */
  planned_num_events?: number;
  /** The planned Exhibit amount in your workspace currency, from 0 through 999,999,999,999,999.99. Send a number without currency symbols or grouping commas. Values are rounded to two decimal places with midpoint values away from zero, matching the budget editor. Omit or leave blank to keep the current amount */
  planned_exhibit_amount?: number | null;
  /** The planned Sponsorship amount in your workspace currency, from 0 through 999,999,999,999,999.99. Send a number without currency symbols or grouping commas. Values are rounded to two decimal places with midpoint values away from zero, matching the budget editor. Omit or leave blank to keep the current amount */
  planned_sponsorship_amount?: number | null;
  /** Send Budget Notes as plain text with line breaks. Omit or leave blank to keep the current Notes. Send `null` to clear them. When saved Notes already exceed a limit, an update can keep or shorten them. */
  notes?: string | null;
  /** The revision from the same Annual Budget year. Omit it to initialize an available missing year or save without a revision check. */
  expected_revision?: string;
}

/** Values for `financials.costCenterBreakdown.list`. */
export interface FinancialsCostCenterBreakdownListParams {
  /** Omit for all cost centers, use `0` for costs marked Not Specified, or use a cost center ID from your workspace. */
  filter_by_cost_center_id?: number;
  /** The maximum number of rows to return. Omit to return all remaining matching rows. */
  limit?: number;
  /** How many matching rows to skip. */
  offset?: number;
}

/** Values for `financials.eventCosts.list`. */
export interface FinancialsEventCostsListParams {
  /** Return costs for this Event only. Omit to return costs for all Events that match the other filters. */
  filter_by_event_id?: number;
  /** Include Events that start on or after this date. */
  filter_by_event_start_date_greater_than_or_equal_to?: string;
  /** Include Events that start on or before this date. */
  filter_by_event_start_date_smaller_than_or_equal_to?: string;
  /** Include Events that end on or after this date. */
  filter_by_event_end_date_greater_than_or_equal_to?: string;
  /** Include Events that end on or before this date. */
  filter_by_event_end_date_smaller_than_or_equal_to?: string;
  /** Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored. */
  filter_by_event_start_date_category?: string;
  /** Include Events that start in this fiscal year, using the same fiscal-year start month as Annual Budgets. Events must also match any start or end date filters you supply. Use either this filter or `filter_by_event_start_date_category`. If the date bounds don't overlap, the response contains an empty list and a warning. */
  filter_by_budget_year?: number;
  /** The maximum number of cost records to return. Omit to return all remaining matches. Use `$offset` for paging. `total_records` and the `X-Total-Count` header give the full count. `has_more` tells you whether more records are available. */
  limit?: number;
  /** How many cost records to skip. For the next page, add the number of records you received to the current offset. */
  offset?: number;
}

/** Values for `financials.miscAnnualExpenses.get`. */
export interface FinancialsMiscAnnualExpensesGetParams {
  /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
  include_record_revision?: boolean;
}

/** Values for `financials.miscAnnualExpenses.list`. */
export interface FinancialsMiscAnnualExpensesListParams {
  /** Only list the expenses of this budget year, for example 2030. Omit it for every year. GET /v1/references/budget_years lists the years you can choose, with or without a saved budget. */
  filter_by_budget_year?: number;
  /** The most expenses to return, as a whole number of 1 or more. Omit it for all remaining expenses. */
  limit?: number;
  /** How many expenses to skip before the first one returned (0 by default). */
  offset?: number;
}

/** Values for `financials.miscAnnualExpenses.create`. */
export interface FinancialsMiscAnnualExpensesCreateParams {
  /** The budget year to add the expense to, such as 2026. Choose a year from GET /v1/references/budget_years. If that year does not have an annual budget yet, ExhibitDay creates it with zero planned budgets, the same way the Annual Budgets page does. */
  budget_year: number;
  /** The description shown under Annual Budgets, up to 500 characters. Omit it or leave it blank to use Misc. Expense. */
  description?: string;
  /** The amount you plan to spend on this annual expense. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  planned_amount?: number;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
}

/** Values for `financials.miscAnnualExpenses.update`. */
export interface FinancialsMiscAnnualExpensesUpdateParams {
  /** The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense. */
  id: number;
  /** Optionally confirm the budget year for this expense. If supplied, it must match the current year; an existing expense cannot be moved to another budget year. */
  budget_year?: number;
  /** The description shown under Annual Budgets, up to 500 characters. Omit it or send a blank value to keep the current description. Send `null` to use Misc. Expense. */
  description?: string | null;
  /** The amount you plan to spend on this annual expense. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  planned_amount?: number | null;
  /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | CostInput | null;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `financials.miscAnnualExpenseCosts.list`. */
export interface FinancialsMiscAnnualExpenseCostsListParams {
  /** Only return the miscellaneous annual expense costs of this budget year, for example 2030. Omit it (or send all) for every year. budget_year is an older name for this parameter and is still accepted; send one of them. */
  filter_by_budget_year?: number;
  /** The most cost records to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching cost record and has_more is true while more pages follow (the X-Total-Count header carries the total too). */
  limit?: number;
  /** How many cost records to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of cost records you received to $offset. */
  offset?: number;
  /** Older name for filter_by_budget_year, still accepted. The specific budget year that you would like to retrieve miscellaneous annual expense costs for (e.g., 2026). */
  budget_year?: number;
}

/** Values for `workspaceSettings.users.list`. */
export interface WorkspaceSettingsUsersListParams {
  /** Only return the matching active users or Resources. Send one ID or an array of IDs from this workspace's Users list. Omit or send [] for no ID filter. Each ID allows up to 128 characters. IDs are case-sensitive text, not numbers. No matches returns an empty list. */
  filter_by_user_ids?: string[];
  /** Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched. */
  filter_by_name_contains_text?: string;
  /** Only include the user or Resource with this email address (a Resource's recorded contact email). The whole address must match; letter case, accents and surrounding spaces are ignored. */
  filter_by_email?: string;
  /** Only include members with this workspace role: 1 (Admin), 2 (Team Member), 3 (Guest) or 4 (Resource). Leave it out for every role. */
  filter_by_workspace_role_id?: number;
  /** Pass true to return only Resources, or false to return only users who can sign in. Leave it out to include both. */
  filter_by_is_resource?: boolean;
  /** Pass true to include each user's current effective permissions and all five content restrictions. The default is false, which leaves permissions=null for users. Resources always have permissions=null. */
  hydrate_permissions?: boolean;
  /** The most matching records to return (a whole number of 1 or more). Leave it out to return all remaining matching records. */
  limit?: number;
  /** How many matching records to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
  offset?: number;
  /** Order workspace members by their opaque user IDs (the default, ascending; membership ID breaks ties), or by display name as ExhibitDay shows it in your workspace's name format, such as `Jane Smith` or `Smith, Jane` (user ID breaks ties). Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
}

/** Values for `workspaceSettings.logs.list`. */
export interface WorkspaceSettingsLogsListParams {
  /** The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries. */
  limit?: number;
  /** How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
  offset?: number;
  /** Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase). */
  result_sort?: string;
  /** Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information. */
  filter_by_actor_user_id?: string;
  /** Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards. */
  filter_by_log_entry_contains_text?: string;
  /** Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second. */
  filter_by_create_timestamp_greater_than_or_equal_to?: string;
  /** Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound. */
  filter_by_create_timestamp_smaller_than_or_equal_to?: string;
  /** Only include entries filed under this Event id in your workspace history. */
  filter_by_event_id?: number;
  /** Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs. */
  filter_by_event_tab_id?: number;
  /** Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive. */
  filter_by_context_type?: string;
  /** Only include entries filed under this Asset id. Supply a positive whole number. */
  filter_by_asset_id?: number;
  /** Only include entries filed under this Storage Location id. Supply a positive whole number. */
  filter_by_storage_location_id?: number;
  /** Only include entries filed under this Task id. Supply a positive whole number. */
  filter_by_task_id?: number;
}

/** Values for `events.get`. */
export interface EventsGetParams {
  /** Set to true to include record_revision for a later Event update. */
  include_record_revision?: boolean;
}

/** Values for `events.list`. */
export interface EventsListParams {
  /** Text to find anywhere in the Event name. */
  filter_by_event_name_contains_text?: string;
  /** Include Events that start on or after this date. */
  filter_by_start_date_greater_than_or_equal_to?: string;
  /** Include Events that start on or before this date. */
  filter_by_start_date_smaller_than_or_equal_to?: string;
  /** Include Events that end on or after this date. */
  filter_by_end_date_greater_than_or_equal_to?: string;
  /** Include Events that end on or before this date. */
  filter_by_end_date_smaller_than_or_equal_to?: string;
  /** Only include Events with this Participation Status ID. */
  filter_by_event_participation_type_id?: number;
  /** Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored. */
  filter_by_event_format_id?: number;
  /** Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error. */
  filter_by_event_star_rating?: number;
  /** Only include Events with this tag. */
  filter_by_event_tag?: string;
  /** Only include Events whose integration metadata field 1 matches this value. */
  filter_by_integration_metadata_field_1?: string;
  /** Only include Events whose integration metadata field 2 matches this value. */
  filter_by_integration_metadata_field_2?: string;
  /** Only include Events whose integration metadata field 3 matches this value. */
  filter_by_integration_metadata_field_3?: string;
  /** Only include Events whose integration metadata field 4 matches this value. */
  filter_by_integration_metadata_field_4?: string;
  /** Only include Events whose integration metadata field 5 matches this value. */
  filter_by_integration_metadata_field_5?: string;
  /** Set to true to include each Event's Tasks. */
  hydrate_tasks?: boolean;
  /** Set to true to include each Event's Task Sections. */
  hydrate_task_sections_list?: boolean;
  /** Set to true to include each Event's Misc. Expenses & Credits. */
  hydrate_event_misc_expenses_and_credits?: boolean;
  /** Set to true to include the ROO score for each full Event. */
  hydrate_roo_score?: boolean;
  /** Set to true to include each Event's custom-field values. */
  hydrate_custom_fields?: boolean;
  /** Only include the Event with this ID. */
  event_id?: number;
  /** Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored. */
  filter_by_event_start_date_category?: string;
  /** The ID of the custom text or dropdown field to filter. */
  filter_by_custom_field_value_setting_id?: number;
  /** The value to match in the selected custom field. */
  filter_by_custom_field_value_setting_value?: string;
  /** How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form. */
  filter_by_custom_field_value_setting_match?: string;
  /** How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first. */
  result_sort?: string;
  /** Only include Events added or updated at or after this date and time. */
  filter_by_last_update_timestamp_greater_than_or_equal_to?: string;
  /** The maximum number of Events to return. Omit to return all remaining matches. */
  limit?: number;
  /** How many matching Events to skip. To get the next page, add the number of Events you received to the current offset. */
  offset?: number;
}

/** Values for `events.listLites`. */
export interface EventsListLitesParams {
  /** Text to find anywhere in the Event name. */
  filter_by_event_name_contains_text?: string;
  /** Include Events that start on or after this date. */
  filter_by_start_date_greater_than_or_equal_to?: string;
  /** Include Events that start on or before this date. */
  filter_by_start_date_smaller_than_or_equal_to?: string;
  /** Include Events that end on or after this date. */
  filter_by_end_date_greater_than_or_equal_to?: string;
  /** Include Events that end on or before this date. */
  filter_by_end_date_smaller_than_or_equal_to?: string;
  /** Only include Events with this Participation Status ID. */
  filter_by_event_participation_type_id?: number;
  /** Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored. */
  filter_by_event_format_id?: number;
  /** Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error. */
  filter_by_event_star_rating?: number;
  /** Only include Events with this tag. */
  filter_by_event_tag?: string;
  /** Only include Events whose integration metadata field 1 matches this value. */
  filter_by_integration_metadata_field_1?: string;
  /** Only include Events whose integration metadata field 2 matches this value. */
  filter_by_integration_metadata_field_2?: string;
  /** Only include Events whose integration metadata field 3 matches this value. */
  filter_by_integration_metadata_field_3?: string;
  /** Only include Events whose integration metadata field 4 matches this value. */
  filter_by_integration_metadata_field_4?: string;
  /** Only include Events whose integration metadata field 5 matches this value. */
  filter_by_integration_metadata_field_5?: string;
  /** Set to true to include each Event's Tasks. */
  hydrate_tasks?: boolean;
  /** Set to true to include each Event's Task Sections. */
  hydrate_task_sections_list?: boolean;
  /** Set to true to include each Event's Misc. Expenses & Credits. */
  hydrate_event_misc_expenses_and_credits?: boolean;
  /** Set to true to include the ROO score for each full Event. */
  hydrate_roo_score?: boolean;
  /** Set to true to include each Event's custom-field values. */
  hydrate_custom_fields?: boolean;
  /** Only include the Event with this ID. */
  event_id?: number;
  /** Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored. */
  filter_by_event_start_date_category?: string;
  /** The ID of the custom text or dropdown field to filter. */
  filter_by_custom_field_value_setting_id?: number;
  /** The value to match in the selected custom field. */
  filter_by_custom_field_value_setting_value?: string;
  /** How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form. */
  filter_by_custom_field_value_setting_match?: string;
  /** How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first. */
  result_sort?: string;
  /** Only include Events added or updated at or after this date and time. */
  filter_by_last_update_timestamp_greater_than_or_equal_to?: string;
  /** The maximum number of Events to return. Omit to return all remaining matches. */
  limit?: number;
  /** How many matching Events to skip. To get the next page, add the number of Events you received to the current offset. */
  offset?: number;
}

/** Values for `events.create`. */
export interface EventsCreateParams {
  /** The name of the new Event. */
  name: string;
  /** The Event's start date. */
  start_date: string;
  /** The Event's end date. */
  end_date: string;
  /** The Event format. Omit, leave blank or send JSON `null` to use In-Person. Named formats are also accepted; spaces, hyphens and underscores in a name are ignored. */
  format_id?: number;
  /** The Event's Participation Status ID. */
  participation_type_id?: number;
  /** The Event's star rating. Omit, leave blank or send JSON `null` to create it with no stars. Forms such as `3 stars`, `3-star` or `3_star` are also accepted. */
  star_rating?: number;
  /** The new Event's tags, as a comma-separated list or a JSON array of names. */
  tags?: string;
  /** The Booth tab reservation status. */
  booth_reservation_status_id?: number;
  /** The Booth tab reserve-by date. */
  booth_reserve_by_date?: string;
  /** The Booth tab date reserved. */
  booth_date_reserved?: string;
  /** Your integration's own text about this Event. */
  integration_metadata_field_1?: string;
  /** Your integration's own text about this Event. */
  integration_metadata_field_2?: string;
  /** Your integration's own text about this Event. */
  integration_metadata_field_3?: string;
  /** Your integration's own text about this Event. */
  integration_metadata_field_4?: string;
  /** Your integration's own text about this Event. */
  integration_metadata_field_5?: string;
}

/** Values for `events.update`. */
export interface EventsUpdateParams {
  /** The ID of the Event you want to update. */
  id: number;
  /** The new Event name. */
  name?: string;
  /** The Event's new start date. */
  start_date?: string;
  /** The Event's new end date. */
  end_date?: string;
  /** The new Participation Status ID. */
  participation_type_id?: number;
  /** The new Event format. Omit or leave blank to keep it. JSON `null` is refused because an Event must have a format. Named formats are also accepted; spaces, hyphens and underscores in a name are ignored. */
  format_id?: number;
  /** The new star rating. Omit or leave blank to keep it; `null` removes all stars. Forms such as `3 stars`, `3-star` or `3_star` are also accepted. */
  star_rating?: number | null;
  /** The complete list of Event tags, as a comma-separated list or a JSON array of names. */
  tags?: string | null;
  /** The Event website URL. */
  website_url?: string | null;
  /** The venue name. */
  venue_name?: string | null;
  /** The venue address. */
  venue_address?: string | null;
  /** Your booth dimensions or size. */
  booth_size?: string | null;
  /** Your booth number. */
  booth_number?: string | null;
  /** The notes shown on the Event's Information tab. */
  event_notes?: string | null;
  /** The notes shown on the Event's Booth tab. */
  booth_notes?: string | null;
  /** The notes shown on the Event's Budget tab. */
  budget_notes?: string | null;
  /** The notes shown on the Event's ROI tab. */
  roi_notes?: string | null;
  /** The Booth Reservation cost, as a number or cost object. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  booth_reservation_cost?: number | CostInput | null;
  /** The Booth Reservation payment status. Omit or leave blank to keep it; null resets it to N/A. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  booth_reservation_payment_status_id?: number | null;
  /** The Booth Reservation payment due date. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  booth_reservation_payment_due_date?: string | null;
  /** The next partial payment date for the Booth Reservation. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  booth_reservation_next_payment_due_date?: string | null;
  /** Notes about the Booth Reservation payment. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  booth_reservation_payment_notes?: string | null;
  /** The Booth tab reservation status. */
  booth_reservation_status_id?: number;
  /** The Booth tab reserve-by date. */
  booth_reserve_by_date?: string | null;
  /** The Booth tab date reserved. */
  booth_date_reserved?: string | null;
  /** The Booth Reservation budget for this Event. */
  budget_booth_reservation?: number | null;
  /** The Booth Services budget for this Event. */
  budget_booth_services?: number | null;
  /** The Attendee / Registration budget for this Event. */
  budget_attendee_registrations?: number | null;
  /** The Travel budget for this Event. */
  budget_travel?: number | null;
  /** The Giveaways budget for this Event. */
  budget_giveaways?: number | null;
  /** The Shipments budget for this Event. */
  budget_shipments?: number | null;
  /** The Event Activities budget (costs on the Playbook tab) for this Event. */
  budget_event_activities?: number | null;
  /** The Misc. Expenses budget for this Event. */
  budget_misc_expenses?: number | null;
  /** The Sponsorships budget for this Event. */
  budget_sponsorships?: number | null;
  /** The number of leads generated attributable to this Event. */
  roi_num_leads?: number | null;
  /** The number of Booth impressions or walk-bys attributable to this Event. */
  roi_num_impressions_booth?: number | null;
  /** The number of Sponsorship impressions attributable to this Event. */
  roi_num_impressions_sponsorships?: number | null;
  /** The number of social or traditional media impressions attributable to this Event. */
  roi_num_impressions_media?: number | null;
  /** The number of meetings with existing customers attributable to this Event. */
  roi_num_meetings_existing_customers?: number | null;
  /** The number of meetings with new or potential customers attributable to this Event. */
  roi_num_meetings_new_customers?: number | null;
  /** The sales amount already closed and attributable to this Event. */
  roi_amount_actual_sales?: number | null;
  /** The additional potential sales amount attributable to this Event. */
  roi_amount_potential_sales?: number | null;
  /** Your integration's own text about this Event. */
  integration_metadata_field_1?: string | null;
  /** Your integration's own text about this Event. */
  integration_metadata_field_2?: string | null;
  /** Your integration's own text about this Event. */
  integration_metadata_field_3?: string | null;
  /** Your integration's own text about this Event. */
  integration_metadata_field_4?: string | null;
  /** Your integration's own text about this Event. */
  integration_metadata_field_5?: string | null;
  /** The record_revision from your last read. Send it to avoid overwriting a later change. */
  expected_revision?: string;
}

/** Values for `events.copy`. */
export interface EventsCopyParams {
  /** The ID of the existing Event to copy in your workspace. Get a current ID from GET /v1/events. */
  event_id: number;
  /** The new Event's name. Omit it to use Copy of followed by the source Event's name, shortened to fit if necessary. An explicitly blank or null name is refused unless $ignore_params_with_empty_values is enabled. */
  name?: string;
  /** The new start date in yyyy-MM-dd format. Supply both dates or omit both to keep the source Event's dates. */
  start_date?: string;
  /** The new end date in yyyy-MM-dd format, on or after start_date. Supply both dates or omit both. */
  end_date?: string;
  /** An available Event participation status ID. Omit it to keep the source status if it is still available, or use Considering when it is no longer available. */
  participation_type_id?: number;
  /** Copy the Information fields and their saved documents and custom fields. Omitted, blank or null uses the documented default. */
  copy_info?: boolean;
  /** Copy Tasks, their named sections and saved attachments. Omitted, blank or null uses the documented default. */
  copy_tasks?: boolean;
  /** Copy Booth details, Booth Services and their saved file attachments. Omitted, blank or null uses the documented default. */
  copy_booth?: boolean;
  /** Copy Attendee / Registration records and their saved file attachments. Omitted, blank or null uses the documented default. */
  copy_staff?: boolean;
  /** Copy Travel Reservations and their saved file attachments. Omitted, blank or null uses the documented default. */
  copy_travel?: boolean;
  /** Copy Shipments, their Shipment Components and their saved file attachments. Omitted, blank or null uses the documented default. */
  copy_shipments?: boolean;
  /** Copy Giveaways and their saved file attachments. Omitted, blank or null uses the documented default. */
  copy_giveaways?: boolean;
  /** Copy Sponsorships and their saved file attachments. Omitted, blank or null uses the documented default. */
  copy_sponsorships?: boolean;
  /** Copy Playbook Activities and their saved file attachments. Omitted, blank or null uses the documented default. */
  copy_playbook?: boolean;
  /** Copy Misc. Expenses & Credits and their saved file attachments. Omitted, blank or null uses the documented default. */
  copy_misc_expenses_credits?: boolean;
  /** Copy the Event's budget amounts and budget notes. Omitted, blank or null uses the documented default. */
  copy_budget?: boolean;
  /** Copy the Special tab's custom fields. Omitted, blank or null uses the documented default. */
  copy_special_tab?: boolean;
  /** Copy the Event Objectives and their priorities. Omitted, blank or null uses the documented default. */
  copy_objectives?: boolean;
  /** Also copy Booth Reservation and Booth Service costs, payment information and invoice attachments when copy_booth is true. Omitted, blank or null uses the documented default. */
  copy_booth_costs?: boolean;
  /** Also copy Attendee / Registration costs, payment information and invoice attachments when copy_staff is true. Omitted, blank or null uses the documented default. */
  copy_staff_costs?: boolean;
  /** Also copy Travel costs, payment information and invoice attachments when copy_travel is true. Omitted, blank or null uses the documented default. */
  copy_travel_costs?: boolean;
  /** Also copy Shipment costs, payment information and invoice attachments when copy_shipments is true. Omitted, blank or null uses the documented default. */
  copy_shipments_costs?: boolean;
  /** Also copy Giveaway costs, payment information and invoice attachments when copy_giveaways is true. Omitted, blank or null uses the documented default. */
  copy_giveaways_costs?: boolean;
  /** Also copy Sponsorship costs, payment information and invoice attachments when copy_sponsorships is true. Omitted, blank or null uses the documented default. */
  copy_sponsorships_costs?: boolean;
  /** Also copy Misc. Expense / Credit amounts, payment information and invoice attachments when copy_misc_expenses_credits is true. Omitted, blank or null uses the documented default. */
  copy_misc_expenses_credits_costs?: boolean;
  /** Also copy Playbook Activity Costs and their invoice attachments when copy_playbook is true. Omitted, blank or null uses the documented default. */
  copy_playbook_costs?: boolean;
  /** Keep saved Information dates when copy_info is true. Omitted, blank or null uses the documented default. */
  copy_info_dates?: boolean;
  /** Keep the source Tasks' stored assignee and tagged-people associations when copy_tasks is true. The default creates unassigned Tasks without tagged people. Omitted, blank or null uses the documented default. */
  keep_task_assignees?: boolean;
  /** Keep Objective achievement scores and return-on-objectives notes when copy_objectives is true. Omitted, blank or null uses the documented default. */
  copy_objective_scores?: boolean;
  /** Allow the usual copied-Event notifications for eligible copied people. Send false to suppress that copied batch; due-date reminders remain a separate behavior. Omitted, blank or null uses the documented default. */
  notify?: boolean;
  /** How copied Tasks get due dates when copy_tasks is true. none leaves them empty; same_date keeps the stored dates; same_offset keeps each Task's calendar-day offset from the Event start date, applied to the new start date. Default: none. */
  task_due_date_mode?: string;
}

/** Values for `relatedItems.list`. */
export interface RelatedItemsListParams {
  /** The type of the record whose links you want: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration. */
  source_item_type_id: number;
  /** The ID of the record whose links you want, for the type in source_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services) */
  source_item_id: number;
  /** Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type. */
  source_item_asset_type_id?: number;
  /** The most links to return: a positive whole number. Leave it out to return all remaining links. */
  limit?: number;
  /** How many links to skip: zero or a positive whole number; zero by default. */
  offset?: number;
}

/** Values for `relatedItems.create`. */
export interface RelatedItemsCreateParams {
  /** The type of the record you are linking from: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration. */
  source_item_type_id: number;
  /** The ID of the record you are linking from, for the type in source_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services) */
  source_item_id: number;
  /** The record or records to link: one JSON object or a JSON array of up to 100 objects, each with related_item_type_id, related_item_id and, for Asset Reservations only, related_item_asset_type_id (1 Capital, 2 Collateral). */
  related_items: RelatedItemsRelatedItemsInputItem[];
  /** Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type. */
  source_item_asset_type_id?: number;
}

/** Values for `tasks.get`. */
export interface TasksGetParams {
  /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
  include_record_revision?: boolean;
}

/** Values for `tasks.list`. */
export interface TasksListParams {
  /** Only include tasks from this given event. */
  filter_by_event_id?: number;
  /** Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter. */
  filter_by_general_tasks_only?: boolean;
  /** If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed. */
  filter_by_incomplete_only?: boolean;
  /** If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed. */
  filter_by_completed_only?: boolean;
  /** Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out. */
  filter_by_completed_date_greater_than_or_equal_to?: string;
  /** Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out. */
  filter_by_completed_date_smaller_than_or_equal_to?: string;
  /** If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set. */
  filter_by_no_due_date?: boolean;
  /** Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). */
  filter_by_due_date_greater_than_or_equal_to?: string;
  /** Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). */
  filter_by_due_date_smaller_than_or_equal_to?: string;
  /** Only include tasks that have an assignee. Unassigned tasks will get excluded. */
  filter_by_has_assignee?: boolean;
  /** Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it. */
  filter_by_assignee_user_id?: string;
  /** Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards). */
  filter_by_task_name_contains_text?: string;
  /** Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp */
  filter_by_task_details_contains_text?: string;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
  /** Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_1?: string;
  /** Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_2?: string;
  /** Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_3?: string;
  /** Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_4?: string;
  /** Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_5?: string;
  /** Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments. */
  hydrate_task_comments?: boolean;
  /** Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse. */
  filter_by_contributor_user_ids?: string[];
  /** How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging. */
  filter_by_contributor_user_ids_match_type?: string;
  /** Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id. */
  filter_by_completer_user_id?: string;
  /** Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event. */
  result_sort?: string;
  /** Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged */
  filter_by_last_update_timestamp_greater_than_or_equal_to?: string;
  /** The most tasks to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task and has_more is true while more pages follow (the X-Total-Count header carries the total too). Without $limit, every matching task is returned. */
  limit?: number;
  /** How many tasks to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of tasks you received to $offset. */
  offset?: number;
}

/** Values for `tasks.listLites`. */
export interface TasksListLitesParams {
  /** Only include tasks from this given event. */
  filter_by_event_id?: number;
  /** Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter. */
  filter_by_general_tasks_only?: boolean;
  /** If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed. */
  filter_by_incomplete_only?: boolean;
  /** If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed. */
  filter_by_completed_only?: boolean;
  /** Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out. */
  filter_by_completed_date_greater_than_or_equal_to?: string;
  /** Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out. */
  filter_by_completed_date_smaller_than_or_equal_to?: string;
  /** If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set. */
  filter_by_no_due_date?: boolean;
  /** Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). */
  filter_by_due_date_greater_than_or_equal_to?: string;
  /** Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). */
  filter_by_due_date_smaller_than_or_equal_to?: string;
  /** Only include tasks that have an assignee. Unassigned tasks will get excluded. */
  filter_by_has_assignee?: boolean;
  /** Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it. */
  filter_by_assignee_user_id?: string;
  /** Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards). */
  filter_by_task_name_contains_text?: string;
  /** Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp */
  filter_by_task_details_contains_text?: string;
  /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
  hydrate_related_items?: boolean;
  /** Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_1?: string;
  /** Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_2?: string;
  /** Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_3?: string;
  /** Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_4?: string;
  /** Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. */
  filter_by_integration_metadata_field_5?: string;
  /** Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments. */
  hydrate_task_comments?: boolean;
  /** Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse. */
  filter_by_contributor_user_ids?: string[];
  /** How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging. */
  filter_by_contributor_user_ids_match_type?: string;
  /** Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id. */
  filter_by_completer_user_id?: string;
  /** Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event. */
  result_sort?: string;
  /** Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged */
  filter_by_last_update_timestamp_greater_than_or_equal_to?: string;
  /** The most tasks to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task and has_more is true while more pages follow (the X-Total-Count header carries the total too). Without $limit, every matching task is returned. */
  limit?: number;
  /** How many tasks to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of tasks you received to $offset. */
  offset?: number;
}

/** Values for `tasks.create`. */
export interface TasksCreateParams {
  /** The name/short description of the task. */
  name: string;
  /** The id of the event you would like to add the task under. If this value is not provided, the task will be added as a general (non-event-specific) task in your workspace (under the main Task Board). */
  event_id?: number;
  /** The id of the event task section that the task should be placed under. Leave this value blank if you don't want to place/categorize the task under a specific event task section. Note: you can get a list of available Task Section Ids for a given event using the /v1/events/info endpoint. */
  task_section_id?: number;
  /** Whether the task is complete. Use true or false. If omitted or blank, the default is false. */
  is_completed?: boolean;
  /** Task due date (format: YYYY-MM-DD). */
  due_date?: string;
  /** The id of the user you would like to assign the task to. If you want the task to be unassigned, leave the value for this parameter blank. Use `GET /v1/references/users_and_resources` to find a workspace user ID. The `can_have_tasks_assigned` field is `true` for users eligible for assignment. */
  assignee_user_id?: string;
  /** The contributors (tagged users) for this task: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. Each ID must be a user who can be assigned tasks. */
  contributor_user_ids?: string[];
  /** Task details as plain text, with line breaks. HTML tags are removed. GET returns the details as stored HTML. Convert `<br/>` to line breaks and decode HTML entities before comparing or resubmitting. Resubmitting rich text from the web app keeps its text but loses its formatting. */
  details?: string;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_1?: string;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_2?: string;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_3?: string;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_4?: string;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_5?: string;
}

/** Values for `tasks.update`. */
export interface TasksUpdateParams {
  /** The Id of the task you would like to update. */
  id: number;
  /** The name/short description of the task. */
  name?: string;
  /** The id of the event you would like to move the task to. To make it a general task (one that is not under any event), pass in null. A moved task is placed at the top of its new task list and taken out of its task section; to place it under one of the new event's task sections, also pass in task_section_id. */
  event_id?: number | null;
  /** The id of the event task section that the task should be placed under. If you don't want to place/categorize the task under a specific event task section, pass in the value "null" for this parameter. Note: you can get a list of available Task Section Ids for a given event using the /v1/events/info endpoint. */
  task_section_id?: number | null;
  /** Whether the task is complete. Use true or false. Omission or a blank value leaves its completion status unchanged. */
  is_completed?: boolean;
  /** Task due date in YYYY-MM-DD format. To remove the due date, pass in null (JSON null or the string "null"). Omit this parameter, or pass in an empty value, to leave the due date unchanged. */
  due_date?: string | null;
  /** The User Id of the user you would like to assign the task to. If you want the task to be unassigned, pass in the value "null" for this parameter. Use `GET /v1/references/users_and_resources` to find a workspace user ID. The `can_have_tasks_assigned` field is `true` for users eligible for assignment. */
  assignee_user_id?: string | null;
  /** The complete list of contributors (tagged users) for this task: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. Sending it replaces the current contributors; [] or null removes them all. */
  contributor_user_ids?: string[] | null;
  /** People to add as contributors (tagged users) of this task, keeping its current contributors: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID (GET /v1/references/users_and_resources lists the user IDs). In form or query requests, send the array as text. */
  add_contributor_user_ids?: string[];
  /** Contributors (tagged users) to remove from this task, keeping the others: a JSON array of unique user IDs, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. The same ID twice, in any letter case, is refused. */
  remove_contributor_user_ids?: string[];
  /** Task details as plain text, with line breaks. HTML tags are removed. GET returns the details as stored HTML. Convert `<br/>` to line breaks and decode HTML entities before comparing or resubmitting. Resubmitting rich text from the web app keeps its text but loses its formatting. */
  details?: string | null;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_1?: string | null;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_2?: string | null;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_3?: string | null;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_4?: string | null;
  /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
  integration_metadata_field_5?: string | null;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `tasks.importFromEvent`. */
export interface TasksImportFromEventParams {
  /** The ID of the existing Event whose Tasks you want to copy. It must be a different Event in your workspace. */
  source_event_id: number;
  /** The ID of the Event that will receive the copied Tasks. */
  event_id: number;
  /** An optional nonempty JSON array of distinct positive Task IDs from the source Event, or one Task ID on its own (a list of one). Omit this parameter to copy all its Tasks. An ID that is not (or no longer) a Task of the source Event is skipped: the other Tasks are copied and a warning names each skipped ID. */
  task_ids?: number[];
  /** An existing Task Section under the target Event. Omit it, or send JSON null or blank, to place the copied Tasks in Uncategorized. This does not copy the source section. */
  task_section_id?: number | null;
  /** Send true to keep current eligible assignees and tagged people. The default false creates unassigned Tasks without tagged people. It sends no new assignment or tagging emails. */
  keep_assignees?: boolean;
  /** Choose how copied Tasks get due dates. Omit this field to leave them empty. You can keep the original dates or keep each Task's calendar-day offset from the source Event start date, measured from the target Event start date. If a resulting date is outside the supported range, no Tasks are copied. */
  due_date_mode?: string;
  /** Send true to copy each selected Task's saved attachments that your access allows. The default is false. The attachments are added to the new Tasks right away, and their files are copied in the background shortly after. Source files are never changed. */
  keep_attachments?: boolean;
}

/** Values for `assets.get`. */
export interface AssetsGetParams {
  /** Whether to include the reservations you can read. */
  hydrate_reservations?: boolean;
  /** Whether to include record_revision for a later change. */
  include_record_revision?: boolean;
}

/** Values for `assets.list`. */
export interface AssetsListParams {
  /** The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`. */
  filter_by_asset_id?: number;
  /** Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types. */
  filter_by_asset_type_id?: number;
  /** Include Assets with the selected status. Omit to include both Active and Archived Assets. */
  filter_by_asset_status_id?: number;
  /** Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters. */
  filter_by_asset_name_contains_text?: string;
  /** The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored. */
  filter_by_asset_tag?: string;
  /** Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`. */
  filter_by_default_storage_location_id?: number;
  /** The value to match in integration metadata field 1. */
  filter_by_integration_metadata_field_1?: string;
  /** The value to match in integration metadata field 2. */
  filter_by_integration_metadata_field_2?: string;
  /** The value to match in integration metadata field 3. */
  filter_by_integration_metadata_field_3?: string;
  /** The value to match in integration metadata field 4. */
  filter_by_integration_metadata_field_4?: string;
  /** The value to match in integration metadata field 5. */
  filter_by_integration_metadata_field_5?: string;
  /** The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used. */
  filter_by_custom_field_value_setting_id?: number;
  /** The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field. */
  filter_by_custom_field_value_setting_value?: string;
  /** How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. */
  filter_by_custom_field_value_setting_match?: string;
  /** The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral. */
  filter_by_reservation_date_greater_than_or_equal_to?: string;
  /** The latest checkout date for Capital Assets or the latest Reservation Date for Collateral. */
  filter_by_reservation_date_smaller_than_or_equal_to?: string;
  /** The earliest reservation return date. Capital Assets only. */
  filter_by_reservation_return_date_greater_than_or_equal_to?: string;
  /** The latest reservation return date. Capital Assets only. */
  filter_by_reservation_return_date_smaller_than_or_equal_to?: string;
  /** The first day of the period you want to check. Send both overlap dates. Capital Assets only. */
  filter_by_reservation_overlaps_start_date?: string;
  /** The last day of the period you want to check. Send both overlap dates. Capital Assets only. */
  filter_by_reservation_overlaps_end_date?: string;
  /** Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused. */
  result_sort?: string;
  /** The maximum number of Assets to return. Omit to return all remaining matches. */
  limit?: number;
  /** How many matching Assets to skip. For the next page, add the number of Assets you received to the current offset. */
  offset?: number;
  /** Set to `true` to include all reservations you can access for each full Asset result. */
  hydrate_reservations?: boolean;
}

/** Values for `assets.listLites`. */
export interface AssetsListLitesParams {
  /** The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`. */
  filter_by_asset_id?: number;
  /** Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types. */
  filter_by_asset_type_id?: number;
  /** Include Assets with the selected status. Omit to include both Active and Archived Assets. */
  filter_by_asset_status_id?: number;
  /** Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters. */
  filter_by_asset_name_contains_text?: string;
  /** The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored. */
  filter_by_asset_tag?: string;
  /** Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`. */
  filter_by_default_storage_location_id?: number;
  /** The value to match in integration metadata field 1. */
  filter_by_integration_metadata_field_1?: string;
  /** The value to match in integration metadata field 2. */
  filter_by_integration_metadata_field_2?: string;
  /** The value to match in integration metadata field 3. */
  filter_by_integration_metadata_field_3?: string;
  /** The value to match in integration metadata field 4. */
  filter_by_integration_metadata_field_4?: string;
  /** The value to match in integration metadata field 5. */
  filter_by_integration_metadata_field_5?: string;
  /** The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used. */
  filter_by_custom_field_value_setting_id?: number;
  /** The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field. */
  filter_by_custom_field_value_setting_value?: string;
  /** How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. */
  filter_by_custom_field_value_setting_match?: string;
  /** The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral. */
  filter_by_reservation_date_greater_than_or_equal_to?: string;
  /** The latest checkout date for Capital Assets or the latest Reservation Date for Collateral. */
  filter_by_reservation_date_smaller_than_or_equal_to?: string;
  /** The earliest reservation return date. Capital Assets only. */
  filter_by_reservation_return_date_greater_than_or_equal_to?: string;
  /** The latest reservation return date. Capital Assets only. */
  filter_by_reservation_return_date_smaller_than_or_equal_to?: string;
  /** The first day of the period you want to check. Send both overlap dates. Capital Assets only. */
  filter_by_reservation_overlaps_start_date?: string;
  /** The last day of the period you want to check. Send both overlap dates. Capital Assets only. */
  filter_by_reservation_overlaps_end_date?: string;
  /** Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused. */
  result_sort?: string;
  /** The maximum number of Assets to return. Omit to return all remaining matches. */
  limit?: number;
  /** How many matching Assets to skip. For the next page, add the number of Assets you received to the current offset. */
  offset?: number;
  /** Set to `true` to include all reservations you can access for each full Asset result. */
  hydrate_reservations?: boolean;
}

/** Values for `assets.create`. */
export interface AssetsCreateParams {
  /** The type of Asset to create. Capital tracks one item; Collateral tracks quantities. The new Asset is Active, and its type cannot be changed later. */
  asset_type_id: number;
  /** The Asset name. */
  name?: string;
  /** The default Storage Location for a Capital Asset. Collateral doesn't have one; a value sent for Collateral is refused. */
  default_storage_location_id?: number;
  /** For Capital, Strict blocks every day of an existing reservation, including checkout and return; Moderate allows those first and last days; Liberal allows overlaps. Omit to use your workspace default for Capital. Collateral always uses Liberal; any other value is refused. */
  asset_reservation_policy_id?: number;
  /** Your internal identifier for the Asset. */
  internal_identifier?: string;
  /** The Asset’s type, make or model. */
  make_or_model?: string;
  /** The Asset description as plain text. */
  description?: string;
  /** A more specific storage area, such as a shelf or bin. */
  storage_area?: string;
  /** Plain-text instructions for preparing or pulling this Asset. */
  pull_notes?: string;
  /** The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | AssetCostInput | null;
  /** The unpackaged length. */
  dimensions_length?: number;
  /** The unpackaged width. */
  dimensions_width?: number;
  /** The unpackaged height. */
  dimensions_height?: number;
  /** Notes about the unpackaged dimensions. */
  dimensions_notes?: string;
  /** The packaged length. */
  dimensions_packaged_length?: number;
  /** The packaged width. */
  dimensions_packaged_width?: number;
  /** The packaged height. */
  dimensions_packaged_height?: number;
  /** Notes about the packaged dimensions. */
  dimensions_packaged_notes?: string;
  /** The unpackaged weight. */
  weight?: number;
  /** Notes about the unpackaged weight. */
  weight_notes?: string;
  /** The packaged weight. */
  weight_packaged?: number;
  /** Notes about the packaged weight. */
  weight_packaged_notes?: string;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_1?: string;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_2?: string;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_3?: string;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_4?: string;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_5?: string;
  /** The complete list of tags for this Asset. */
  tags?: string[] | null;
  /** Custom field values, keyed by custom field ID. */
  custom_fields?: Record<number, unknown>;
}

/** Values for `assets.update`. */
export interface AssetsUpdateParams {
  /** The ID of the Asset to update. */
  id: number;
  /** Optionally confirm the existing Asset type. Capital tracks one item; Collateral tracks quantities. If supplied, it must match; the type cannot be changed or cleared. */
  asset_type_id?: number;
  /** The Asset name. */
  name?: string;
  /** The default Storage Location for a Capital Asset. Collateral doesn't have one; a value sent for Collateral is refused. */
  default_storage_location_id?: number;
  /** For Capital, Strict blocks every day of an existing reservation, including checkout and return; Moderate allows those first and last days; Liberal allows overlaps. Collateral only accepts Liberal. Omit to keep the current policy. It cannot be cleared. */
  asset_reservation_policy_id?: number;
  /** Your internal identifier for the Asset. */
  internal_identifier?: string | null;
  /** The Asset’s type, make or model. */
  make_or_model?: string | null;
  /** The Asset description as plain text. */
  description?: string | null;
  /** A more specific storage area, such as a shelf or bin. */
  storage_area?: string | null;
  /** Plain-text instructions for preparing or pulling this Asset. */
  pull_notes?: string | null;
  /** The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
  cost?: number | AssetCostInput | null;
  /** The unpackaged length. */
  dimensions_length?: number | null;
  /** The unpackaged width. */
  dimensions_width?: number | null;
  /** The unpackaged height. */
  dimensions_height?: number | null;
  /** Notes about the unpackaged dimensions. */
  dimensions_notes?: string | null;
  /** The packaged length. */
  dimensions_packaged_length?: number | null;
  /** The packaged width. */
  dimensions_packaged_width?: number | null;
  /** The packaged height. */
  dimensions_packaged_height?: number | null;
  /** Notes about the packaged dimensions. */
  dimensions_packaged_notes?: string | null;
  /** The unpackaged weight. */
  weight?: number | null;
  /** Notes about the unpackaged weight. */
  weight_notes?: string | null;
  /** The packaged weight. */
  weight_packaged?: number | null;
  /** Notes about the packaged weight. */
  weight_packaged_notes?: string | null;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_1?: string | null;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_2?: string | null;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_3?: string | null;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_4?: string | null;
  /** A text value for your integration, such as an ID from another system. */
  integration_metadata_field_5?: string | null;
  /** The complete list of tags for this Asset. */
  tags?: string[] | null;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
  /** Custom field values, keyed by custom field ID. */
  custom_fields?: Record<number, unknown>;
}

/** Values for `assets.archive`. */
export interface AssetsArchiveParams {
  /** The ID of the Asset to archive. */
  id: number;
  /** Whether to remove the Asset’s sharing settings. */
  unshare_on_archive?: boolean;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.unarchive`. */
export interface AssetsUnarchiveParams {
  /** The ID of the Asset to restore. */
  id: number;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `assets.checkAvailability`. */
export interface AssetsCheckAvailabilityParams {
  /** The ID of the Asset to check. */
  asset_id: number;
  /** The type of Asset whose availability to check. Capital tracks one item; Collateral tracks quantities. Supply it even when you know the Asset ID. */
  asset_type_id: number;
  /** The first day of the proposed Capital reservation. */
  start_date?: string;
  /** The return date of the proposed Capital reservation. */
  end_date?: string;
  /** The date on which to check Collateral quantity. */
  as_of_date?: string;
  /** A Storage Location to restrict the Collateral quantity check to. */
  storage_location_id?: number;
  /** The existing reservation being edited, to exclude from this check. */
  excluded_reservation_id?: number;
}

/** Values for `references.usersAndResources`. */
export interface ReferencesUsersAndResourcesParams {
  /** Pass in true to only include the users who can have tasks assigned to them (resources, and users who can't be assigned tasks, are left out). */
  filter_by_can_have_tasks_assigned?: boolean;
  /** Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched. */
  filter_by_name_contains_text?: string;
}

/** Values for `references.eventCustomFields`. */
export interface ReferencesEventCustomFieldsParams {
  /** Set true to also include custom File fields and their field_name values. Omit this option or use false for the existing list. The option returns definitions only, without saved field values, attachment ids or file contents. Matching copies count once. Cookie-only options are refused. */
  hydrate_file_fields?: boolean;
  /** Set to false to omit hidden custom fields. */
  include_hidden_fields?: boolean;
}

/** Values for `references.assetCustomFields`. */
export interface ReferencesAssetCustomFieldsParams {
  /** Set to false to omit hidden custom fields. */
  include_hidden_fields?: boolean;
}

/** Values for `workspaceSettings.get`. */
export interface WorkspaceSettingsGetParams {
  /** Include the available currency, time-zone and fiscal-year start-month choices. The default is false; available_options is null unless requested. */
  include_available_options?: boolean;
  /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
  include_record_revision?: boolean;
}

/** Values for `workspaceSettings.update`. */
export interface WorkspaceSettingsUpdateParams {
  /** The workspace name. A changed name must have 1 to 30 characters, excluding surrounding spaces. Some emoji count as more than one character. A blank name keeps the current name and returns a warning; your other changes are still saved. */
  name?: string;
  /** The ID of a time zone in available_options.timezones. IDs are matched without regard to case or surrounding spaces and saved with the listed spelling. */
  timezone_id?: string;
  /** The currency used to display workspace amounts. Choose an ID from available_options.currencies. Changing the currency changes the symbol shown on all amounts; the numbers are not converted. */
  workspace_currency_id?: number;
  /** Choose First Last to show the given name before the family name, or Last, First to show the family name first. */
  user_display_name_format_id?: number;
  /** Smart considers each Event's Participation Status before warning about overlapping attendee bookings. Strict warns for all such overlaps. Disabled turns these warnings off. */
  attendee_double_book_warning_mode_id?: number;
  /** Whether the Recent Activity Feed is enabled. */
  is_activity_feed_enabled?: boolean;
  /** Whether Event IDs are displayed. */
  is_event_id_display_enabled?: boolean;
  /** Choose Compact for smaller Event cards or Expanded for larger cards. */
  event_cards_view_mode_id?: number;
  /** For Team Members and Guests, show an Access Denied message when an area is unavailable, or hide the unavailable area. */
  user_permission_denial_behavior_type_id?: number;
  /** Hide Summary Details keeps linked-item summaries hidden from users who cannot view the item. Show Limited Summaries lets them see a brief summary without granting access to the full item. */
  related_items_summary_mode_id?: number;
  /** Choose Pounds or Kilograms for weight. Changing this preference does not rescale stored measurements. */
  asset_weight_unit_type_id?: number;
  /** Choose Inches / Cubic Feet or Centimeters / Cubic Meters for dimensions and volume. Changing this preference does not rescale stored measurements. */
  asset_dimensions_unit_type_id?: number;
  /** The month in which the budget year starts. Changing it changes which budget year each cost belongs to. This affects Annual Budget and Metrics reports and API results grouped or filtered by budget year. */
  workspace_fiscal_year_start_month?: number;
  /** This setting is for Planna (ExhibitDay's AI Assistant / Chatbot). Data-restricted answers questions about ExhibitDay features. Data-enabled can use workspace data. Disabled turns the AI Assistant off. Send a different value only when GET returns a number for this field. */
  ai_chatbot_availability_type_id?: number;
  /** MCP Access controls how users can work with ChatGPT, Claude, and other AI assistants in ExhibitDay. With Read-only (Allow viewing only), users can ask their AI assistants to find information and answer questions about workspace data. */
  mcp_server_availability_type_id?: number;
  /** The "Allow deleting records" checkbox under MCP Access. true lets users ask their AI assistants to delete things, such as Events, Tasks, Assets, records, comments, attachments, Task sections and Storage Locations. false keeps adding and changing records but blocks deleting through AI assistants */
  is_mcp_deletion_allowed?: boolean;
  /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
  expected_revision?: string;
}

/** Values for `search`. */
export interface SearchParams {
  /** The kinds of records to search. */
  record_types?: string;
  /** Set to false to leave out past Events. */
  include_past_events?: boolean;
  /** Set to false to leave out Completed Tasks. */
  include_completed_tasks?: boolean;
  /** Set to false to leave out Archived Assets. */
  include_archived_assets?: boolean;
  /** The most matches to return. */
  limit?: number;
  /** How many matches to skip. */
  offset?: number;
}
