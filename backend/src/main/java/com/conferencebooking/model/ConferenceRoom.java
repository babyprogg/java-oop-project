package com.conferencebooking.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * ConferenceRoom class representing a bookable conference room.
 * Demonstrates Encapsulation with private fields and public getters/setters.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class ConferenceRoom {
    private Long id;
    private String name;
    private String location;
    private int capacity;
    private String description;
    private List<String> equipment;
    private boolean available;
    private String imageUrl;
    private Date createdAt;
    private Date updatedAt;

    /**
     * Default constructor
     */
    public ConferenceRoom() {
        this.equipment = new ArrayList<>();
        this.available = true;
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    /**
     * Parameterized constructor
     * @param name Room name
     * @param location Room location
     * @param capacity Room capacity
     * @param description Room description
     * @param equipment List of available equipment
     */
    public ConferenceRoom(String name, String location, int capacity, String description, List<String> equipment) {
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.description = description;
        this.equipment = equipment != null ? equipment : new ArrayList<>();
        this.available = true;
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    // Getters and Setters (Encapsulation)

    /**
     * Gets room ID
     * @return room ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets room ID
     * @param id room ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets room name
     * @return room name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets room name
     * @param name room name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets room location
     * @return room location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Sets room location
     * @param location room location
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Gets room capacity
     * @return room capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Sets room capacity
     * @param capacity room capacity
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Gets room description
     * @return room description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets room description
     * @param description room description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets equipment list
     * @return list of equipment
     */
    public List<String> getEquipment() {
        return equipment;
    }

    /**
     * Sets equipment list
     * @param equipment list of equipment
     */
    public void setEquipment(List<String> equipment) {
        this.equipment = equipment;
    }

    /**
     * Checks if room is available
     * @return true if available
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Sets room availability
     * @param available availability status
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Gets room image URL
     * @return image URL
     */
    public String getImageUrl() {
        return imageUrl;
    }

    /**
     * Sets room image URL
     * @param imageUrl image URL
     */
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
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
     * Adds equipment to the room
     * @param equipmentItem equipment to add
     */
    public void addEquipment(String equipmentItem) {
        if (!this.equipment.contains(equipmentItem)) {
            this.equipment.add(equipmentItem);
        }
    }

    /**
     * Removes equipment from the room
     * @param equipmentItem equipment to remove
     */
    public void removeEquipment(String equipmentItem) {
        this.equipment.remove(equipmentItem);
    }

    /**
     * Gets formatted equipment string
     * @return comma-separated equipment list
     */
    public String getEquipmentString() {
        return String.join(", ", equipment);
    }

    @Override
    public String toString() {
        return "ConferenceRoom{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", capacity=" + capacity +
                ", available=" + available +
                ", equipment=" + equipment +
                '}';
    }
}
