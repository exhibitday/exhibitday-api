// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
public final class EventsPlaybookActivitiesPresentationInput extends RequestValues {
    /** Session Number. Optional text, up to 100 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput sessionNumber(String value) { put("session_number", value); return this; }

    /** Track. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput track(String value) { put("track", value); return this; }

    /** Organizer. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput organizer(String value) { put("organizer", value); return this; }

    /** Report Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput reportTime(String value) { put("report_time", value); return this; }

    /** Room Access Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput roomAccessTime(String value) { put("room_access_time", value); return this; }

    /** Audience. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput audience(String value) { put("audience", value); return this; }

    /** Expected Attendance. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput expectedAttendance(String value) { put("expected_attendance", value); return this; }

    /** Room Setup. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesPresentationInput roomSetupId(Long value) { put("room_setup_id", value); return this; }

    public EventsPlaybookActivitiesPresentationInput roomSetupId(long value) { put("room_setup_id", value); return this; }

    /** Session Abstract. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesPresentationInput sessionAbstract(String value) { put("session_abstract", value); return this; }

    /** Learning Objectives. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesPresentationInput learningObjectives(String value) { put("learning_objectives", value); return this; }

    /** A/V Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesPresentationInput avRequirements(String value) { put("av_requirements", value); return this; }

    /** Material Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesPresentationInput materialRequirements(String value) { put("material_requirements", value); return this; }

    /** Submission Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput submissionDeadline(String value) { put("submission_deadline", value); return this; }

    /** Submission Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput submissionDeadline(LocalDate value) { put("submission_deadline", value); return this; }

    /** Rehearsal Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput rehearsalRequired(Boolean value) { put("rehearsal_required", value); return this; }

    /** Speaker Preparation Notes. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesPresentationInput speakerPreparationNotes(String value) { put("speaker_preparation_notes", value); return this; }

    /** Speakers Participants. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesPresentationInput speakersParticipants(String value) { put("speakers_participants", value); return this; }

    /** Submission Portal Link. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput submissionPortalUrl(String value) { put("submission_portal_url", value); return this; }

    /** Report Location. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput reportLocation(String value) { put("report_location", value); return this; }

    /** Recording Audio. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput recordingAudio(Boolean value) { put("recording_audio", value); return this; }

    /** Recording Video. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput recordingVideo(Boolean value) { put("recording_video", value); return this; }

    /** Recording Livestream. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput recordingLivestream(Boolean value) { put("recording_livestream", value); return this; }

    /** Recording Photography. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput recordingPhotography(Boolean value) { put("recording_photography", value); return this; }

    /** Q&amp;A Live Audience Questions. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput qaLiveAudienceQuestions(Boolean value) { put("qa_live_audience_questions", value); return this; }

    /** Q&amp;A Moderated. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput qaModerated(Boolean value) { put("qa_moderated", value); return this; }

    /** Q&amp;A Pre Submitted. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput qaPreSubmitted(Boolean value) { put("qa_pre_submitted", value); return this; }

    /** Submission Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesPresentationInput submissionStatusId(Long value) { put("submission_status_id", value); return this; }

    public EventsPlaybookActivitiesPresentationInput submissionStatusId(long value) { put("submission_status_id", value); return this; }

    /** Rehearsal Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesPresentationInput rehearsalStatusId(Long value) { put("rehearsal_status_id", value); return this; }

    public EventsPlaybookActivitiesPresentationInput rehearsalStatusId(long value) { put("rehearsal_status_id", value); return this; }

    /** Materials Due Date. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput materialsDueDate(String value) { put("materials_due_date", value); return this; }

    /** Materials Due Date. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput materialsDueDate(LocalDate value) { put("materials_due_date", value); return this; }

    /** Session Format. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesPresentationInput sessionFormatId(Long value) { put("session_format_id", value); return this; }

    public EventsPlaybookActivitiesPresentationInput sessionFormatId(long value) { put("session_format_id", value); return this; }

    /** Session Join Link. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesPresentationInput sessionJoinUrl(String value) { put("session_join_url", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesPresentationInput clear(String name) { put(name, null); return this; }
}
