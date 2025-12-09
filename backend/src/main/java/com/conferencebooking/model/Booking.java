package com.conferencebooking.model;

import java.util.Date;

/**
 * Booking class representing a conference room booking.
 * Demonstrates Encapsulation and relationships between entities.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class Booking {
    private Long id;
    private Long userId;
    private Long roomId;
    private Date startTime;
    private Date endTime;
    private String purpose;
    private int attendees;
    private String status; // PENDING, CONFIRMED, CANCELLED
    private String notes;
    private Date createdAt;
    private Date updatedAt;

    /**
     * Default constructor
     */
    public Booking() {
        this.status = "PENDING";
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    /**
     * Parameterized constructor
     * @param userId User ID who made the booking
     * @param roomId Room ID being booked
     * @param startTime Booking start time
     * @param endTime Booking end time
     * @param purpose Purpose of the booking
     * @param attendees Number of attendees
     */
    public Booking(Long userId, Long roomId, Date startTime, Date endTime, String purpose, int attendees) {
        this.userId = userId;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.purpose = purpose;
        this.attendees = attendees;
        this.status = "PENDING";
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    // Getters and Setters (Encapsulation)

    /**
     * Gets booking ID
     * @return booking ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets booking ID
     * @param id booking ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets user ID
     * @return user ID
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * Sets user ID
     * @param userId user ID
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * Gets room ID
     * @return room ID
     */
    public Long getRoomId() {
        return roomId;
    }

    /**
     * Sets room ID
     * @param roomId room ID
     */
    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    /**
     * Gets start time
     * @return start time
     */
    public Date getStartTime() {
        return startTime;
    }

    /**
     * Sets start time
     * @param startTime start time
     */
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    /**
     * Gets end time
     * @return end time
     */
    public Date getEndTime() {
        return endTime;
    }

    /**
     * Sets end time
     * @param endTime end time
     */
    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    /**
     * Gets purpose
     * @return booking purpose
     */
    public String getPurpose() {
        return purpose;
    }

    /**
     * Sets purpose
     * @param purpose booking purpose
     */
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    /**
     * Gets number of attendees
     * @return attendees count
     */
    public int getAttendees() {
        return attendees;
    }

    /**
     * Sets number of attendees
     * @param attendees attendees count
     */
    public void setAttendees(int attendees) {
        this.attendees = attendees;
    }

    /**
     * Gets booking status
     * @return booking status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Sets booking status
     * @param status booking status
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Gets booking notes
     * @return notes
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Sets booking notes
     * @param notes notes
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Gets created date
     * @return creation date
     */
    public Date getCreatedAt() {
        return createdAt;
    }

    /**
     * Sets created date
     * @param createdAt creation date
     */
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Gets updated date
     * @return last update date
     */
    public Date getUpdatedAt() {
        return updatedAt;
    }

    /**
     * Sets updated date
     * @param updatedAt last update date
     */
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    /**
     * Confirms the booking
     */
    public void confirm() {
        this.status = "CONFIRMED";
        this.updatedAt = new Date();
    }

    /**
     * Cancels the booking
     */
    public void cancel() {
        this.status = "CANCELLED";
        this.updatedAt = new Date();
    }

    /**
     * Checks if booking is confirmed
     * @return true if confirmed
     */
    public boolean isConfirmed() {
        return "CONFIRMED".equals(this.status);
    }

    /**
     * Checks if booking is cancelled
     * @return true if cancelled
     */
    public boolean isCancelled() {
        return "CANCELLED".equals(this.status);
    }

    /**
     * Calculates booking duration in hours
     * @return duration in hours
     */
    public long getDurationHours() {
        long diffMs = endTime.getTime() - startTime.getTime();
        return diffMs / (1000 * 60 * 60);
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", userId=" + userId +
                ", roomId=" + roomId +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", purpose='" + purpose + '\'' +
                ", status='" + status + '\'' +
                ", attendees=" + attendees +
                '}';
    }
}
