package com.noam.schooltrips.model;

import java.util.List;

public class TripEvent {

    private String eventId;
    private String title;
    private String description;
    private String locationName;
    private double latitude;
    private double longitude;
    private long eventTimestamp;
    private List<String> equipmentList;
    private List<String> chaperoneTeachers;
    private String imageUrl;

    // בנאי ריק - נדרש בהמשך עבור Firestore
    public TripEvent() {
    }

    public TripEvent(
            String eventId,
            String title,
            String description,
            String locationName,
            double latitude,
            double longitude,
            long eventTimestamp,
            List<String> equipmentList,
            List<String> chaperoneTeachers,
            String imageUrl) {
        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.locationName = locationName;
        this.latitude = latitude;
        this.longitude = longitude;
        this.eventTimestamp = eventTimestamp;
        this.equipmentList = equipmentList;
        this.chaperoneTeachers = chaperoneTeachers;
        this.imageUrl = imageUrl;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public long getEventTimestamp() {
        return eventTimestamp;
    }

    public void setEventTimestamp(long eventTimestamp) {
        this.eventTimestamp = eventTimestamp;
    }

    public List<String> getEquipmentList() {
        return equipmentList;
    }

    public void setEquipmentList(List<String> equipmentList) {
        this.equipmentList = equipmentList;
    }

    public List<String> getChaperoneTeachers() {
        return chaperoneTeachers;
    }

    public void setChaperoneTeachers(List<String> chaperoneTeachers) {
        this.chaperoneTeachers = chaperoneTeachers;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
