// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
import { pages, type CreateOptions, type DownloadedFile, type Page, type RequestOptions, type Transport } from "./core.js";
import type { AssetsArchiveParams, AssetsCheckAvailabilityParams, AssetsCreateParams, AssetsCustomFieldFilesDeleteParams, AssetsCustomFieldFilesDownloadParams, AssetsCustomFieldFilesGetParams, AssetsCustomFieldFilesReplaceParams, AssetsCustomFieldFilesUploadParams, AssetsGetParams, AssetsImagesDeleteParams, AssetsImagesDownloadParams, AssetsImagesReorderParams, AssetsImagesUploadParams, AssetsInventoryAdjustmentsCreateParams, AssetsInventoryAdjustmentsDeleteParams, AssetsInventoryAdjustmentsGetParams, AssetsInventoryAdjustmentsListParams, AssetsInventoryAdjustmentsUpdateParams, AssetsListLitesParams, AssetsListParams, AssetsLogsListParams, AssetsPullSheetExportParams, AssetsReservationsAttachmentsListParams, AssetsReservationsAttachmentsUploadParams, AssetsReservationsCancelParams, AssetsReservationsCancellationInventoryOptionsParams, AssetsReservationsCreateParams, AssetsReservationsGetParams, AssetsReservationsListParams, AssetsReservationsLogisticalRecordsCreateParams, AssetsReservationsLogisticalRecordsDeleteParams, AssetsReservationsLogisticalRecordsListParams, AssetsReservationsLogisticalRecordsUpdateParams, AssetsReservationsUpdateParams, AssetsStorageLocationsCapitalAssetsListLitesParams, AssetsStorageLocationsCapitalAssetsListParams, AssetsStorageLocationsCollateralTransactionsListParams, AssetsStorageLocationsCreateParams, AssetsStorageLocationsDeleteParams, AssetsStorageLocationsGetParams, AssetsStorageLocationsListParams, AssetsStorageLocationsLogsListParams, AssetsStorageLocationsUpdateParams, AssetsUnarchiveParams, AssetsUpdateParams, EventsAttachmentsListParams, EventsAttachmentsUploadParams, EventsBinderExportParams, EventsBoothInvoiceReplaceParams, EventsBoothInvoiceUploadParams, EventsBoothServicesAttachmentsListParams, EventsBoothServicesAttachmentsUploadParams, EventsBoothServicesCreateParams, EventsBoothServicesGetParams, EventsBoothServicesInvoiceReplaceParams, EventsBoothServicesInvoiceUploadParams, EventsBoothServicesListParams, EventsBoothServicesUpdateParams, EventsCopyParams, EventsCreateParams, EventsCustomFieldFilesDeleteParams, EventsCustomFieldFilesDownloadParams, EventsCustomFieldFilesListParams, EventsCustomFieldFilesUploadParams, EventsDatesListParams, EventsDatesUpdateParams, EventsGetParams, EventsGiveawaysAttachmentsListParams, EventsGiveawaysAttachmentsUploadParams, EventsGiveawaysCreateParams, EventsGiveawaysGetParams, EventsGiveawaysInvoiceReplaceParams, EventsGiveawaysInvoiceUploadParams, EventsGiveawaysListParams, EventsGiveawaysUpdateParams, EventsInformationFilesDeleteParams, EventsInformationFilesDownloadParams, EventsInformationFilesGetParams, EventsInformationFilesReplaceParams, EventsInformationFilesUploadParams, EventsListLitesParams, EventsListParams, EventsLogsListParams, EventsMiscExpensesCreditsAttachmentsListParams, EventsMiscExpensesCreditsAttachmentsUploadParams, EventsMiscExpensesCreditsCreateParams, EventsMiscExpensesCreditsGetParams, EventsMiscExpensesCreditsInvoiceReplaceParams, EventsMiscExpensesCreditsInvoiceUploadParams, EventsMiscExpensesCreditsListParams, EventsMiscExpensesCreditsUpdateParams, EventsObjectivesCreateParams, EventsObjectivesGetParams, EventsObjectivesListParams, EventsObjectivesUpdateParams, EventsPlaybookActivitiesAttachmentsListParams, EventsPlaybookActivitiesAttachmentsUploadParams, EventsPlaybookActivitiesCreateParams, EventsPlaybookActivitiesGetParams, EventsPlaybookActivitiesListParams, EventsPlaybookActivitiesUpdateParams, EventsPlaybookActivityCostsCreateParams, EventsPlaybookActivityCostsGetParams, EventsPlaybookActivityCostsInvoiceReplaceParams, EventsPlaybookActivityCostsInvoiceUploadParams, EventsPlaybookActivityCostsListParams, EventsPlaybookActivityCostsUpdateParams, EventsShipmentsAttachmentsListParams, EventsShipmentsAttachmentsUploadParams, EventsShipmentsCreateParams, EventsShipmentsGetParams, EventsShipmentsInvoiceReplaceParams, EventsShipmentsInvoiceUploadParams, EventsShipmentsListParams, EventsShipmentsUpdateParams, EventsSponsorshipsAttachmentsListParams, EventsSponsorshipsAttachmentsUploadParams, EventsSponsorshipsCreateParams, EventsSponsorshipsGetParams, EventsSponsorshipsInvoiceReplaceParams, EventsSponsorshipsInvoiceUploadParams, EventsSponsorshipsListParams, EventsSponsorshipsUpdateParams, EventsStaffAttachmentsListParams, EventsStaffAttachmentsUploadParams, EventsStaffCreateParams, EventsStaffGetParams, EventsStaffInvoiceReplaceParams, EventsStaffInvoiceUploadParams, EventsStaffListParams, EventsStaffUpdateParams, EventsTravelReservationsAttachmentsListParams, EventsTravelReservationsAttachmentsUploadParams, EventsTravelReservationsCreateParams, EventsTravelReservationsGetParams, EventsTravelReservationsInvoiceReplaceParams, EventsTravelReservationsInvoiceUploadParams, EventsTravelReservationsListParams, EventsTravelReservationsUpdateParams, EventsUpdateParams, FinancialsAnnualBudgetsListParams, FinancialsAnnualBudgetsUpdateParams, FinancialsCostCenterBreakdownListParams, FinancialsEventCostsListParams, FinancialsMiscAnnualExpenseCostsListParams, FinancialsMiscAnnualExpensesCreateParams, FinancialsMiscAnnualExpensesGetParams, FinancialsMiscAnnualExpensesListParams, FinancialsMiscAnnualExpensesUpdateParams, ReferencesAssetCustomFieldsParams, ReferencesEventCustomFieldsParams, ReferencesUsersAndResourcesParams, RelatedItemsCreateParams, RelatedItemsListParams, SearchParams, TasksAttachmentsListParams, TasksAttachmentsUploadParams, TasksCommentsCreateParams, TasksCommentsGetParams, TasksCommentsListParams, TasksCommentsUpdateParams, TasksCreateParams, TasksGetParams, TasksHistoryListParams, TasksImportFromEventParams, TasksListLitesParams, TasksListParams, TasksSectionsCreateParams, TasksSectionsDeleteParams, TasksSectionsGetParams, TasksSectionsListParams, TasksSectionsUpdateParams, TasksUpdateParams, WorkspaceSettingsGetParams, WorkspaceSettingsLogsListParams, WorkspaceSettingsUpdateParams, WorkspaceSettingsUsersInvitationsCreateParams, WorkspaceSettingsUsersInvitationsDeleteParams, WorkspaceSettingsUsersInvitationsGetParams, WorkspaceSettingsUsersInvitationsListParams, WorkspaceSettingsUsersInvitationsResendParams, WorkspaceSettingsUsersInvolvementsListParams, WorkspaceSettingsUsersListParams, WorkspaceSettingsUsersLogsListParams } from "./params.js";
import type { AnnualBudget, AnnualExpense, Asset, AssetAvailability, AssetCustomFieldDefinition, AssetImageGalleryWithRecordRevision, AssetImageInfo, AssetLite, AssetReservationCancellationOptionsResponse, AssetReservationDetails, AssetReservationLogisticalRecord, BoothService, BoothServiceTypeDefinition, Cost, CostCenter, CostCenterReportRow, CustomFieldFileAttachment, Event, EventAttendeeRoleDefinition, EventCollectionAttachment, EventCopyResult, EventCost, EventCostType, EventDateGroup, EventLite, EventMiscExpenseCredit, EventParticipationType, EventTabDefinition, Giveaway, IdValuePair, InformationDocument, InventoryAdjustmentDetails, MiscAnnualExpenseCost, ObjectiveEntry, ObjectiveTypeDefinition, PaymentStatusReference, PermissionOrContentRestriction, PlaybookActivity, PlaybookActivityCost, PlaybookActivityTypeDefinition, RelatedItemLink, RelatedItemLinkDetail, RelatedItemTypeDefinition, RelatedItemsLinkResult, RelatedItemsUnlinkResult, ScopedAttachment, ScopedInvoiceAttachment, SearchResult, Shipment, ShipmentCarrierDefinition, ShipmentComponentTypeDefinition, Sponsorship, StaffEntry, StatusResponse, StorageCollateralTransaction, StorageLocationDetails, Task, TaskComment, TaskImportResult, TaskLite, TaskSectionDetail, TravelReservation, TravelReservationTypeDefinition, User, WorkspaceCustomEventFieldSetting, WorkspaceInfo, WorkspaceInvitation, WorkspaceInvitationCreated, WorkspaceInvitationInfo, WorkspaceLog, WorkspaceMember, WorkspaceMemberInfo, WorkspaceMemberInvolvement, WorkspaceSettings } from "./types.js";

export class EventsBoothServicesInvoiceResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Download Booth Service Invoice Attachment.
   * @param boothServiceId The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-invoice_attachment-download
   */
  download(boothServiceId: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/booth_services/invoice_attachment/download", { retry: "safe", query: { "booth_service_id": boothServiceId }, binary: true, options });
  }

  /**
   * Add Booth Service Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#post-v1-events-booth_services-invoice_attachment
   */
  upload(params: EventsBoothServicesInvoiceUploadParams, options?: CreateOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("POST", "/v1/events/booth_services/invoice_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace Booth Service Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#patch-v1-events-booth_services-invoice_attachment
   */
  replace(params: EventsBoothServicesInvoiceReplaceParams, options?: RequestOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("PATCH", "/v1/events/booth_services/invoice_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove Booth Service Invoice Attachment.
   * @param boothServiceId The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#delete-v1-events-booth_services-invoice_attachment
   */
  delete(boothServiceId: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/booth_services/invoice_attachment", { retry: "safe", query: { "booth_service_id": boothServiceId }, options });
  }
}

export class EventsBoothServicesAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Booth Service General File Attachments.
   * @param boothServiceId The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-attachments
   */
  list(boothServiceId: number, params: EventsBoothServicesAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/booth_services/attachments", { retry: "safe", query: { "booth_service_id": boothServiceId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Booth Service General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-attachments
   */
  listAll(boothServiceId: number, params: Omit<EventsBoothServicesAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(boothServiceId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add Booth Service General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#post-v1-events-booth_services-attachments
   */
  upload(params: EventsBoothServicesAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/events/booth_services/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a Booth Service General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#delete-v1-events-booth_services-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/booth_services/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download a Booth Service General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/booth_services/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class EventsStaffInvoiceResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Download Attendee / Registration Invoice Attachment.
   * @param staffEntryId The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-invoice_attachment-download
   */
  download(staffEntryId: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/staff/invoice_attachment/download", { retry: "safe", query: { "staff_entry_id": staffEntryId }, binary: true, options });
  }

  /**
   * Add Attendee / Registration Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#post-v1-events-staff-invoice_attachment
   */
  upload(params: EventsStaffInvoiceUploadParams, options?: CreateOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("POST", "/v1/events/staff/invoice_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace Attendee / Registration Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#patch-v1-events-staff-invoice_attachment
   */
  replace(params: EventsStaffInvoiceReplaceParams, options?: RequestOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("PATCH", "/v1/events/staff/invoice_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove Attendee / Registration Invoice Attachment.
   * @param staffEntryId The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#delete-v1-events-staff-invoice_attachment
   */
  delete(staffEntryId: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/staff/invoice_attachment", { retry: "safe", query: { "staff_entry_id": staffEntryId }, options });
  }
}

export class EventsStaffAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Attendee / Registration General File Attachments.
   * @param staffEntryId The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-attachments
   */
  list(staffEntryId: number, params: EventsStaffAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/staff/attachments", { retry: "safe", query: { "staff_entry_id": staffEntryId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Attendee / Registration General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-attachments
   */
  listAll(staffEntryId: number, params: Omit<EventsStaffAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(staffEntryId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add Attendee / Registration General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#post-v1-events-staff-attachments
   */
  upload(params: EventsStaffAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/events/staff/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove an Attendee / Registration General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#delete-v1-events-staff-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/staff/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download an Attendee / Registration General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/staff/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class EventsTravelReservationsInvoiceResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Download Travel Reservation Invoice Attachment.
   * @param travelReservationId The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-invoice_attachment-download
   */
  download(travelReservationId: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/travel_reservations/invoice_attachment/download", { retry: "safe", query: { "travel_reservation_id": travelReservationId }, binary: true, options });
  }

  /**
   * Add Travel Reservation Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#post-v1-events-travel_reservations-invoice_attachment
   */
  upload(params: EventsTravelReservationsInvoiceUploadParams, options?: CreateOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("POST", "/v1/events/travel_reservations/invoice_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace Travel Reservation Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#patch-v1-events-travel_reservations-invoice_attachment
   */
  replace(params: EventsTravelReservationsInvoiceReplaceParams, options?: RequestOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("PATCH", "/v1/events/travel_reservations/invoice_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove Travel Reservation Invoice Attachment.
   * @param travelReservationId The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#delete-v1-events-travel_reservations-invoice_attachment
   */
  delete(travelReservationId: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/travel_reservations/invoice_attachment", { retry: "safe", query: { "travel_reservation_id": travelReservationId }, options });
  }
}

export class EventsTravelReservationsAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Travel Reservation General File Attachments.
   * @param travelReservationId The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-attachments
   */
  list(travelReservationId: number, params: EventsTravelReservationsAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/travel_reservations/attachments", { retry: "safe", query: { "travel_reservation_id": travelReservationId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Travel Reservation General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-attachments
   */
  listAll(travelReservationId: number, params: Omit<EventsTravelReservationsAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(travelReservationId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add Travel Reservation General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#post-v1-events-travel_reservations-attachments
   */
  upload(params: EventsTravelReservationsAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/events/travel_reservations/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a Travel Reservation General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#delete-v1-events-travel_reservations-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/travel_reservations/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download a Travel Reservation General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/travel_reservations/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class EventsGiveawaysInvoiceResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Download Giveaway Invoice Attachment.
   * @param giveawayId The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-invoice_attachment-download
   */
  download(giveawayId: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/giveaways/invoice_attachment/download", { retry: "safe", query: { "giveaway_id": giveawayId }, binary: true, options });
  }

  /**
   * Add Giveaway Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#post-v1-events-giveaways-invoice_attachment
   */
  upload(params: EventsGiveawaysInvoiceUploadParams, options?: CreateOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("POST", "/v1/events/giveaways/invoice_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace Giveaway Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#patch-v1-events-giveaways-invoice_attachment
   */
  replace(params: EventsGiveawaysInvoiceReplaceParams, options?: RequestOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("PATCH", "/v1/events/giveaways/invoice_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove Giveaway Invoice Attachment.
   * @param giveawayId The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#delete-v1-events-giveaways-invoice_attachment
   */
  delete(giveawayId: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/giveaways/invoice_attachment", { retry: "safe", query: { "giveaway_id": giveawayId }, options });
  }
}

export class EventsGiveawaysAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Giveaway General File Attachments.
   * @param giveawayId The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-attachments
   */
  list(giveawayId: number, params: EventsGiveawaysAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/giveaways/attachments", { retry: "safe", query: { "giveaway_id": giveawayId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Giveaway General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-attachments
   */
  listAll(giveawayId: number, params: Omit<EventsGiveawaysAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(giveawayId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add Giveaway General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#post-v1-events-giveaways-attachments
   */
  upload(params: EventsGiveawaysAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/events/giveaways/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a Giveaway General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#delete-v1-events-giveaways-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/giveaways/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download a Giveaway General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/giveaways/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class EventsShipmentsInvoiceResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Download Shipment Invoice Attachment.
   * @param shipmentId The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-invoice_attachment-download
   */
  download(shipmentId: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/shipments/invoice_attachment/download", { retry: "safe", query: { "shipment_id": shipmentId }, binary: true, options });
  }

  /**
   * Add Shipment Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#post-v1-events-shipments-invoice_attachment
   */
  upload(params: EventsShipmentsInvoiceUploadParams, options?: CreateOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("POST", "/v1/events/shipments/invoice_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace Shipment Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#patch-v1-events-shipments-invoice_attachment
   */
  replace(params: EventsShipmentsInvoiceReplaceParams, options?: RequestOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("PATCH", "/v1/events/shipments/invoice_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove Shipment Invoice Attachment.
   * @param shipmentId The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#delete-v1-events-shipments-invoice_attachment
   */
  delete(shipmentId: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/shipments/invoice_attachment", { retry: "safe", query: { "shipment_id": shipmentId }, options });
  }
}

export class EventsShipmentsAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Shipment General File Attachments.
   * @param shipmentId The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-attachments
   */
  list(shipmentId: number, params: EventsShipmentsAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/shipments/attachments", { retry: "safe", query: { "shipment_id": shipmentId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Shipment General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-attachments
   */
  listAll(shipmentId: number, params: Omit<EventsShipmentsAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(shipmentId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add Shipment General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#post-v1-events-shipments-attachments
   */
  upload(params: EventsShipmentsAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/events/shipments/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a Shipment General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#delete-v1-events-shipments-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/shipments/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download a Shipment General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/shipments/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class EventsSponsorshipsInvoiceResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Download Sponsorship Invoice Attachment.
   * @param sponsorshipId The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-invoice_attachment-download
   */
  download(sponsorshipId: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/sponsorships/invoice_attachment/download", { retry: "safe", query: { "sponsorship_id": sponsorshipId }, binary: true, options });
  }

  /**
   * Add Sponsorship Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#post-v1-events-sponsorships-invoice_attachment
   */
  upload(params: EventsSponsorshipsInvoiceUploadParams, options?: CreateOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("POST", "/v1/events/sponsorships/invoice_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace Sponsorship Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#patch-v1-events-sponsorships-invoice_attachment
   */
  replace(params: EventsSponsorshipsInvoiceReplaceParams, options?: RequestOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("PATCH", "/v1/events/sponsorships/invoice_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove Sponsorship Invoice Attachment.
   * @param sponsorshipId The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#delete-v1-events-sponsorships-invoice_attachment
   */
  delete(sponsorshipId: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/sponsorships/invoice_attachment", { retry: "safe", query: { "sponsorship_id": sponsorshipId }, options });
  }
}

export class EventsSponsorshipsAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Sponsorship General File Attachments.
   * @param sponsorshipId The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-attachments
   */
  list(sponsorshipId: number, params: EventsSponsorshipsAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/sponsorships/attachments", { retry: "safe", query: { "sponsorship_id": sponsorshipId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Sponsorship General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-attachments
   */
  listAll(sponsorshipId: number, params: Omit<EventsSponsorshipsAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(sponsorshipId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add Sponsorship General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#post-v1-events-sponsorships-attachments
   */
  upload(params: EventsSponsorshipsAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/events/sponsorships/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a Sponsorship General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#delete-v1-events-sponsorships-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/sponsorships/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download a Sponsorship General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/sponsorships/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class EventsPlaybookActivitiesAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Playbook Activity General File Attachments.
   * @param playbookActivityId The ID of the Playbook activity, from Retrieve Playbook Activities (GET /v1/events/playbook_activities) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-attachments
   */
  list(playbookActivityId: number, params: EventsPlaybookActivitiesAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/playbook_activities/attachments", { retry: "safe", query: { "playbook_activity_id": playbookActivityId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Playbook Activity General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-attachments
   */
  listAll(playbookActivityId: number, params: Omit<EventsPlaybookActivitiesAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(playbookActivityId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add Playbook Activity General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activities-attachments
   */
  upload(params: EventsPlaybookActivitiesAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/events/playbook_activities/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a Playbook Activity General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activities-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/playbook_activities/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download a Playbook Activity General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/playbook_activities/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class EventsPlaybookActivityCostsInvoiceResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Download Playbook Cost Invoice Attachment.
   * @param playbookActivityCostId The ID of the Playbook cost entry.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs-invoice_attachment-download
   */
  download(playbookActivityCostId: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/playbook_activity_costs/invoice_attachment/download", { retry: "safe", query: { "playbook_activity_cost_id": playbookActivityCostId }, binary: true, options });
  }

  /**
   * Add Playbook Cost Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activity_costs-invoice_attachment
   */
  upload(params: EventsPlaybookActivityCostsInvoiceUploadParams, options?: CreateOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("POST", "/v1/events/playbook_activity_costs/invoice_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace Playbook Cost Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#patch-v1-events-playbook_activity_costs-invoice_attachment
   */
  replace(params: EventsPlaybookActivityCostsInvoiceReplaceParams, options?: RequestOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("PATCH", "/v1/events/playbook_activity_costs/invoice_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove Playbook Cost Invoice Attachment.
   * @param playbookActivityCostId The ID of the Playbook cost entry.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activity_costs-invoice_attachment
   */
  delete(playbookActivityCostId: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/playbook_activity_costs/invoice_attachment", { retry: "safe", query: { "playbook_activity_cost_id": playbookActivityCostId }, options });
  }
}

export class EventsMiscExpensesCreditsInvoiceResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Download Misc. Expense / Credit Invoice Attachment.
   * @param miscExpenseCreditId The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-invoice_attachment-download
   */
  download(miscExpenseCreditId: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/misc_expenses_credits/invoice_attachment/download", { retry: "safe", query: { "misc_expense_credit_id": miscExpenseCreditId }, binary: true, options });
  }

  /**
   * Add Misc. Expense / Credit Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-invoice_attachment
   */
  upload(params: EventsMiscExpensesCreditsInvoiceUploadParams, options?: CreateOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("POST", "/v1/events/misc_expenses_credits/invoice_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace Misc. Expense / Credit Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=100#patch-v1-events-misc_expenses_credits-invoice_attachment
   */
  replace(params: EventsMiscExpensesCreditsInvoiceReplaceParams, options?: RequestOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("PATCH", "/v1/events/misc_expenses_credits/invoice_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove Misc. Expense / Credit Invoice Attachment.
   * @param miscExpenseCreditId The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits-invoice_attachment
   */
  delete(miscExpenseCreditId: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/misc_expenses_credits/invoice_attachment", { retry: "safe", query: { "misc_expense_credit_id": miscExpenseCreditId }, options });
  }
}

export class EventsMiscExpensesCreditsAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Misc. Expense / Credit General File Attachments.
   * @param miscExpenseCreditId The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses & Credits (GET /v1/events/misc_expenses_credits) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments
   */
  list(miscExpenseCreditId: number, params: EventsMiscExpensesCreditsAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/misc_expenses_credits/attachments", { retry: "safe", query: { "misc_expense_credit_id": miscExpenseCreditId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Misc. Expense / Credit General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments
   */
  listAll(miscExpenseCreditId: number, params: Omit<EventsMiscExpensesCreditsAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(miscExpenseCreditId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add Misc. Expense / Credit General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-attachments
   */
  upload(params: EventsMiscExpensesCreditsAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/events/misc_expenses_credits/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a Misc. Expense / Credit General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/misc_expenses_credits/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download a Misc. Expense / Credit General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/misc_expenses_credits/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class AssetsStorageLocationsCapitalAssetsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Capital Assets at a Storage Location.
   * @param storageLocationId The ID of the Storage Location you want to read.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
   */
  list(storageLocationId: number, params: AssetsStorageLocationsCapitalAssetsListParams = {}, options?: RequestOptions): Promise<Page<Asset>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/storage_locations/capital_assets", { retry: "safe", query: { "storage_location_id": storageLocationId, ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Capital Assets at a Storage Location. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
   */
  listAll(storageLocationId: number, params: Omit<AssetsStorageLocationsCapitalAssetsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<Asset, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(storageLocationId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Retrieve Capital Assets at a Storage Location (shorter records).
   * @param storageLocationId The ID of the Storage Location you want to read.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
   */
  listLites(storageLocationId: number, params: AssetsStorageLocationsCapitalAssetsListLitesParams = {}, options?: RequestOptions): Promise<Page<AssetLite>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/storage_locations/capital_assets", { retry: "safe", query: { "storage_location_id": storageLocationId, ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "$return_asset_lites": true }, options });
  }

  /**
   * Retrieve Capital Assets at a Storage Location (shorter records). Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-capital_assets
   */
  listAllLites(storageLocationId: number, params: Omit<AssetsStorageLocationsCapitalAssetsListLitesParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<AssetLite, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.listLites(storageLocationId, { ...filters, limit: pageSize, offset }, options));
  }
}

export class AssetsStorageLocationsCollateralTransactionsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Collateral Transactions at a Storage Location.
   * @param storageLocationId The ID of the Storage Location you want to read.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions
   */
  list(storageLocationId: number, params: AssetsStorageLocationsCollateralTransactionsListParams = {}, options?: RequestOptions): Promise<Page<StorageCollateralTransaction>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/storage_locations/collateral_transactions", { retry: "safe", query: { "storage_location_id": storageLocationId, ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Collateral Transactions at a Storage Location. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions
   */
  listAll(storageLocationId: number, params: Omit<AssetsStorageLocationsCollateralTransactionsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<StorageCollateralTransaction, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(storageLocationId, { ...filters, limit: pageSize, offset }, options));
  }
}

export class AssetsStorageLocationsLogsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Storage Location's Logs.
   * @param storageLocationId The ID of the Storage Location whose history you want to read.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-logs
   */
  list(storageLocationId: number, params: AssetsStorageLocationsLogsListParams = {}, options?: RequestOptions): Promise<Page<WorkspaceLog>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/storage_locations/logs", { retry: "safe", query: { "storage_location_id": storageLocationId, ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve a Storage Location's Logs. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-logs
   */
  listAll(storageLocationId: number, params: Omit<AssetsStorageLocationsLogsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<WorkspaceLog, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(storageLocationId, { ...filters, limit: pageSize, offset }, options));
  }
}

export class AssetsReservationsAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Asset Reservation General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-attachments
   */
  list(params: AssetsReservationsAttachmentsListParams, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/reservations/attachments", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Asset Reservation General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-attachments
   */
  listAll(params: Omit<AssetsReservationsAttachmentsListParams, "limit" | "offset"> & { pageSize?: number }, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset } as AssetsReservationsAttachmentsListParams, options));
  }

  /**
   * Add Asset Reservation General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#post-v1-assets-reservations-attachments
   */
  upload(params: AssetsReservationsAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/assets/reservations/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove an Asset Reservation General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#delete-v1-assets-reservations-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/assets/reservations/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download an Asset Reservation General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/assets/reservations/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class AssetsReservationsLogisticalRecordsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Single Reservation Logistical Record by ID.
   * @param id The ID of the Logistical Record you want to retrieve. It must belong to this reservation.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#get-v1-assets-reservation_logistical_records-info
   */
  get(id: number, options?: RequestOptions): Promise<AssetReservationLogisticalRecord> {
    return this.transport.request("GET", "/v1/assets/reservation_logistical_records/info", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Retrieve Reservation Logistical Records.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#get-v1-assets-reservation_logistical_records
   */
  list(params: AssetsReservationsLogisticalRecordsListParams, options?: RequestOptions): Promise<Page<AssetReservationLogisticalRecord>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/reservation_logistical_records", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Reservation Logistical Records. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#get-v1-assets-reservation_logistical_records
   */
  listAll(params: Omit<AssetsReservationsLogisticalRecordsListParams, "limit" | "offset"> & { pageSize?: number }, options?: RequestOptions): AsyncGenerator<AssetReservationLogisticalRecord, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset } as AssetsReservationsLogisticalRecordsListParams, options));
  }

  /**
   * Add a Reservation Logistical Record.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#post-v1-assets-reservation_logistical_records
   */
  create(params: AssetsReservationsLogisticalRecordsCreateParams, options?: CreateOptions): Promise<AssetReservationLogisticalRecord> {
    return this.transport.request("POST", "/v1/assets/reservation_logistical_records", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Reservation Logistical Record.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#patch-v1-assets-reservation_logistical_records
   */
  update(params: AssetsReservationsLogisticalRecordsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/assets/reservation_logistical_records", { retry: "safe", body: params, options });
  }

  /**
   * Delete a Reservation Logistical Record.
   * @param id The ID of the Logistical Record.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=logistical-records#delete-v1-assets-reservation_logistical_records
   */
  delete(id: number, params: AssetsReservationsLogisticalRecordsDeleteParams = {}, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/assets/reservation_logistical_records", { retry: "safe", query: { "id": id, ...params }, options });
  }
}

export class WorkspaceSettingsUsersInvolvementsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a User's Event Involvements.
   * @param userId The user id of the active user or Resource in this workspace. Use the value from /v1/workspace_settings/users and treat it as text.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-involvements
   */
  list(userId: string, params: WorkspaceSettingsUsersInvolvementsListParams = {}, options?: RequestOptions): Promise<Page<WorkspaceMemberInvolvement>> {
    const { limit, offset, result_sort, ...filters } = params;
    return this.transport.request("GET", "/v1/workspace_settings/users/involvements", { retry: "safe", query: { "user_id": userId, ...filters, "$limit": limit, "$offset": offset, "$result_sort": result_sort }, options });
  }

  /**
   * Retrieve a User's Event Involvements. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-involvements
   */
  listAll(userId: string, params: Omit<WorkspaceSettingsUsersInvolvementsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<WorkspaceMemberInvolvement, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(userId, { ...filters, limit: pageSize, offset }, options));
  }
}

export class WorkspaceSettingsUsersLogsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a User's Workspace Logs.
   * @param userId The user id of the active workspace member whose authored entries you would like to retrieve. Treat it as text. Non-login Resources do not author this activity.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-logs
   */
  list(userId: string, params: WorkspaceSettingsUsersLogsListParams = {}, options?: RequestOptions): Promise<Page<WorkspaceLog>> {
    const { limit, offset, result_sort, ...filters } = params;
    return this.transport.request("GET", "/v1/workspace_settings/users/logs", { retry: "safe", query: { "user_id": userId, ...filters, "$limit": limit, "$offset": offset, "$result_sort": result_sort }, options });
  }

  /**
   * Retrieve a User's Workspace Logs. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-logs
   */
  listAll(userId: string, params: Omit<WorkspaceSettingsUsersLogsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<WorkspaceLog, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(userId, { ...filters, limit: pageSize, offset }, options));
  }
}

export class WorkspaceSettingsUsersInvitationsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Single Open Workspace Invitation by ID.
   * @param id The invitation ID from the open invitation list, Info response or creation receipt.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#get-v1-workspace_settings-users-invitations-info
   */
  get(id: number, params: WorkspaceSettingsUsersInvitationsGetParams = {}, options?: RequestOptions): Promise<WorkspaceInvitationInfo> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/workspace_settings/users/invitations/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Open Workspace Invitations.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#get-v1-workspace_settings-users-invitations
   */
  list(params: WorkspaceSettingsUsersInvitationsListParams = {}, options?: RequestOptions): Promise<Page<WorkspaceInvitation>> {
    const { limit, offset, result_sort, ...filters } = params;
    return this.transport.request("GET", "/v1/workspace_settings/users/invitations", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset, "$result_sort": result_sort }, options });
  }

  /**
   * Retrieve Open Workspace Invitations. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#get-v1-workspace_settings-users-invitations
   */
  listAll(params: Omit<WorkspaceSettingsUsersInvitationsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<WorkspaceInvitation, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Invite a User to Your Workspace.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#post-v1-workspace_settings-users-invitations
   */
  create(params: WorkspaceSettingsUsersInvitationsCreateParams, options?: CreateOptions): Promise<WorkspaceInvitationCreated> {
    return this.transport.request("POST", "/v1/workspace_settings/users/invitations", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Revoke a Pending Workspace Invitation.
   * @param id The invitation ID from the open invitation list, Info response or creation receipt.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#delete-v1-workspace_settings-users-invitations
   */
  delete(id: number, params: WorkspaceSettingsUsersInvitationsDeleteParams = {}, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/workspace_settings/users/invitations", { retry: "safe", query: { "id": id, ...params }, options });
  }

  /**
   * Re-send a Workspace Invitation.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=user-invitations#post-v1-workspace_settings-users-invitations-resend
   */
  resend(params: WorkspaceSettingsUsersInvitationsResendParams, options?: RequestOptions): Promise<WorkspaceInvitationInfo> {
    return this.transport.request("POST", "/v1/workspace_settings/users/invitations/resend", { retry: "not_safe", body: params, options });
  }
}

export class EventsDatesResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Event Dates and Hours.
   * @param eventId The ID of the Event whose dates you want to retrieve.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates
   */
  list(eventId: number, params: EventsDatesListParams = {}, options?: RequestOptions): Promise<Page<EventDateGroup>> {
    const { limit, offset, include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/dates", { retry: "safe", query: { "event_id": eventId, ...filters, "$limit": limit, "$offset": offset, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Event Dates and Hours. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates
   */
  listAll(eventId: number, params: Omit<EventsDatesListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<EventDateGroup, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(eventId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Update Event Dates and Hours.
   * @see https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-dates
   */
  update(params: EventsDatesUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/dates", { retry: "safe", body: params, options });
  }
}

export class EventsBinderResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Export an Event Binder.
   * @param eventId The ID of the Event whose Binder you want to download.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-binder-export
   */
  export(eventId: number, params: EventsBinderExportParams = {}, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/binder/export", { retry: "safe", query: { "event_id": eventId, ...params }, binary: true, options });
  }
}

export class EventsAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve General File Attachments for an Event.
   * @param eventId The id of the event whose files you would like to retrieve or add to. The Event must belong to your workspace.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments
   */
  list(eventId: number, params: EventsAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<EventCollectionAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/attachments", { retry: "safe", query: { "event_id": eventId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve General File Attachments for an Event. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments
   */
  listAll(eventId: number, params: Omit<EventsAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<EventCollectionAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(eventId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a General File Attachment to an Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-attachments
   */
  upload(params: EventsAttachmentsUploadParams, options?: CreateOptions): Promise<Page<EventCollectionAttachment>> {
    return this.transport.request("POST", "/v1/events/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a General File Attachment From an Event.
   * @param id The id of the file, from an Event's Attachments tab list. The API finds the Event it belongs to. A file from another file field is not accepted.
   * @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download an Event's General File Attachment.
   * @param id The id of the file, from an Event's Attachments tab list. The API finds the Event it belongs to. A file from another file field is not accepted.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class EventsCustomFieldFilesResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Custom File Attachments for an Event.
   * @param eventId The ID of the Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment
   */
  list(eventId: number, params: EventsCustomFieldFilesListParams = {}, options?: RequestOptions): Promise<Page<CustomFieldFileAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/custom_fields/file_attachment", { retry: "safe", query: { "event_id": eventId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Custom File Attachments for an Event. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment
   */
  listAll(eventId: number, params: Omit<EventsCustomFieldFilesListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<CustomFieldFileAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(eventId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Custom File Attachment to an Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-custom_fields-file_attachment
   */
  upload(params: EventsCustomFieldFilesUploadParams, options?: CreateOptions): Promise<CustomFieldFileAttachment> {
    return this.transport.request("POST", "/v1/events/custom_fields/file_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a Custom File Attachment From an Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-custom_fields-file_attachment
   */
  delete(params: EventsCustomFieldFilesDeleteParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/custom_fields/file_attachment", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Download a Custom File Attachment of an Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment-download
   */
  download(params: EventsCustomFieldFilesDownloadParams, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/custom_fields/file_attachment/download", { retry: "safe", query: { ...params }, binary: true, options });
  }
}

export class EventsInformationFilesResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-information-file_attachment
   */
  get(params: EventsInformationFilesGetParams, options?: RequestOptions): Promise<InformationDocument> {
    return this.transport.request("GET", "/v1/events/information/file_attachment", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Add an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-information-file_attachment
   */
  upload(params: EventsInformationFilesUploadParams, options?: CreateOptions): Promise<InformationDocument> {
    return this.transport.request("POST", "/v1/events/information/file_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-information-file_attachment
   */
  replace(params: EventsInformationFilesReplaceParams, options?: RequestOptions): Promise<InformationDocument> {
    return this.transport.request("PATCH", "/v1/events/information/file_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-information-file_attachment
   */
  delete(params: EventsInformationFilesDeleteParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/information/file_attachment", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Download an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-information-file_attachment-download
   */
  download(params: EventsInformationFilesDownloadParams, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/information/file_attachment/download", { retry: "safe", query: { ...params }, binary: true, options });
  }
}

export class EventsBoothInvoiceResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Download Booth Reservation Invoice Attachment.
   * @param eventId The ID of the Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-booth-invoice_attachment-download
   */
  download(eventId: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/events/booth/invoice_attachment/download", { retry: "safe", query: { "event_id": eventId }, binary: true, options });
  }

  /**
   * Add Booth Reservation Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-booth-invoice_attachment
   */
  upload(params: EventsBoothInvoiceUploadParams, options?: CreateOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("POST", "/v1/events/booth/invoice_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace Booth Reservation Invoice Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-booth-invoice_attachment
   */
  replace(params: EventsBoothInvoiceReplaceParams, options?: RequestOptions): Promise<ScopedInvoiceAttachment> {
    return this.transport.request("PATCH", "/v1/events/booth/invoice_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove Booth Reservation Invoice Attachment.
   * @param eventId The ID of the Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-booth-invoice_attachment
   */
  delete(eventId: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/booth/invoice_attachment", { retry: "safe", query: { "event_id": eventId }, options });
  }
}

export class EventsBoothServicesResource {
  readonly invoice: EventsBoothServicesInvoiceResource;
  readonly attachments: EventsBoothServicesAttachmentsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.invoice = new EventsBoothServicesInvoiceResource(transport);
    this.attachments = new EventsBoothServicesAttachmentsResource(transport);
  }

  /**
   * Retrieve a Single Booth Service by ID.
   * @param id The ID of the Booth Service.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services-info
   */
  get(id: number, params: EventsBoothServicesGetParams = {}, options?: RequestOptions): Promise<BoothService> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/booth_services/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Booth Services.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services
   */
  list(params: EventsBoothServicesListParams = {}, options?: RequestOptions): Promise<Page<BoothService>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/booth_services", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Booth Services. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#get-v1-events-booth_services
   */
  listAll(params: Omit<EventsBoothServicesListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<BoothService, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Booth Service.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#post-v1-events-booth_services
   */
  create(params: EventsBoothServicesCreateParams, options?: CreateOptions): Promise<BoothService> {
    return this.transport.request("POST", "/v1/events/booth_services", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Booth Service.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#patch-v1-events-booth_services
   */
  update(params: EventsBoothServicesUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/booth_services", { retry: "safe", body: params, options });
  }

  /**
   * Delete a Booth Service.
   * @param id The ID of the Booth Service.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=booth-services#delete-v1-events-booth_services
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/booth_services", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsStaffResource {
  readonly invoice: EventsStaffInvoiceResource;
  readonly attachments: EventsStaffAttachmentsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.invoice = new EventsStaffInvoiceResource(transport);
    this.attachments = new EventsStaffAttachmentsResource(transport);
  }

  /**
   * Retrieve a Single Attendee / Registration by ID.
   * @param id The ID of the attendee / registration record.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff-info
   */
  get(id: number, params: EventsStaffGetParams = {}, options?: RequestOptions): Promise<StaffEntry> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/staff/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Attendees / Registrations.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff
   */
  list(params: EventsStaffListParams = {}, options?: RequestOptions): Promise<Page<StaffEntry>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/staff", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Attendees / Registrations. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#get-v1-events-staff
   */
  listAll(params: Omit<EventsStaffListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<StaffEntry, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add an Attendee / Registration.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#post-v1-events-staff
   */
  create(params: EventsStaffCreateParams, options?: CreateOptions): Promise<StaffEntry> {
    return this.transport.request("POST", "/v1/events/staff", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update an Attendee / Registration.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#patch-v1-events-staff
   */
  update(params: EventsStaffUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/staff", { retry: "not_safe", body: params, options });
  }

  /**
   * Delete an Attendee / Registration.
   * @param id The ID of the attendee / registration record.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=staff#delete-v1-events-staff
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/staff", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsTravelReservationsResource {
  readonly invoice: EventsTravelReservationsInvoiceResource;
  readonly attachments: EventsTravelReservationsAttachmentsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.invoice = new EventsTravelReservationsInvoiceResource(transport);
    this.attachments = new EventsTravelReservationsAttachmentsResource(transport);
  }

  /**
   * Retrieve a Single Travel Reservation by ID.
   * @param id The ID of the Travel Reservation.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations-info
   */
  get(id: number, params: EventsTravelReservationsGetParams = {}, options?: RequestOptions): Promise<TravelReservation> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/travel_reservations/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Travel Reservations.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations
   */
  list(params: EventsTravelReservationsListParams = {}, options?: RequestOptions): Promise<Page<TravelReservation>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/travel_reservations", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Travel Reservations. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#get-v1-events-travel_reservations
   */
  listAll(params: Omit<EventsTravelReservationsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<TravelReservation, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Travel Reservation.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#post-v1-events-travel_reservations
   */
  create(params: EventsTravelReservationsCreateParams, options?: CreateOptions): Promise<TravelReservation> {
    return this.transport.request("POST", "/v1/events/travel_reservations", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Travel Reservation.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#patch-v1-events-travel_reservations
   */
  update(params: EventsTravelReservationsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/travel_reservations", { retry: "not_safe", body: params, options });
  }

  /**
   * Delete a Travel Reservation.
   * @param id The ID of the Travel Reservation.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=travel-reservations#delete-v1-events-travel_reservations
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/travel_reservations", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsGiveawaysResource {
  readonly invoice: EventsGiveawaysInvoiceResource;
  readonly attachments: EventsGiveawaysAttachmentsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.invoice = new EventsGiveawaysInvoiceResource(transport);
    this.attachments = new EventsGiveawaysAttachmentsResource(transport);
  }

  /**
   * Retrieve a Single Giveaway by ID.
   * @param id The ID of the Giveaway.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways-info
   */
  get(id: number, params: EventsGiveawaysGetParams = {}, options?: RequestOptions): Promise<Giveaway> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/giveaways/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Giveaways.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways
   */
  list(params: EventsGiveawaysListParams = {}, options?: RequestOptions): Promise<Page<Giveaway>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/giveaways", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Giveaways. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#get-v1-events-giveaways
   */
  listAll(params: Omit<EventsGiveawaysListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<Giveaway, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Giveaway.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#post-v1-events-giveaways
   */
  create(params: EventsGiveawaysCreateParams, options?: CreateOptions): Promise<Giveaway> {
    return this.transport.request("POST", "/v1/events/giveaways", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Giveaway.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#patch-v1-events-giveaways
   */
  update(params: EventsGiveawaysUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/giveaways", { retry: "safe", body: params, options });
  }

  /**
   * Delete a Giveaway.
   * @param id The ID of the Giveaway.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=giveaways#delete-v1-events-giveaways
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/giveaways", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsShipmentsResource {
  readonly invoice: EventsShipmentsInvoiceResource;
  readonly attachments: EventsShipmentsAttachmentsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.invoice = new EventsShipmentsInvoiceResource(transport);
    this.attachments = new EventsShipmentsAttachmentsResource(transport);
  }

  /**
   * Retrieve a Single Shipment by ID.
   * @param id The ID of the Shipment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments-info
   */
  get(id: number, params: EventsShipmentsGetParams = {}, options?: RequestOptions): Promise<Shipment> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/shipments/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Shipments.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments
   */
  list(params: EventsShipmentsListParams = {}, options?: RequestOptions): Promise<Page<Shipment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/shipments", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Shipments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#get-v1-events-shipments
   */
  listAll(params: Omit<EventsShipmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<Shipment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Shipment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#post-v1-events-shipments
   */
  create(params: EventsShipmentsCreateParams, options?: CreateOptions): Promise<Shipment> {
    return this.transport.request("POST", "/v1/events/shipments", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Shipment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#patch-v1-events-shipments
   */
  update(params: EventsShipmentsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/shipments", { retry: "safe", body: params, options });
  }

  /**
   * Delete a Shipment.
   * @param id The ID of the Shipment.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=shipments#delete-v1-events-shipments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/shipments", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsSponsorshipsResource {
  readonly invoice: EventsSponsorshipsInvoiceResource;
  readonly attachments: EventsSponsorshipsAttachmentsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.invoice = new EventsSponsorshipsInvoiceResource(transport);
    this.attachments = new EventsSponsorshipsAttachmentsResource(transport);
  }

  /**
   * Retrieve a Single Sponsorship by ID.
   * @param id The ID of the Sponsorship. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response; you don't send the Event ID.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships-info
   */
  get(id: number, params: EventsSponsorshipsGetParams = {}, options?: RequestOptions): Promise<Sponsorship> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/sponsorships/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Sponsorships.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships
   */
  list(params: EventsSponsorshipsListParams = {}, options?: RequestOptions): Promise<Page<Sponsorship>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/sponsorships", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Sponsorships. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#get-v1-events-sponsorships
   */
  listAll(params: Omit<EventsSponsorshipsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<Sponsorship, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Sponsorship.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#post-v1-events-sponsorships
   */
  create(params: EventsSponsorshipsCreateParams, options?: CreateOptions): Promise<Sponsorship> {
    return this.transport.request("POST", "/v1/events/sponsorships", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Sponsorship.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#patch-v1-events-sponsorships
   */
  update(params: EventsSponsorshipsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/sponsorships", { retry: "safe", body: params, options });
  }

  /**
   * Delete a Sponsorship.
   * @param id The ID of the Sponsorship to delete. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=sponsorships#delete-v1-events-sponsorships
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/sponsorships", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsPlaybookActivitiesResource {
  readonly attachments: EventsPlaybookActivitiesAttachmentsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.attachments = new EventsPlaybookActivitiesAttachmentsResource(transport);
  }

  /**
   * Retrieve a Single Playbook Activity by ID.
   * @param id The ID of the Playbook activity.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities-info
   */
  get(id: number, params: EventsPlaybookActivitiesGetParams = {}, options?: RequestOptions): Promise<PlaybookActivity> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/playbook_activities/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Playbook Activities.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities
   */
  list(params: EventsPlaybookActivitiesListParams = {}, options?: RequestOptions): Promise<Page<PlaybookActivity>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/playbook_activities", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Playbook Activities. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activities
   */
  listAll(params: Omit<EventsPlaybookActivitiesListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<PlaybookActivity, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Playbook Activity.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activities
   */
  create(params: EventsPlaybookActivitiesCreateParams, options?: CreateOptions): Promise<PlaybookActivity> {
    return this.transport.request("POST", "/v1/events/playbook_activities", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Playbook Activity.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#patch-v1-events-playbook_activities
   */
  update(params: EventsPlaybookActivitiesUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/playbook_activities", { retry: "not_safe", body: params, options });
  }

  /**
   * Delete a Playbook Activity.
   * @param id The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activities
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/playbook_activities", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsPlaybookActivityCostsResource {
  readonly invoice: EventsPlaybookActivityCostsInvoiceResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.invoice = new EventsPlaybookActivityCostsInvoiceResource(transport);
  }

  /**
   * Retrieve a Single Playbook Cost by ID.
   * @param id The ID of the Playbook cost.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs-info
   */
  get(id: number, params: EventsPlaybookActivityCostsGetParams = {}, options?: RequestOptions): Promise<PlaybookActivityCost> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/playbook_activity_costs/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Playbook Costs.
   * @param filterByEventId The ID of the Event whose Playbook costs to list. Every cost of every activity in that Event is returned unless filter_by_playbook_activity_id is also sent.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs
   */
  list(filterByEventId: number, params: EventsPlaybookActivityCostsListParams = {}, options?: RequestOptions): Promise<Page<PlaybookActivityCost>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/playbook_activity_costs", { retry: "safe", query: { "filter_by_event_id": filterByEventId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Playbook Costs. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#get-v1-events-playbook_activity_costs
   */
  listAll(filterByEventId: number, params: Omit<EventsPlaybookActivityCostsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<PlaybookActivityCost, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(filterByEventId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Playbook Cost.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#post-v1-events-playbook_activity_costs
   */
  create(params: EventsPlaybookActivityCostsCreateParams, options?: CreateOptions): Promise<PlaybookActivityCost> {
    return this.transport.request("POST", "/v1/events/playbook_activity_costs", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Playbook Cost.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#patch-v1-events-playbook_activity_costs
   */
  update(params: EventsPlaybookActivityCostsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/playbook_activity_costs", { retry: "safe", body: params, options });
  }

  /**
   * Delete a Playbook Cost.
   * @param id The ID of the cost in that activity. Use its ID from the cost list, Info or Create response; this is not an invoice or cost-allocation ID.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=playbook#delete-v1-events-playbook_activity_costs
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/playbook_activity_costs", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsMiscExpensesCreditsResource {
  readonly invoice: EventsMiscExpensesCreditsInvoiceResource;
  readonly attachments: EventsMiscExpensesCreditsAttachmentsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.invoice = new EventsMiscExpensesCreditsInvoiceResource(transport);
    this.attachments = new EventsMiscExpensesCreditsAttachmentsResource(transport);
  }

  /**
   * Retrieve a Single Misc. Expense / Credit by ID.
   * @param id Id of the specific event miscellaneous expense/credit that you would like to retrieve.
   * @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-info
   */
  get(id: number, params: EventsMiscExpensesCreditsGetParams = {}, options?: RequestOptions): Promise<EventMiscExpenseCredit> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/misc_expenses_credits/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Misc. Expenses & Credits.
   * @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits
   */
  list(params: EventsMiscExpensesCreditsListParams = {}, options?: RequestOptions): Promise<Page<EventMiscExpenseCredit>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/misc_expenses_credits", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Misc. Expenses & Credits. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits
   */
  listAll(params: Omit<EventsMiscExpensesCreditsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<EventMiscExpenseCredit, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Misc. Expense / Credit.
   * @see https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits
   */
  create(params: EventsMiscExpensesCreditsCreateParams, options?: CreateOptions): Promise<EventMiscExpenseCredit> {
    return this.transport.request("POST", "/v1/events/misc_expenses_credits", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Misc. Expense / Credit.
   * @see https://api.exhibitday.com/Help/V1?epf=100#patch-v1-events-misc_expenses_credits
   */
  update(params: EventsMiscExpensesCreditsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/misc_expenses_credits", { retry: "safe", body: params, options });
  }

  /**
   * Delete a Misc. Expense / Credit.
   * @param id The id of the event miscellaneous expense/credit you would like to delete.
   * @see https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/misc_expenses_credits", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsObjectivesResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Single Event Objective by ID.
   * @param id The ID of the Event Objective.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#get-v1-events-objectives-info
   */
  get(id: number, params: EventsObjectivesGetParams = {}, options?: RequestOptions): Promise<ObjectiveEntry> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/objectives/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Event Objectives.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#get-v1-events-objectives
   */
  list(params: EventsObjectivesListParams = {}, options?: RequestOptions): Promise<Page<ObjectiveEntry>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events/objectives", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Event Objectives. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#get-v1-events-objectives
   */
  listAll(params: Omit<EventsObjectivesListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ObjectiveEntry, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add an Event Objective.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#post-v1-events-objectives
   */
  create(params: EventsObjectivesCreateParams, options?: CreateOptions): Promise<ObjectiveEntry> {
    return this.transport.request("POST", "/v1/events/objectives", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update an Event Objective.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#patch-v1-events-objectives
   */
  update(params: EventsObjectivesUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events/objectives", { retry: "safe", body: params, options });
  }

  /**
   * Delete an Event Objective.
   * @param id The ID of the Event Objective.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=objectives#delete-v1-events-objectives
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events/objectives", { retry: "safe", query: { "id": id }, options });
  }
}

export class EventsLogsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve an Event's Logs.
   * @param eventId The ID of the Event whose activity history you want to retrieve.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=logs#get-v1-events-logs
   */
  list(eventId: number, params: EventsLogsListParams = {}, options?: RequestOptions): Promise<Page<WorkspaceLog>> {
    const { limit, offset, result_sort, ...filters } = params;
    return this.transport.request("GET", "/v1/events/logs", { retry: "safe", query: { "event_id": eventId, ...filters, "$limit": limit, "$offset": offset, "$result_sort": result_sort }, options });
  }

  /**
   * Retrieve an Event's Logs. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=logs#get-v1-events-logs
   */
  listAll(eventId: number, params: Omit<EventsLogsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<WorkspaceLog, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(eventId, { ...filters, limit: pageSize, offset }, options));
  }
}

export class TasksSectionsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Single Task Section by ID.
   * @param id The section ID from Task Sections, its Info response or the Create response. Its Event is determined from that section; do not send another Event ID.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections-info
   */
  get(id: number, params: TasksSectionsGetParams = {}, options?: RequestOptions): Promise<TaskSectionDetail> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/tasks/sections/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Task Sections.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections
   */
  list(params: TasksSectionsListParams = {}, options?: RequestOptions): Promise<Page<TaskSectionDetail>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/tasks/sections", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Task Sections. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-sections
   */
  listAll(params: Omit<TasksSectionsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<TaskSectionDetail, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Task Section.
   * @see https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-sections
   */
  create(params: TasksSectionsCreateParams, options?: CreateOptions): Promise<TaskSectionDetail> {
    return this.transport.request("POST", "/v1/tasks/sections", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Task Section.
   * @see https://api.exhibitday.com/Help/V1?epf=2#patch-v1-tasks-sections
   */
  update(params: TasksSectionsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/tasks/sections", { retry: "safe", body: params, options });
  }

  /**
   * Delete a Task Section.
   * @param id The section ID from Task Sections, its Info response or the Create response. Its Event is determined from that section; do not send another Event ID.
   * @see https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks-sections
   */
  delete(id: number, params: TasksSectionsDeleteParams = {}, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/tasks/sections", { retry: "not_safe", query: { "id": id, ...params }, options });
  }
}

export class TasksAttachmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Task General File Attachments.
   * @param taskId The ID of the Task, from Retrieve Tasks (GET /v1/tasks) or its add response.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-attachments
   */
  list(taskId: number, params: TasksAttachmentsListParams = {}, options?: RequestOptions): Promise<Page<ScopedAttachment>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/tasks/attachments", { retry: "safe", query: { "task_id": taskId, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Task General File Attachments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-attachments
   */
  listAll(taskId: number, params: Omit<TasksAttachmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<ScopedAttachment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(taskId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add Task General File Attachments.
   * @see https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-attachments
   */
  upload(params: TasksAttachmentsUploadParams, options?: CreateOptions): Promise<Page<ScopedAttachment>> {
    return this.transport.request("POST", "/v1/tasks/attachments", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Remove a Task General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks-attachments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/tasks/attachments", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Download a Task General File Attachment.
   * @param id The ID of the File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-attachments-download
   */
  download(id: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/tasks/attachments/download", { retry: "safe", query: { "id": id }, binary: true, options });
  }
}

export class TasksCommentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Single Task Comment by ID.
   * @param id Id of the specific task comment that you would like to retrieve.
   * @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#get-v1-tasks-comments-info
   */
  get(id: number, params: TasksCommentsGetParams = {}, options?: RequestOptions): Promise<TaskComment> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/tasks/comments/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Task Comments.
   * @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#get-v1-tasks-comments
   */
  list(params: TasksCommentsListParams = {}, options?: RequestOptions): Promise<Page<TaskComment>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/tasks/comments", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Task Comments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#get-v1-tasks-comments
   */
  listAll(params: Omit<TasksCommentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<TaskComment, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Comment to a Task.
   * @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#post-v1-tasks-comments
   */
  create(params: TasksCommentsCreateParams, options?: CreateOptions): Promise<TaskComment> {
    return this.transport.request("POST", "/v1/tasks/comments", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Task Comment.
   * @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#patch-v1-tasks-comments
   */
  update(params: TasksCommentsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/tasks/comments", { retry: "not_safe", body: params, options });
  }

  /**
   * Delete a Task Comment.
   * @param id The Id of the task comment you would like to delete.
   * @see https://api.exhibitday.com/Help/V1?epf=2&topic=comments#delete-v1-tasks-comments
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/tasks/comments", { retry: "safe", query: { "id": id }, options });
  }
}

export class TasksHistoryResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Task's Logs.
   * @param taskId The ID of the Task whose history you want to retrieve. Use an ID from GET /v1/tasks.
   * @see https://api.exhibitday.com/Help/V1?epf=2&topic=logs#get-v1-tasks-history
   */
  list(taskId: number, params: TasksHistoryListParams = {}, options?: RequestOptions): Promise<Page<WorkspaceLog>> {
    const { limit, offset, result_sort, ...filters } = params;
    return this.transport.request("GET", "/v1/tasks/history", { retry: "safe", query: { "task_id": taskId, ...filters, "$limit": limit, "$offset": offset, "$result_sort": result_sort }, options });
  }

  /**
   * Retrieve a Task's Logs. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=2&topic=logs#get-v1-tasks-history
   */
  listAll(taskId: number, params: Omit<TasksHistoryListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<WorkspaceLog, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(taskId, { ...filters, limit: pageSize, offset }, options));
  }
}

export class AssetsCustomFieldFilesResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve an Asset Custom File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-custom_fields-file_attachment
   */
  get(params: AssetsCustomFieldFilesGetParams, options?: RequestOptions): Promise<CustomFieldFileAttachment> {
    return this.transport.request("GET", "/v1/assets/custom_fields/file_attachment", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Add an Asset Custom File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-custom_fields-file_attachment
   */
  upload(params: AssetsCustomFieldFilesUploadParams, options?: CreateOptions): Promise<CustomFieldFileAttachment> {
    return this.transport.request("POST", "/v1/assets/custom_fields/file_attachment", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Replace an Asset Custom File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=5#patch-v1-assets-custom_fields-file_attachment
   */
  replace(params: AssetsCustomFieldFilesReplaceParams, options?: RequestOptions): Promise<CustomFieldFileAttachment> {
    return this.transport.request("PATCH", "/v1/assets/custom_fields/file_attachment", { retry: "safe", form: params, options });
  }

  /**
   * Remove an Asset Custom File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=5#delete-v1-assets-custom_fields-file_attachment
   */
  delete(params: AssetsCustomFieldFilesDeleteParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/assets/custom_fields/file_attachment", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Download an Asset Custom File Attachment.
   * @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-custom_fields-file_attachment-download
   */
  download(params: AssetsCustomFieldFilesDownloadParams, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/assets/custom_fields/file_attachment/download", { retry: "safe", query: { ...params }, binary: true, options });
  }
}

export class AssetsStorageLocationsResource {
  readonly capitalAssets: AssetsStorageLocationsCapitalAssetsResource;
  readonly collateralTransactions: AssetsStorageLocationsCollateralTransactionsResource;
  readonly logs: AssetsStorageLocationsLogsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.capitalAssets = new AssetsStorageLocationsCapitalAssetsResource(transport);
    this.collateralTransactions = new AssetsStorageLocationsCollateralTransactionsResource(transport);
    this.logs = new AssetsStorageLocationsLogsResource(transport);
  }

  /**
   * Retrieve a Single Storage Location by ID.
   * @param id The ID of the Storage Location you want to retrieve.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations-info
   */
  get(id: number, params: AssetsStorageLocationsGetParams = {}, options?: RequestOptions): Promise<StorageLocationDetails> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/storage_locations/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Storage Locations.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations
   */
  list(params: AssetsStorageLocationsListParams = {}, options?: RequestOptions): Promise<Page<StorageLocationDetails>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/storage_locations", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Storage Locations. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#get-v1-assets-storage_locations
   */
  listAll(params: Omit<AssetsStorageLocationsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<StorageLocationDetails, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Storage Location.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#post-v1-assets-storage_locations
   */
  create(params: AssetsStorageLocationsCreateParams, options?: CreateOptions): Promise<StorageLocationDetails> {
    return this.transport.request("POST", "/v1/assets/storage_locations", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Storage Location.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#patch-v1-assets-storage_locations
   */
  update(params: AssetsStorageLocationsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/assets/storage_locations", { retry: "not_safe", body: params, options });
  }

  /**
   * Delete a Storage Location.
   * @param id The ID of the Storage Location you want to delete.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=storage-locations#delete-v1-assets-storage_locations
   */
  delete(id: number, params: AssetsStorageLocationsDeleteParams = {}, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/assets/storage_locations", { retry: "not_safe", query: { "id": id, ...params }, options });
  }
}

export class AssetsInventoryAdjustmentsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Single Inventory Adjustment by ID.
   * @param id The ID of the manual inventory adjustment.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#get-v1-assets-inventory_adjustments-info
   */
  get(id: number, params: AssetsInventoryAdjustmentsGetParams = {}, options?: RequestOptions): Promise<InventoryAdjustmentDetails> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/inventory_adjustments/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Inventory Adjustments.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#get-v1-assets-inventory_adjustments
   */
  list(params: AssetsInventoryAdjustmentsListParams = {}, options?: RequestOptions): Promise<Page<InventoryAdjustmentDetails>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/inventory_adjustments", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Inventory Adjustments. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#get-v1-assets-inventory_adjustments
   */
  listAll(params: Omit<AssetsInventoryAdjustmentsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<InventoryAdjustmentDetails, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add an Inventory Adjustment.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#post-v1-assets-inventory_adjustments
   */
  create(params: AssetsInventoryAdjustmentsCreateParams, options?: CreateOptions): Promise<InventoryAdjustmentDetails> {
    return this.transport.request("POST", "/v1/assets/inventory_adjustments", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update an Inventory Adjustment.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#patch-v1-assets-inventory_adjustments
   */
  update(params: AssetsInventoryAdjustmentsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/assets/inventory_adjustments", { retry: "safe", body: params, options });
  }

  /**
   * Delete an Inventory Adjustment.
   * @param id The ID of the manual adjustment to remove.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=inventory-adjustments#delete-v1-assets-inventory_adjustments
   */
  delete(id: number, params: AssetsInventoryAdjustmentsDeleteParams = {}, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/assets/inventory_adjustments", { retry: "not_safe", query: { "id": id, ...params }, options });
  }
}

export class AssetsReservationsResource {
  readonly attachments: AssetsReservationsAttachmentsResource;
  readonly logisticalRecords: AssetsReservationsLogisticalRecordsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.attachments = new AssetsReservationsAttachmentsResource(transport);
    this.logisticalRecords = new AssetsReservationsLogisticalRecordsResource(transport);
  }

  /**
   * Retrieve a Single Asset Reservation.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations-info
   */
  get(params: AssetsReservationsGetParams, options?: RequestOptions): Promise<AssetReservationDetails> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/reservations/info", { retry: "safe", query: { ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Asset Reservations.
   * @param assetTypeId The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations
   */
  list(assetTypeId: number, params: AssetsReservationsListParams = {}, options?: RequestOptions): Promise<Page<AssetReservationDetails>> {
    const { limit, offset, result_sort, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/reservations", { retry: "safe", query: { "asset_type_id": assetTypeId, ...filters, "$limit": limit, "$offset": offset, "$result_sort": result_sort }, options });
  }

  /**
   * Retrieve Asset Reservations. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservations
   */
  listAll(assetTypeId: number, params: Omit<AssetsReservationsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<AssetReservationDetails, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(assetTypeId, { ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add an Asset Reservation.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#post-v1-assets-reservations
   */
  create(params: AssetsReservationsCreateParams, options?: CreateOptions): Promise<AssetReservationDetails> {
    return this.transport.request("POST", "/v1/assets/reservations", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update an Asset Reservation.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#patch-v1-assets-reservations
   */
  update(params: AssetsReservationsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/assets/reservations", { retry: "not_safe", body: params, options });
  }

  /**
   * Retrieve Reservation Cancellation Options.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#get-v1-assets-reservation_cancellation_inventory_options
   */
  cancellationInventoryOptions(params: AssetsReservationsCancellationInventoryOptionsParams, options?: RequestOptions): Promise<AssetReservationCancellationOptionsResponse> {
    return this.transport.request("GET", "/v1/assets/reservation_cancellation_inventory_options", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Cancel an Asset Reservation.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=reservations#post-v1-assets-cancel_reservation
   */
  cancel(params: AssetsReservationsCancelParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("POST", "/v1/assets/cancel_reservation", { retry: "not_safe", body: params, options });
  }
}

export class AssetsPullSheetResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Export an Asset Pull Sheet.
   * @param eventId The ID of the Event whose Pull Sheet you want to create.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=pull-sheet#get-v1-assets-pull_sheet-export
   */
  export(eventId: number, params: AssetsPullSheetExportParams = {}, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/assets/pull_sheet/export", { retry: "safe", query: { "event_id": eventId, ...params }, binary: true, options });
  }
}

export class AssetsImagesResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve All Asset Images.
   * @param assetId The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#get-v1-assets-images
   */
  list(assetId: number, options?: RequestOptions): Promise<AssetImageInfo[]> {
    return this.transport.request("GET", "/v1/assets/images", { retry: "safe", query: { "asset_id": assetId }, options });
  }

  /**
   * Retrieve an Asset's images with the revision needed to reorder them safely.
   * @param assetId The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#get-v1-assets-images
   */
  getGallery(assetId: number, options?: RequestOptions): Promise<AssetImageGalleryWithRecordRevision> {
    return this.transport.request("GET", "/v1/assets/images", { retry: "safe", query: { "asset_id": assetId, "$include_record_revision": true }, options });
  }

  /**
   * Add an Asset Image.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#post-v1-assets-images
   */
  upload(params: AssetsImagesUploadParams, options?: CreateOptions): Promise<AssetImageInfo> {
    return this.transport.request("POST", "/v1/assets/images", { retry: "safe_with_idempotency_key", form: params, options });
  }

  /**
   * Delete an Asset Image.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#delete-v1-assets-images
   */
  delete(params: AssetsImagesDeleteParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/assets/images", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Reorder Asset Images.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#patch-v1-assets-images-order
   */
  reorder(params: AssetsImagesReorderParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/assets/images/order", { retry: "safe", body: params, options });
  }

  /**
   * Download an Asset Image.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=images#get-v1-assets-images-download
   */
  download(params: AssetsImagesDownloadParams, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/assets/images/download", { retry: "safe", query: { ...params }, binary: true, options });
  }
}

export class AssetsLogsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve an Asset's Logs.
   * @param assetId The ID of the Asset whose history you want to read.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=logs#get-v1-assets-logs
   */
  list(assetId: number, params: AssetsLogsListParams = {}, options?: RequestOptions): Promise<Page<WorkspaceLog>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/logs", { retry: "safe", query: { "asset_id": assetId, ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve an Asset's Logs. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=logs#get-v1-assets-logs
   */
  listAll(assetId: number, params: Omit<AssetsLogsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<WorkspaceLog, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(assetId, { ...filters, limit: pageSize, offset }, options));
  }
}

export class FinancialsAnnualBudgetsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Annual Budgets.
   * @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets
   */
  list(params: FinancialsAnnualBudgetsListParams = {}, options?: RequestOptions): Promise<Page<AnnualBudget>> {
    const { limit, offset, include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/financials/annual_budgets", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Annual Budgets. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets
   */
  listAll(params: Omit<FinancialsAnnualBudgetsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<AnnualBudget, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Update an Annual Budget.
   * @see https://api.exhibitday.com/Help/V1?epf=4#patch-v1-financials-annual_budgets
   */
  update(params: FinancialsAnnualBudgetsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/financials/annual_budgets", { retry: "safe", body: params, options });
  }
}

export class FinancialsCostCenterBreakdownResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Costs by Cost Center.
   * @param filterByBudgetYear The saved budget year to report on. See `GET /v1/references/budget_years` for available years.
   * @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown
   */
  list(filterByBudgetYear: number, params: FinancialsCostCenterBreakdownListParams = {}, options?: RequestOptions): Promise<Page<CostCenterReportRow>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/financials/cost_center_breakdown", { retry: "safe", query: { "filter_by_budget_year": filterByBudgetYear, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Costs by Cost Center. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown
   */
  listAll(filterByBudgetYear: number, params: Omit<FinancialsCostCenterBreakdownListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<CostCenterReportRow, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list(filterByBudgetYear, { ...filters, limit: pageSize, offset }, options));
  }
}

export class FinancialsBudgetsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Export Annual Budget Allocation Breakdown.
   * @param budgetYear The saved Annual Budget year to export.
   * @see https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-budgets-export
   */
  export(budgetYear: number, options?: RequestOptions): Promise<DownloadedFile> {
    return this.transport.request("GET", "/v1/financials/budgets/export", { retry: "safe", query: { "budget_year": budgetYear }, binary: true, options });
  }
}

export class FinancialsEventCostsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Event Costs.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=event-costs#get-v1-financials-event_costs
   */
  list(params: FinancialsEventCostsListParams = {}, options?: RequestOptions): Promise<Page<EventCost>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/financials/event_costs", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Event Costs. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=event-costs#get-v1-financials-event_costs
   */
  listAll(params: Omit<FinancialsEventCostsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<EventCost, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }
}

export class FinancialsMiscAnnualExpensesResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Single Annual Miscellaneous Expense by ID.
   * @param id The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses-info
   */
  get(id: number, params: FinancialsMiscAnnualExpensesGetParams = {}, options?: RequestOptions): Promise<AnnualExpense> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/financials/misc_annual_expenses/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * List Annual Miscellaneous Expenses.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses
   */
  list(params: FinancialsMiscAnnualExpensesListParams = {}, options?: RequestOptions): Promise<Page<AnnualExpense>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/financials/misc_annual_expenses", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * List Annual Miscellaneous Expenses. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses
   */
  listAll(params: Omit<FinancialsMiscAnnualExpensesListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<AnnualExpense, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Create an Annual Miscellaneous Expense.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#post-v1-financials-misc_annual_expenses
   */
  create(params: FinancialsMiscAnnualExpensesCreateParams, options?: CreateOptions): Promise<AnnualExpense> {
    return this.transport.request("POST", "/v1/financials/misc_annual_expenses", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update an Annual Miscellaneous Expense.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#patch-v1-financials-misc_annual_expenses
   */
  update(params: FinancialsMiscAnnualExpensesUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/financials/misc_annual_expenses", { retry: "safe", body: params, options });
  }

  /**
   * Delete an Annual Miscellaneous Expense.
   * @param id The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#delete-v1-financials-misc_annual_expenses
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/financials/misc_annual_expenses", { retry: "safe", query: { "id": id }, options });
  }
}

export class FinancialsMiscAnnualExpenseCostsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Miscellaneous Annual Expense Costs.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs
   */
  list(params: FinancialsMiscAnnualExpenseCostsListParams = {}, options?: RequestOptions): Promise<Page<MiscAnnualExpenseCost>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/financials/misc_annual_expense_costs", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Miscellaneous Annual Expense Costs. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=4&topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs
   */
  listAll(params: Omit<FinancialsMiscAnnualExpenseCostsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<MiscAnnualExpenseCost, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }
}

export class WorkspaceSettingsUsersResource {
  readonly involvements: WorkspaceSettingsUsersInvolvementsResource;
  readonly logs: WorkspaceSettingsUsersLogsResource;
  readonly invitations: WorkspaceSettingsUsersInvitationsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.involvements = new WorkspaceSettingsUsersInvolvementsResource(transport);
    this.logs = new WorkspaceSettingsUsersLogsResource(transport);
    this.invitations = new WorkspaceSettingsUsersInvitationsResource(transport);
  }

  /**
   * Retrieve a Single Workspace User or Resource by ID.
   * @param id The user id of the active user or Resource in this workspace. Use the value from /v1/workspace_settings/users and treat it as text.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users-info
   */
  get(id: string, options?: RequestOptions): Promise<WorkspaceMemberInfo> {
    return this.transport.request("GET", "/v1/workspace_settings/users/info", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Retrieve Workspace Users and Resources.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users
   */
  list(params: WorkspaceSettingsUsersListParams = {}, options?: RequestOptions): Promise<Page<WorkspaceMember>> {
    const { limit, offset, result_sort, ...filters } = params;
    return this.transport.request("GET", "/v1/workspace_settings/users", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset, "$result_sort": result_sort }, options });
  }

  /**
   * Retrieve Workspace Users and Resources. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=users#get-v1-workspace_settings-users
   */
  listAll(params: Omit<WorkspaceSettingsUsersListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<WorkspaceMember, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }
}

export class WorkspaceSettingsLogsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve Workspace Logs.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=logs#get-v1-workspace_settings-logs
   */
  list(params: WorkspaceSettingsLogsListParams = {}, options?: RequestOptions): Promise<Page<WorkspaceLog>> {
    const { limit, offset, result_sort, ...filters } = params;
    return this.transport.request("GET", "/v1/workspace_settings/logs", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset, "$result_sort": result_sort }, options });
  }

  /**
   * Retrieve Workspace Logs. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=6&topic=logs#get-v1-workspace_settings-logs
   */
  listAll(params: Omit<WorkspaceSettingsLogsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<WorkspaceLog, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }
}

export class EventsResource {
  readonly dates: EventsDatesResource;
  readonly binder: EventsBinderResource;
  readonly attachments: EventsAttachmentsResource;
  readonly customFieldFiles: EventsCustomFieldFilesResource;
  readonly informationFiles: EventsInformationFilesResource;
  readonly boothInvoice: EventsBoothInvoiceResource;
  readonly boothServices: EventsBoothServicesResource;
  readonly staff: EventsStaffResource;
  readonly travelReservations: EventsTravelReservationsResource;
  readonly giveaways: EventsGiveawaysResource;
  readonly shipments: EventsShipmentsResource;
  readonly sponsorships: EventsSponsorshipsResource;
  readonly playbookActivities: EventsPlaybookActivitiesResource;
  readonly playbookActivityCosts: EventsPlaybookActivityCostsResource;
  readonly miscExpensesCredits: EventsMiscExpensesCreditsResource;
  readonly objectives: EventsObjectivesResource;
  readonly logs: EventsLogsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.dates = new EventsDatesResource(transport);
    this.binder = new EventsBinderResource(transport);
    this.attachments = new EventsAttachmentsResource(transport);
    this.customFieldFiles = new EventsCustomFieldFilesResource(transport);
    this.informationFiles = new EventsInformationFilesResource(transport);
    this.boothInvoice = new EventsBoothInvoiceResource(transport);
    this.boothServices = new EventsBoothServicesResource(transport);
    this.staff = new EventsStaffResource(transport);
    this.travelReservations = new EventsTravelReservationsResource(transport);
    this.giveaways = new EventsGiveawaysResource(transport);
    this.shipments = new EventsShipmentsResource(transport);
    this.sponsorships = new EventsSponsorshipsResource(transport);
    this.playbookActivities = new EventsPlaybookActivitiesResource(transport);
    this.playbookActivityCosts = new EventsPlaybookActivityCostsResource(transport);
    this.miscExpensesCredits = new EventsMiscExpensesCreditsResource(transport);
    this.objectives = new EventsObjectivesResource(transport);
    this.logs = new EventsLogsResource(transport);
  }

  /**
   * Retrieve a Single Event by ID.
   * @param id The ID of the Event you want to retrieve.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-info
   */
  get(id: number, params: EventsGetParams = {}, options?: RequestOptions): Promise<Event> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/events/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Events.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
   */
  list(params: EventsListParams = {}, options?: RequestOptions): Promise<Page<Event>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Events. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
   */
  listAll(params: Omit<EventsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<Event, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Retrieve Events (shorter records).
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
   */
  listLites(params: EventsListLitesParams = {}, options?: RequestOptions): Promise<Page<EventLite>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/events", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "$return_event_lites": true }, options });
  }

  /**
   * Retrieve Events (shorter records). Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1#get-v1-events
   */
  listAllLites(params: Omit<EventsListLitesParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<EventLite, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.listLites({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add an Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events
   */
  create(params: EventsCreateParams, options?: CreateOptions): Promise<Event> {
    return this.transport.request("POST", "/v1/events", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update an Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events
   */
  update(params: EventsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/events", { retry: "not_safe", body: params, options });
  }

  /**
   * Delete an Event.
   * @param id The ID of the Event you want to delete.
   * @see https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/events", { retry: "not_safe", query: { "id": id }, options });
  }

  /**
   * Copy an Event.
   * @see https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-copy
   */
  copy(params: EventsCopyParams, options?: CreateOptions): Promise<EventCopyResult> {
    return this.transport.request("POST", "/v1/events/copy", { retry: "safe_with_idempotency_key", body: params, options });
  }
}

export class RelatedItemsResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Retrieve a Related Item Link.
   * @param id The link's ID, from the record's links or GET /v1/related_items.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#get-v1-related_items-info
   */
  get(id: number, options?: RequestOptions): Promise<RelatedItemLinkDetail> {
    return this.transport.request("GET", "/v1/related_items/info", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Retrieve Related Items.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#get-v1-related_items
   */
  list(params: RelatedItemsListParams, options?: RequestOptions): Promise<Page<RelatedItemLink>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/related_items", { retry: "safe", query: { ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Related Items. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#get-v1-related_items
   */
  listAll(params: Omit<RelatedItemsListParams, "limit" | "offset"> & { pageSize?: number }, options?: RequestOptions): AsyncGenerator<RelatedItemLink, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset } as RelatedItemsListParams, options));
  }

  /**
   * Link Related Items.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#post-v1-related_items
   */
  create(params: RelatedItemsCreateParams, options?: CreateOptions): Promise<RelatedItemsLinkResult> {
    return this.transport.request("POST", "/v1/related_items", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Unlink Related Items.
   * @param ids The link ID to remove, or a JSON array of up to 100 link IDs, such as [5551,5552,5553]. Send it in the query string (?ids=[5551,5552]) or in a JSON request body ({"ids":[5551,5552]}). All links in one request must belong to the same record. All are removed, or none are.
   * @see https://api.exhibitday.com/Help/V1?epf=1&topic=related-tasks-and-items#delete-v1-related_items
   */
  delete(ids: string, options?: RequestOptions): Promise<RelatedItemsUnlinkResult> {
    return this.transport.request("DELETE", "/v1/related_items", { retry: "safe", query: { "ids": ids }, options });
  }
}

export class TasksResource {
  readonly sections: TasksSectionsResource;
  readonly attachments: TasksAttachmentsResource;
  readonly comments: TasksCommentsResource;
  readonly history: TasksHistoryResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.sections = new TasksSectionsResource(transport);
    this.attachments = new TasksAttachmentsResource(transport);
    this.comments = new TasksCommentsResource(transport);
    this.history = new TasksHistoryResource(transport);
  }

  /**
   * Retrieve a Single Task by ID.
   * @param id Id of the specific task that you would like to retrieve.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks-info
   */
  get(id: number, params: TasksGetParams = {}, options?: RequestOptions): Promise<Task> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/tasks/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Tasks.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
   */
  list(params: TasksListParams = {}, options?: RequestOptions): Promise<Page<Task>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/tasks", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Tasks. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
   */
  listAll(params: Omit<TasksListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<Task, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Retrieve Tasks (shorter records).
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
   */
  listLites(params: TasksListLitesParams = {}, options?: RequestOptions): Promise<Page<TaskLite>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/tasks", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "$return_task_lites": true }, options });
  }

  /**
   * Retrieve Tasks (shorter records). Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=2#get-v1-tasks
   */
  listAllLites(params: Omit<TasksListLitesParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<TaskLite, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.listLites({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add a Task.
   * @see https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks
   */
  create(params: TasksCreateParams, options?: CreateOptions): Promise<Task> {
    return this.transport.request("POST", "/v1/tasks", { retry: "safe_with_idempotency_key", body: params, options });
  }

  /**
   * Update a Task.
   * @see https://api.exhibitday.com/Help/V1?epf=2#patch-v1-tasks
   */
  update(params: TasksUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/tasks", { retry: "not_safe", body: params, options });
  }

  /**
   * Delete a Task.
   * @param id The id of the task you would like to delete.
   * @see https://api.exhibitday.com/Help/V1?epf=2#delete-v1-tasks
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/tasks", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Copy Tasks from Another Event.
   * @see https://api.exhibitday.com/Help/V1?epf=2#post-v1-tasks-import_from_event
   */
  importFromEvent(params: TasksImportFromEventParams, options?: CreateOptions): Promise<TaskImportResult> {
    return this.transport.request("POST", "/v1/tasks/import_from_event", { retry: "safe_with_idempotency_key", body: params, options });
  }
}

export class AssetsResource {
  readonly customFieldFiles: AssetsCustomFieldFilesResource;
  readonly storageLocations: AssetsStorageLocationsResource;
  readonly inventoryAdjustments: AssetsInventoryAdjustmentsResource;
  readonly reservations: AssetsReservationsResource;
  readonly pullSheet: AssetsPullSheetResource;
  readonly images: AssetsImagesResource;
  readonly logs: AssetsLogsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.customFieldFiles = new AssetsCustomFieldFilesResource(transport);
    this.storageLocations = new AssetsStorageLocationsResource(transport);
    this.inventoryAdjustments = new AssetsInventoryAdjustmentsResource(transport);
    this.reservations = new AssetsReservationsResource(transport);
    this.pullSheet = new AssetsPullSheetResource(transport);
    this.images = new AssetsImagesResource(transport);
    this.logs = new AssetsLogsResource(transport);
  }

  /**
   * Retrieve a Single Asset by ID.
   * @param id The ID of the Asset to retrieve.
   * @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-info
   */
  get(id: number, params: AssetsGetParams = {}, options?: RequestOptions): Promise<Asset> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/assets/info", { retry: "safe", query: { "id": id, ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Retrieve Assets.
   * @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
   */
  list(params: AssetsListParams = {}, options?: RequestOptions): Promise<Page<Asset>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Retrieve Assets. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
   */
  listAll(params: Omit<AssetsListParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<Asset, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.list({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Retrieve Assets (shorter records).
   * @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
   */
  listLites(params: AssetsListLitesParams = {}, options?: RequestOptions): Promise<Page<AssetLite>> {
    const { result_sort, limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/assets", { retry: "safe", query: { ...filters, "$result_sort": result_sort, "$limit": limit, "$offset": offset, "$return_asset_lites": true }, options });
  }

  /**
   * Retrieve Assets (shorter records). Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets
   */
  listAllLites(params: Omit<AssetsListLitesParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<AssetLite, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.listLites({ ...filters, limit: pageSize, offset }, options));
  }

  /**
   * Add an Asset.
   * @see https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets
   */
  create(params: AssetsCreateParams, options?: CreateOptions): Promise<Asset> {
    const { custom_fields, ...values } = params;
    return this.transport.request("POST", "/v1/assets", { retry: "safe_with_idempotency_key", body: { ...values, ...Object.fromEntries(Object.entries(custom_fields ?? {}).map(([id, value]) => [`custom_${id}`, value])) }, options });
  }

  /**
   * Update an Asset.
   * @see https://api.exhibitday.com/Help/V1?epf=5#patch-v1-assets
   */
  update(params: AssetsUpdateParams, options?: RequestOptions): Promise<StatusResponse> {
    const { custom_fields, ...values } = params;
    return this.transport.request("PATCH", "/v1/assets", { retry: "safe", body: { ...values, ...Object.fromEntries(Object.entries(custom_fields ?? {}).map(([id, value]) => [`custom_${id}`, value])) }, options });
  }

  /**
   * Delete an Asset.
   * @param id The ID of the Asset to delete permanently.
   * @see https://api.exhibitday.com/Help/V1?epf=5#delete-v1-assets
   */
  delete(id: number, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("DELETE", "/v1/assets", { retry: "safe", query: { "id": id }, options });
  }

  /**
   * Archive an Asset.
   * @see https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-archive
   */
  archive(params: AssetsArchiveParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("POST", "/v1/assets/archive", { retry: "not_safe", body: params, options });
  }

  /**
   * Restore an Archived Asset.
   * @see https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-unarchive
   */
  unarchive(params: AssetsUnarchiveParams, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("POST", "/v1/assets/unarchive", { retry: "not_safe", body: params, options });
  }

  /**
   * Retrieve Asset Reservation Availability.
   * @see https://api.exhibitday.com/Help/V1?epf=5&topic=availability#get-v1-assets-availability
   */
  checkAvailability(params: AssetsCheckAvailabilityParams, options?: RequestOptions): Promise<AssetAvailability> {
    return this.transport.request("GET", "/v1/assets/availability", { retry: "safe", query: { ...params }, options });
  }
}

export class FinancialsResource {
  readonly annualBudgets: FinancialsAnnualBudgetsResource;
  readonly costCenterBreakdown: FinancialsCostCenterBreakdownResource;
  readonly budgets: FinancialsBudgetsResource;
  readonly eventCosts: FinancialsEventCostsResource;
  readonly miscAnnualExpenses: FinancialsMiscAnnualExpensesResource;
  readonly miscAnnualExpenseCosts: FinancialsMiscAnnualExpenseCostsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.annualBudgets = new FinancialsAnnualBudgetsResource(transport);
    this.costCenterBreakdown = new FinancialsCostCenterBreakdownResource(transport);
    this.budgets = new FinancialsBudgetsResource(transport);
    this.eventCosts = new FinancialsEventCostsResource(transport);
    this.miscAnnualExpenses = new FinancialsMiscAnnualExpensesResource(transport);
    this.miscAnnualExpenseCosts = new FinancialsMiscAnnualExpenseCostsResource(transport);
  }
}

export class ReferencesResource {
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
  }

  /**
   * Workspace Info.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-workspace_info
   */
  workspaceInfo(options?: RequestOptions): Promise<WorkspaceInfo> {
    return this.transport.request("GET", "/v1/references/workspace_info", { retry: "safe", options });
  }

  /**
   * Related Item Types.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-related_item_types
   */
  relatedItemTypes(options?: RequestOptions): Promise<Page<RelatedItemTypeDefinition>> {
    return this.transport.request("GET", "/v1/references/related_item_types", { retry: "safe", options });
  }

  /**
   * Users and Resources.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-users_and_resources
   */
  usersAndResources(params: ReferencesUsersAndResourcesParams = {}, options?: RequestOptions): Promise<Page<User>> {
    return this.transport.request("GET", "/v1/references/users_and_resources", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Event Tags.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_tags
   */
  eventTags(options?: RequestOptions): Promise<Page<string>> {
    return this.transport.request("GET", "/v1/references/event_tags", { retry: "safe", options });
  }

  /**
   * Event Participation Types.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_participation_types
   */
  eventParticipationTypes(options?: RequestOptions): Promise<Page<EventParticipationType>> {
    return this.transport.request("GET", "/v1/references/event_participation_types", { retry: "safe", options });
  }

  /**
   * Event Start Date Categories.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_start_date_categories
   */
  eventStartDateCategories(options?: RequestOptions): Promise<IdValuePair[]> {
    return this.transport.request("GET", "/v1/references/event_start_date_categories", { retry: "safe", options });
  }

  /**
   * Event Custom Fields.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_custom_fields
   */
  eventCustomFields(params: ReferencesEventCustomFieldsParams = {}, options?: RequestOptions): Promise<Page<WorkspaceCustomEventFieldSetting>> {
    return this.transport.request("GET", "/v1/references/event_custom_fields", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Filterable Event Custom Fields.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-filterable_event_custom_fields
   */
  filterableEventCustomFields(options?: RequestOptions): Promise<IdValuePair[]> {
    return this.transport.request("GET", "/v1/references/filterable_event_custom_fields", { retry: "safe", options });
  }

  /**
   * Event Attendee Roles.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_attendee_roles
   */
  eventAttendeeRoles(options?: RequestOptions): Promise<Page<EventAttendeeRoleDefinition>> {
    return this.transport.request("GET", "/v1/references/event_attendee_roles", { retry: "safe", options });
  }

  /**
   * Booth Service Types.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-booth_service_types
   */
  boothServiceTypes(options?: RequestOptions): Promise<Page<BoothServiceTypeDefinition>> {
    return this.transport.request("GET", "/v1/references/booth_service_types", { retry: "safe", options });
  }

  /**
   * Playbook Activity Types.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-playbook_activity_types
   */
  playbookActivityTypes(options?: RequestOptions): Promise<Page<PlaybookActivityTypeDefinition>> {
    return this.transport.request("GET", "/v1/references/playbook_activity_types", { retry: "safe", options });
  }

  /**
   * Travel Reservation Types.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-travel_reservation_types
   */
  travelReservationTypes(options?: RequestOptions): Promise<Page<TravelReservationTypeDefinition>> {
    return this.transport.request("GET", "/v1/references/travel_reservation_types", { retry: "safe", options });
  }

  /**
   * Shipment Carriers.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-shipment_carriers
   */
  shipmentCarriers(options?: RequestOptions): Promise<Page<ShipmentCarrierDefinition>> {
    return this.transport.request("GET", "/v1/references/shipment_carriers", { retry: "safe", options });
  }

  /**
   * Shipment Component Types.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-shipment_component_types
   */
  shipmentComponentTypes(options?: RequestOptions): Promise<Page<ShipmentComponentTypeDefinition>> {
    return this.transport.request("GET", "/v1/references/shipment_component_types", { retry: "safe", options });
  }

  /**
   * Event Tabs.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_tabs
   */
  eventTabs(options?: RequestOptions): Promise<Page<EventTabDefinition>> {
    return this.transport.request("GET", "/v1/references/event_tabs", { retry: "safe", options });
  }

  /**
   * Objective Types.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-objective_types
   */
  objectiveTypes(options?: RequestOptions): Promise<Page<ObjectiveTypeDefinition>> {
    return this.transport.request("GET", "/v1/references/objective_types", { retry: "safe", options });
  }

  /**
   * Event Cost Types.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-event_cost_types
   */
  eventCostTypes(options?: RequestOptions): Promise<Page<EventCostType>> {
    return this.transport.request("GET", "/v1/references/event_cost_types", { retry: "safe", options });
  }

  /**
   * Cost Centers.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-cost_centers
   */
  costCenters(options?: RequestOptions): Promise<CostCenter[]> {
    return this.transport.request("GET", "/v1/references/cost_centers", { retry: "safe", options });
  }

  /**
   * Budget Years.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-budget_years
   */
  budgetYears(options?: RequestOptions): Promise<IdValuePair[]> {
    return this.transport.request("GET", "/v1/references/budget_years", { retry: "safe", options });
  }

  /**
   * Payment Statuses.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-payment_statuses
   */
  paymentStatuses(options?: RequestOptions): Promise<Page<PaymentStatusReference>> {
    return this.transport.request("GET", "/v1/references/payment_statuses", { retry: "safe", options });
  }

  /**
   * Asset Custom Fields.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-asset_custom_fields
   */
  assetCustomFields(params: ReferencesAssetCustomFieldsParams = {}, options?: RequestOptions): Promise<Page<AssetCustomFieldDefinition>> {
    return this.transport.request("GET", "/v1/references/asset_custom_fields", { retry: "safe", query: { ...params }, options });
  }

  /**
   * Permissions and Content Restrictions.
   * @see https://api.exhibitday.com/Help/V1?epf=3#get-v1-references-permissions_and_content_restrictions
   */
  permissionsAndContentRestrictions(options?: RequestOptions): Promise<Page<PermissionOrContentRestriction>> {
    return this.transport.request("GET", "/v1/references/permissions_and_content_restrictions", { retry: "safe", options });
  }
}

export class WorkspaceSettingsResource {
  readonly users: WorkspaceSettingsUsersResource;
  readonly logs: WorkspaceSettingsLogsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.users = new WorkspaceSettingsUsersResource(transport);
    this.logs = new WorkspaceSettingsLogsResource(transport);
  }

  /**
   * Retrieve Workspace Settings.
   * @see https://api.exhibitday.com/Help/V1?epf=6#get-v1-workspace_settings
   */
  get(params: WorkspaceSettingsGetParams = {}, options?: RequestOptions): Promise<WorkspaceSettings> {
    const { include_record_revision, ...filters } = params;
    return this.transport.request("GET", "/v1/workspace_settings", { retry: "safe", query: { ...filters, "$include_record_revision": include_record_revision }, options });
  }

  /**
   * Update Workspace Settings.
   * @see https://api.exhibitday.com/Help/V1?epf=6#patch-v1-workspace_settings
   */
  update(params: WorkspaceSettingsUpdateParams = {}, options?: RequestOptions): Promise<StatusResponse> {
    return this.transport.request("PATCH", "/v1/workspace_settings", { retry: "not_safe", body: params, options });
  }
}

export class RootResource {
  readonly events: EventsResource;
  readonly relatedItems: RelatedItemsResource;
  readonly tasks: TasksResource;
  readonly assets: AssetsResource;
  readonly financials: FinancialsResource;
  readonly references: ReferencesResource;
  readonly workspaceSettings: WorkspaceSettingsResource;
  /** @internal */
  protected readonly transport: Transport;

  constructor(transport: Transport) {
    this.transport = transport;
    this.events = new EventsResource(transport);
    this.relatedItems = new RelatedItemsResource(transport);
    this.tasks = new TasksResource(transport);
    this.assets = new AssetsResource(transport);
    this.financials = new FinancialsResource(transport);
    this.references = new ReferencesResource(transport);
    this.workspaceSettings = new WorkspaceSettingsResource(transport);
  }

  /**
   * Search Events, Tasks, Assets and People.
   * @param searchText The text to search for.
   * @see https://api.exhibitday.com/Help/V1?epf=3&topic=search#get-v1-search
   */
  search(searchText: string, params: SearchParams = {}, options?: RequestOptions): Promise<Page<SearchResult>> {
    const { limit, offset, ...filters } = params;
    return this.transport.request("GET", "/v1/search", { retry: "safe", query: { "search_text": searchText, ...filters, "$limit": limit, "$offset": offset }, options });
  }

  /**
   * Search Events, Tasks, Assets and People. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.
   * @see https://api.exhibitday.com/Help/V1?epf=3&topic=search#get-v1-search
   */
  searchAll(searchText: string, params: Omit<SearchParams, "limit" | "offset"> & { pageSize?: number } = {}, options?: RequestOptions): AsyncGenerator<SearchResult, void, undefined> {
    const { pageSize = 100, ...filters } = params;
    return pages((offset) => this.search(searchText, { ...filters, limit: pageSize, offset }, options));
  }
}
