package com.conferencebooking.service;

import com.conferencebooking.model.ConferenceRoom;
import com.conferencebooking.repository.RoomRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

/**
 * RoomService handles business logic for conference rooms.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class RoomService {
    private static final Logger logger = LogManager.getLogger(RoomService.class);
    
    private final RoomRepository roomRepository;

    /**
     * Constructor initializes service with repository
     */
    public RoomService() {
        this.roomRepository = new RoomRepository();
        logger.info("RoomService initialized");
    }

    /**
     * Creates a new conference room
     * @param room Conference room to create
     * @return Created room
     */
    public ConferenceRoom createRoom(ConferenceRoom room) {
        logger.info("Creating conference room: {}", room.getName());
        
        if (!validateRoom(room)) {
            throw new IllegalArgumentException("Invalid room data");
        }
        
        ConferenceRoom createdRoom = roomRepository.create(room);
        logger.info("Room created successfully with ID: {}", createdRoom.getId());
        return createdRoom;
    }

    /**
     * Gets a room by ID
     * @param id Room ID
     * @return ConferenceRoom object
     */
    public ConferenceRoom getRoomById(Long id) {
        logger.debug("Fetching room by ID: {}", id);
        return roomRepository.findById(id);
    }

    /**
     * Gets all rooms
     * @return List of all conference rooms
     */
    public List<ConferenceRoom> getAllRooms() {
        logger.debug("Fetching all rooms");
        return roomRepository.findAll();
    }

    /**
     * Gets available rooms
     * @return List of available rooms
     */
    public List<ConferenceRoom> getAvailableRooms() {
        logger.debug("Fetching available rooms");
        return roomRepository.findAvailable();
    }

    /**
     * Searches rooms by criteria
     * @param location Location filter
     * @param minCapacity Minimum capacity
     * @return List of matching rooms
     */
    public List<ConferenceRoom> searchRooms(String location, int minCapacity) {
        logger.debug("Searching rooms - Location: {}, Min Capacity: {}", location, minCapacity);
        return roomRepository.search(location, minCapacity);
    }

    /**
     * Updates a conference room
     * @param room Room to update
     * @return Updated room
     */
    public ConferenceRoom updateRoom(ConferenceRoom room) {
        logger.info("Updating room ID: {}", room.getId());
        
        ConferenceRoom existingRoom = roomRepository.findById(room.getId());
        if (existingRoom == null) {
            throw new RuntimeException("Room not found");
        }
        
        if (!validateRoom(room)) {
            throw new IllegalArgumentException("Invalid room data");
        }
        
        ConferenceRoom updatedRoom = roomRepository.update(room);
        logger.info("Room updated successfully: {}", updatedRoom.getId());
        return updatedRoom;
    }

    /**
     * Deletes a room
     * @param id Room ID to delete
     * @return true if deleted successfully
     */
    public boolean deleteRoom(Long id) {
        logger.info("Deleting room ID: {}", id);
        return roomRepository.delete(id);
    }

    /**
     * Validates room data
     * @param room Room to validate
     * @return true if valid
     */
    private boolean validateRoom(ConferenceRoom room) {
        if (room.getName() == null || room.getName().trim().isEmpty()) {
            logger.error("Room name is required");
            return false;
        }
        
        if (room.getLocation() == null || room.getLocation().trim().isEmpty()) {
            logger.error("Room location is required");
            return false;
        }
        
        if (room.getCapacity() <= 0) {
            logger.error("Room capacity must be greater than 0");
            return false;
        }
        
        return true;
    }
}
