// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PlaybookPresentationFields record. */
public final class PlaybookPresentationFields {
    @JsonProperty("session_number") private String sessionNumber;
    @JsonProperty("track") private String track;
    @JsonProperty("organizer") private String organizer;
    @JsonProperty("report_time") private String reportTime;
    @JsonProperty("room_access_time") private String roomAccessTime;
    @JsonProperty("audience") private String audience;
    @JsonProperty("expected_attendance") private String expectedAttendance;
    @JsonProperty("room_setup_id") private Long roomSetupId;
    @JsonProperty("session_abstract") private String sessionAbstract;
    @JsonProperty("learning_objectives") private String learningObjectives;
    @JsonProperty("av_requirements") private String avRequirements;
    @JsonProperty("material_requirements") private String materialRequirements;
    @JsonProperty("submission_deadline") private String submissionDeadline;
    @JsonProperty("rehearsal_required") private Boolean rehearsalRequired;
    @JsonProperty("speaker_preparation_notes") private String speakerPreparationNotes;
    @JsonProperty("speakers_participants") private String speakersParticipants;
    @JsonProperty("submission_portal_url") private String submissionPortalUrl;
    @JsonProperty("report_location") private String reportLocation;
    @JsonProperty("recording_audio") private Boolean recordingAudio;
    @JsonProperty("recording_video") private Boolean recordingVideo;
    @JsonProperty("recording_livestream") private Boolean recordingLivestream;
    @JsonProperty("recording_photography") private Boolean recordingPhotography;
    @JsonProperty("qa_live_audience_questions") private Boolean qaLiveAudienceQuestions;
    @JsonProperty("qa_moderated") private Boolean qaModerated;
    @JsonProperty("qa_pre_submitted") private Boolean qaPreSubmitted;
    @JsonProperty("submission_status_id") private Long submissionStatusId;
    @JsonProperty("rehearsal_status_id") private Long rehearsalStatusId;
    @JsonProperty("materials_due_date") private String materialsDueDate;
    @JsonProperty("session_format_id") private Long sessionFormatId;
    @JsonProperty("session_join_url") private String sessionJoinUrl;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getSessionNumber() { return sessionNumber; }

    /** Can be null. */
    public String getTrack() { return track; }

    /** Can be null. */
    public String getOrganizer() { return organizer; }

    /** Can be null. */
    public String getReportTime() { return reportTime; }

    /** Can be null. */
    public String getRoomAccessTime() { return roomAccessTime; }

    /** Can be null. */
    public String getAudience() { return audience; }

    /** Can be null. */
    public String getExpectedAttendance() { return expectedAttendance; }

    /** Can be null. */
    public Long getRoomSetupId() { return roomSetupId; }

    /** Can be null. */
    public String getSessionAbstract() { return sessionAbstract; }

    /** Can be null. */
    public String getLearningObjectives() { return learningObjectives; }

    /** Can be null. */
    public String getAvRequirements() { return avRequirements; }

    /** Can be null. */
    public String getMaterialRequirements() { return materialRequirements; }

    /** Can be null. */
    public String getSubmissionDeadline() { return submissionDeadline; }

    /** Can be null. */
    public Boolean getRehearsalRequired() { return rehearsalRequired; }

    /** Can be null. */
    public String getSpeakerPreparationNotes() { return speakerPreparationNotes; }

    /** Can be null. */
    public String getSpeakersParticipants() { return speakersParticipants; }

    /** Can be null. */
    public String getSubmissionPortalUrl() { return submissionPortalUrl; }

    /** Can be null. */
    public String getReportLocation() { return reportLocation; }

    /** Can be null. */
    public Boolean getRecordingAudio() { return recordingAudio; }

    /** Can be null. */
    public Boolean getRecordingVideo() { return recordingVideo; }

    /** Can be null. */
    public Boolean getRecordingLivestream() { return recordingLivestream; }

    /** Can be null. */
    public Boolean getRecordingPhotography() { return recordingPhotography; }

    /** Can be null. */
    public Boolean getQaLiveAudienceQuestions() { return qaLiveAudienceQuestions; }

    /** Can be null. */
    public Boolean getQaModerated() { return qaModerated; }

    /** Can be null. */
    public Boolean getQaPreSubmitted() { return qaPreSubmitted; }

    /** Can be null. */
    public Long getSubmissionStatusId() { return submissionStatusId; }

    /** Can be null. */
    public Long getRehearsalStatusId() { return rehearsalStatusId; }

    /** Can be null. */
    public String getMaterialsDueDate() { return materialsDueDate; }

    /** Can be null. */
    public Long getSessionFormatId() { return sessionFormatId; }

    /** Can be null. */
    public String getSessionJoinUrl() { return sessionJoinUrl; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
