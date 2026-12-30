package com.noam.schooltrips.model;

public class RSVPRecord {

    private String rsvpId;
    private String eventId;
    private String studentId;
    private RSVPStatus status;
    private String declineReason;
    private long timestamp;

    // בנאי ריק - נדרש בהמשך עבור Firestore
    public RSVPRecord() {
    }

    public RSVPRecord(
            String rsvpId,
            String eventId,
            String studentId,
            RSVPStatus status,
            String declineReason,
            long timestamp) {
        this.rsvpId = rsvpId;
        this.eventId = eventId;
        this.studentId = studentId;
        this.status = status;
        this.declineReason = declineReason;
        this.timestamp = timestamp;
    }

    public String getRsvpId() {
        return rsvpId;
    }

    public void setRsvpId(String rsvpId) {
        this.rsvpId = rsvpId;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public RSVPStatus getStatus() {
        return status;
    }

    public void setStatus(RSVPStatus status) {
        this.status = status;
    }

    public String getDeclineReason() {
        return declineReason;
    }

    public void setDeclineReason(String declineReason) {
        this.declineReason = declineReason;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
