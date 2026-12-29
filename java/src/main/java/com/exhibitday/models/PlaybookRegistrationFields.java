// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PlaybookRegistrationFields record. */
public final class PlaybookRegistrationFields {
    @JsonProperty("credential_details") private String credentialDetails;
    @JsonProperty("confirmation_number") private String confirmationNumber;
    @JsonProperty("required_documents_items") private String requiredDocumentsItems;
    @JsonProperty("escalation_contact_name") private String escalationContactName;
    @JsonProperty("escalation_contact_phone") private String escalationContactPhone;
    @JsonProperty("escalation_contact_email") private String escalationContactEmail;
    @JsonProperty("issue_notes") private String issueNotes;
    @JsonProperty("status_id") private Long statusId;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getCredentialDetails() { return credentialDetails; }

    /** Can be null. */
    public String getConfirmationNumber() { return confirmationNumber; }

    /** Can be null. */
    public String getRequiredDocumentsItems() { return requiredDocumentsItems; }

    /** Can be null. */
    public String getEscalationContactName() { return escalationContactName; }

    /** Can be null. */
    public String getEscalationContactPhone() { return escalationContactPhone; }

    /** Can be null. */
    public String getEscalationContactEmail() { return escalationContactEmail; }

    /** Can be null. */
    public String getIssueNotes() { return issueNotes; }

    /** Can be null. */
    public Long getStatusId() { return statusId; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
