package com.conferencebooking.controller;

import com.conferencebooking.model.Booking;
import com.conferencebooking.service.BookingService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for booking endpoints.
 * Provides API endpoints for booking management.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    private static final Logger logger = LogManager.getLogger(BookingController.class);
    
    private final BookingService bookingService;

    /**
     * Constructor with dependency injection
     */
    public BookingController() {
        this.bookingService = new BookingService();
    }

    /**
     * Creates a new booking
     * POST /api/bookings
     * @param booking Booking data
     * @return Created booking
     */
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        try {
            logger.info("POST /api/bookings - Creating booking");
            Booking createdBooking = bookingService.createBooking(booking);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBooking);
        } catch (Exception e) {
            logger.error("Error creating booking", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Gets all bookings
     * GET /api/bookings
     * @return List of all bookings
     */
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        logger.info("GET /api/bookings - Fetching all bookings");
        List<Booking> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(bookings);
    }

    /**
     * Gets a booking by ID
     * GET /api/bookings/{id}
     * @param id Booking ID
     * @return Booking object
     */
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        logger.info("GET /api/bookings/{} - Fetching booking", id);
        Booking booking = bookingService.getBookingById(id);
        
        if (booking != null) {
            return ResponseEntity.ok(booking);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Gets bookings by user ID
     * GET /api/bookings/user/{userId}
     * @param userId User ID
     * @return List of user's bookings
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getBookingsByUserId(@PathVariable Long userId) {
        logger.info("GET /api/bookings/user/{} - Fetching user bookings", userId);
        List<Booking> bookings = bookingService.getBookingsByUserId(userId);
        return ResponseEntity.ok(bookings);
    }

    /**
     * Gets bookings by room ID
     * GET /api/bookings/room/{roomId}
     * @param roomId Room ID
     * @return List of room's bookings
     */
    @GetMapping("/room/{roomId}")
    public ResponseEntity<List<Booking>> getBookingsByRoomId(@PathVariable Long roomId) {
        logger.info("GET /api/bookings/room/{} - Fetching room bookings", roomId);
        List<Booking> bookings = bookingService.getBookingsByRoomId(roomId);
        return ResponseEntity.ok(bookings);
    }

    /**
     * Updates a booking
     * PUT /api/bookings/{id}
     * @param id Booking ID
     * @param booking Updated booking data
     * @return Updated booking
     */
    @PutMapping("/{id}")
    public ResponseEntity<Booking> updateBooking(@PathVariable Long id, @RequestBody Booking booking) {
        try {
            logger.info("PUT /api/bookings/{} - Updating booking", id);
            booking.setId(id);
            Booking updatedBooking = bookingService.updateBooking(booking);
            return ResponseEntity.ok(updatedBooking);
        } catch (Exception e) {
            logger.error("Error updating booking", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Cancels a booking
     * PUT /api/bookings/{id}/cancel
     * @param id Booking ID
     * @return Cancelled booking
     */
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Booking> cancelBooking(@PathVariable Long id) {
        try {
            logger.info("PUT /api/bookings/{}/cancel - Cancelling booking", id);
            Booking cancelledBooking = bookingService.cancelBooking(id);
            return ResponseEntity.ok(cancelledBooking);
        } catch (Exception e) {
            logger.error("Error cancelling booking", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Confirms a booking
     * PUT /api/bookings/{id}/confirm
     * @param id Booking ID
     * @return Confirmed booking
     */
    @PutMapping("/{id}/confirm")
    public ResponseEntity<Booking> confirmBooking(@PathVariable Long id) {
        try {
            logger.info("PUT /api/bookings/{}/confirm - Confirming booking", id);
            Booking confirmedBooking = bookingService.confirmBooking(id);
            return ResponseEntity.ok(confirmedBooking);
        } catch (Exception e) {
            logger.error("Error confirming booking", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Deletes a booking
     * DELETE /api/bookings/{id}
     * @param id Booking ID
     * @return No content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        logger.info("DELETE /api/bookings/{} - Deleting booking", id);
        boolean deleted = bookingService.deleteBooking(id);
        
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
