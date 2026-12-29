// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Event record. */
public final class Event {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("name") private String name;
    @JsonProperty("start_date") private String startDate;
    @JsonProperty("end_date") private String endDate;
    @JsonProperty("participation_type_id") private Integer participationTypeId;
    @JsonProperty("participation_type") private String participationType;
    @JsonProperty("format_id") private Integer formatId;
    @JsonProperty("format") private String format;
    @JsonProperty("star_rating") private Integer starRating;
    @JsonProperty("tags") private List<String> tags;
    @JsonProperty("website_url") private String websiteUrl;
    @JsonProperty("venue_name") private String venueName;
    @JsonProperty("venue_address") private String venueAddress;
    @JsonProperty("venue_location_display_name") private String venueLocationDisplayName;
    @JsonProperty("venue_address_latitude") private String venueAddressLatitude;
    @JsonProperty("venue_address_longitude") private String venueAddressLongitude;
    @JsonProperty("booth_size") private String boothSize;
    @JsonProperty("booth_number") private String boothNumber;
    @JsonProperty("booth_reservation_status_id") private Integer boothReservationStatusId;
    @JsonProperty("booth_reservation_status") private String boothReservationStatus;
    @JsonProperty("booth_reserve_by_date") private String boothReserveByDate;
    @JsonProperty("booth_date_reserved") private String boothDateReserved;
    @JsonProperty("budget_booth_reservation") private BigDecimal budgetBoothReservation;
    @JsonProperty("budget_booth_services") private BigDecimal budgetBoothServices;
    @JsonProperty("budget_attendee_registrations") private BigDecimal budgetAttendeeRegistrations;
    @JsonProperty("budget_travel") private BigDecimal budgetTravel;
    @JsonProperty("budget_giveaways") private BigDecimal budgetGiveaways;
    @JsonProperty("budget_shipments") private BigDecimal budgetShipments;
    @JsonProperty("budget_event_activities") private BigDecimal budgetEventActivities;
    @JsonProperty("budget_misc_expenses") private BigDecimal budgetMiscExpenses;
    @JsonProperty("budget_sponsorships") private BigDecimal budgetSponsorships;
    @JsonProperty("total_sum_event_budgets") private BigDecimal totalSumEventBudgets;
    @JsonProperty("booth_reservation_cost") private Cost boothReservationCost;
    @JsonProperty("cost_booth_reservation") private BigDecimal costBoothReservation;
    @JsonProperty("booth_reservation_payment_status_id") private Integer boothReservationPaymentStatusId;
    @JsonProperty("booth_reservation_payment_status") private String boothReservationPaymentStatus;
    @JsonProperty("booth_reservation_payment_due_date") private String boothReservationPaymentDueDate;
    @JsonProperty("booth_reservation_next_payment_due_date") private String boothReservationNextPaymentDueDate;
    @JsonProperty("booth_reservation_payment_notes") private String boothReservationPaymentNotes;
    @JsonProperty("booth_reservation_invoice_attachment") private ScopedAttachment boothReservationInvoiceAttachment;
    @JsonProperty("cost_booth_services") private BigDecimal costBoothServices;
    @JsonProperty("cost_attendee_registrations") private BigDecimal costAttendeeRegistrations;
    @JsonProperty("cost_travel_reservations") private BigDecimal costTravelReservations;
    @JsonProperty("cost_giveaways") private BigDecimal costGiveaways;
    @JsonProperty("cost_shipments") private BigDecimal costShipments;
    @JsonProperty("cost_event_activities") private BigDecimal costEventActivities;
    @JsonProperty("cost_misc_expenses") private BigDecimal costMiscExpenses;
    @JsonProperty("cost_sponsorships") private BigDecimal costSponsorships;
    @JsonProperty("total_sum_event_costs") private BigDecimal totalSumEventCosts;
    @JsonProperty("event_notes") private String eventNotes;
    @JsonProperty("booth_notes") private String boothNotes;
    @JsonProperty("budget_notes") private String budgetNotes;
    @JsonProperty("roi_notes") private String roiNotes;
    @JsonProperty("roi_num_leads") private Long roiNumLeads;
    @JsonProperty("roi_num_impressions_booth") private Long roiNumImpressionsBooth;
    @JsonProperty("roi_num_impressions_sponsorships") private Long roiNumImpressionsSponsorships;
    @JsonProperty("roi_num_impressions_media") private Long roiNumImpressionsMedia;
    @JsonProperty("roi_num_meetings_existing_customers") private Long roiNumMeetingsExistingCustomers;
    @JsonProperty("roi_num_meetings_new_customers") private Long roiNumMeetingsNewCustomers;
    @JsonProperty("roi_amount_actual_sales") private BigDecimal roiAmountActualSales;
    @JsonProperty("roi_amount_potential_sales") private BigDecimal roiAmountPotentialSales;
    @JsonProperty("roo_score") private BigDecimal rooScore;
    @JsonProperty("event_created_timestamp") private String eventCreatedTimestamp;
    @JsonProperty("event_last_update_timestamp") private String eventLastUpdateTimestamp;
    @JsonProperty("event_created_by") private UserReference eventCreatedBy;
    @JsonProperty("custom_fields") private List<CustomEventFieldReference> customFields;
    @JsonProperty("task_sections") private List<TaskSectionReference> taskSections;
    @JsonProperty("tasks") private List<TaskReference> tasks;
    @JsonProperty("misc_expenses_credits") private List<EventMiscExpenseCreditReference> miscExpensesCredits;
    @JsonProperty("integration_metadata_field_1") private String integrationMetadataField1;
    @JsonProperty("integration_metadata_field_2") private String integrationMetadataField2;
    @JsonProperty("integration_metadata_field_3") private String integrationMetadataField3;
    @JsonProperty("integration_metadata_field_4") private String integrationMetadataField4;
    @JsonProperty("integration_metadata_field_5") private String integrationMetadataField5;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getStartDate() { return startDate; }

    /** Can be null. */
    public String getEndDate() { return endDate; }

    public Integer getParticipationTypeId() { return participationTypeId; }

    /** Can be null. */
    public String getParticipationType() { return participationType; }

    public Integer getFormatId() { return formatId; }

    /** Can be null. */
    public String getFormat() { return format; }

    public Integer getStarRating() { return starRating; }

    /** Can be null. */
    public List<String> getTags() { return tags; }

    /** Can be null. */
    public String getWebsiteUrl() { return websiteUrl; }

    /** Can be null. */
    public String getVenueName() { return venueName; }

    /** Can be null. */
    public String getVenueAddress() { return venueAddress; }

    /** Can be null. */
    public String getVenueLocationDisplayName() { return venueLocationDisplayName; }

    /** Can be null. */
    public String getVenueAddressLatitude() { return venueAddressLatitude; }

    /** Can be null. */
    public String getVenueAddressLongitude() { return venueAddressLongitude; }

    /** Can be null. */
    public String getBoothSize() { return boothSize; }

    /** Can be null. */
    public String getBoothNumber() { return boothNumber; }

    public Integer getBoothReservationStatusId() { return boothReservationStatusId; }

    /** Can be null. */
    public String getBoothReservationStatus() { return boothReservationStatus; }

    /** Can be null. */
    public String getBoothReserveByDate() { return boothReserveByDate; }

    /** Can be null. */
    public String getBoothDateReserved() { return boothDateReserved; }

    public BigDecimal getBudgetBoothReservation() { return budgetBoothReservation; }

    public BigDecimal getBudgetBoothServices() { return budgetBoothServices; }

    public BigDecimal getBudgetAttendeeRegistrations() { return budgetAttendeeRegistrations; }

    public BigDecimal getBudgetTravel() { return budgetTravel; }

    public BigDecimal getBudgetGiveaways() { return budgetGiveaways; }

    public BigDecimal getBudgetShipments() { return budgetShipments; }

    public BigDecimal getBudgetEventActivities() { return budgetEventActivities; }

    public BigDecimal getBudgetMiscExpenses() { return budgetMiscExpenses; }

    public BigDecimal getBudgetSponsorships() { return budgetSponsorships; }

    public BigDecimal getTotalSumEventBudgets() { return totalSumEventBudgets; }

    /** Can be null. */
    public Cost getBoothReservationCost() { return boothReservationCost; }

    public BigDecimal getCostBoothReservation() { return costBoothReservation; }

    /** Can be null. */
    public Integer getBoothReservationPaymentStatusId() { return boothReservationPaymentStatusId; }

    /** Can be null. */
    public String getBoothReservationPaymentStatus() { return boothReservationPaymentStatus; }

    /** Can be null. */
    public String getBoothReservationPaymentDueDate() { return boothReservationPaymentDueDate; }

    /** Can be null. */
    public String getBoothReservationNextPaymentDueDate() { return boothReservationNextPaymentDueDate; }

    /** Can be null. */
    public String getBoothReservationPaymentNotes() { return boothReservationPaymentNotes; }

    /** Can be null. */
    public ScopedAttachment getBoothReservationInvoiceAttachment() { return boothReservationInvoiceAttachment; }

    public BigDecimal getCostBoothServices() { return costBoothServices; }

    public BigDecimal getCostAttendeeRegistrations() { return costAttendeeRegistrations; }

    public BigDecimal getCostTravelReservations() { return costTravelReservations; }

    public BigDecimal getCostGiveaways() { return costGiveaways; }

    public BigDecimal getCostShipments() { return costShipments; }

    public BigDecimal getCostEventActivities() { return costEventActivities; }

    public BigDecimal getCostMiscExpenses() { return costMiscExpenses; }

    public BigDecimal getCostSponsorships() { return costSponsorships; }

    public BigDecimal getTotalSumEventCosts() { return totalSumEventCosts; }

    /** Can be null. */
    public String getEventNotes() { return eventNotes; }

    /** Can be null. */
    public String getBoothNotes() { return boothNotes; }

    /** Can be null. */
    public String getBudgetNotes() { return budgetNotes; }

    /** Can be null. */
    public String getRoiNotes() { return roiNotes; }

    public Long getRoiNumLeads() { return roiNumLeads; }

    public Long getRoiNumImpressionsBooth() { return roiNumImpressionsBooth; }

    public Long getRoiNumImpressionsSponsorships() { return roiNumImpressionsSponsorships; }

    public Long getRoiNumImpressionsMedia() { return roiNumImpressionsMedia; }

    public Long getRoiNumMeetingsExistingCustomers() { return roiNumMeetingsExistingCustomers; }

    public Long getRoiNumMeetingsNewCustomers() { return roiNumMeetingsNewCustomers; }

    public BigDecimal getRoiAmountActualSales() { return roiAmountActualSales; }

    public BigDecimal getRoiAmountPotentialSales() { return roiAmountPotentialSales; }

    /** Can be null. */
    public BigDecimal getRooScore() { return rooScore; }

    /** Can be null. */
    public String getEventCreatedTimestamp() { return eventCreatedTimestamp; }

    public String getEventLastUpdateTimestamp() { return eventLastUpdateTimestamp; }

    /** Can be null. */
    public UserReference getEventCreatedBy() { return eventCreatedBy; }

    /** Can be null. */
    public List<CustomEventFieldReference> getCustomFields() { return customFields; }

    /** Can be null. */
    public List<TaskSectionReference> getTaskSections() { return taskSections; }

    /** Can be null. */
    public List<TaskReference> getTasks() { return tasks; }

    /** Can be null. */
    public List<EventMiscExpenseCreditReference> getMiscExpensesCredits() { return miscExpensesCredits; }

    /** Can be null. */
    public String getIntegrationMetadataField1() { return integrationMetadataField1; }

    /** Can be null. */
    public String getIntegrationMetadataField2() { return integrationMetadataField2; }

    /** Can be null. */
    public String getIntegrationMetadataField3() { return integrationMetadataField3; }

    /** Can be null. */
    public String getIntegrationMetadataField4() { return integrationMetadataField4; }

    /** Can be null. */
    public String getIntegrationMetadataField5() { return integrationMetadataField5; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
