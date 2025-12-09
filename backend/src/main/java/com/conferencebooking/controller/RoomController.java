package com.conferencebooking.controller;

import com.conferencebooking.model.ConferenceRoom;
import com.conferencebooking.service.RoomService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for conference room endpoints.
 * Provides API endpoints for room management.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
public class RoomController {
    private static final Logger logger = LogManager.getLogger(RoomController.class);
    
    private final RoomService roomService;

    /**
     * Constructor with dependency injection
     */
    public RoomController() {
        this.roomService = new RoomService();
    }

    /**
     * Creates a new conference room
     * POST /api/rooms
     * @param room Room data
     * @return Created room
     */
    @PostMapping
    public ResponseEntity<ConferenceRoom> createRoom(@RequestBody ConferenceRoom room) {
        try {
            logger.info("POST /api/rooms - Creating room");
            ConferenceRoom createdRoom = roomService.createRoom(room);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdRoom);
        } catch (Exception e) {
            logger.error("Error creating room", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Gets all rooms
     * GET /api/rooms
     * @return List of all rooms
     */
    @GetMapping
    public ResponseEntity<List<ConferenceRoom>> getAllRooms() {
        logger.info("GET /api/rooms - Fetching all rooms");
        List<ConferenceRoom> rooms = roomService.getAllRooms();
        return ResponseEntity.ok(rooms);
    }

    /**
     * Gets a room by ID
     * GET /api/rooms/{id}
     * @param id Room ID
     * @return ConferenceRoom object
     */
    @GetMapping("/{id}")
    public ResponseEntity<ConferenceRoom> getRoomById(@PathVariable Long id) {
        logger.info("GET /api/rooms/{} - Fetching room", id);
        ConferenceRoom room = roomService.getRoomById(id);
        
        if (room != null) {
            return ResponseEntity.ok(room);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Gets available rooms
     * GET /api/rooms/available
     * @return List of available rooms
     */
    @GetMapping("/available")
    public ResponseEntity<List<ConferenceRoom>> getAvailableRooms() {
        logger.info("GET /api/rooms/available - Fetching available rooms");
        List<ConferenceRoom> rooms = roomService.getAvailableRooms();
        return ResponseEntity.ok(rooms);
    }

    /**
     * Searches rooms
     * GET /api/rooms/search?location={location}&capacity={capacity}
     * @param location Location filter
     * @param capacity Minimum capacity
     * @return List of matching rooms
     */
    @GetMapping("/search")
    public ResponseEntity<List<ConferenceRoom>> searchRooms(
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "0") int capacity) {
        logger.info("GET /api/rooms/search - Location: {}, Capacity: {}", location, capacity);
        List<ConferenceRoom> rooms = roomService.searchRooms(location, capacity);
        return ResponseEntity.ok(rooms);
    }

    /**
     * Updates a room
     * PUT /api/rooms/{id}
     * @param id Room ID
     * @param room Updated room data
     * @return Updated room
     */
    @PutMapping("/{id}")
    public ResponseEntity<ConferenceRoom> updateRoom(@PathVariable Long id, @RequestBody ConferenceRoom room) {
        try {
            logger.info("PUT /api/rooms/{} - Updating room", id);
            room.setId(id);
            ConferenceRoom updatedRoom = roomService.updateRoom(room);
            return ResponseEntity.ok(updatedRoom);
        } catch (Exception e) {
            logger.error("Error updating room", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Deletes a room
     * DELETE /api/rooms/{id}
     * @param id Room ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        logger.info("DELETE /api/rooms/{} - Deleting room", id);
        boolean deleted = roomService.deleteRoom(id);
        
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
