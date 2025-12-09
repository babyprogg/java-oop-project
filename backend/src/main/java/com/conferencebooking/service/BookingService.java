package com.conferencebooking.service;

import com.conferencebooking.model.Booking;
import com.conferencebooking.observer.EmailNotificationObserver;
import com.conferencebooking.observer.SMSNotificationObserver;
import com.conferencebooking.repository.BookingRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Date;
import java.util.List;

/**
 * BookingService handles business logic for bookings.
 * Integrates the Observer pattern for notifications.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class BookingService {
    private static final Logger logger = LogManager.getLogger(BookingService.class);
    
    private final BookingRepository bookingRepository;
    private final BookingNotificationService notificationService;

    /**
     * Constructor initializes service with repository and notification observers
     */
    public BookingService() {
        this.bookingRepository = new BookingRepository();
        this.notificationService = new BookingNotificationService();
        
        // Attach observers (Observer Pattern)
        this.notificationService.attach(new EmailNotificationObserver());
        this.notificationService.attach(new SMSNotificationObserver());
        
        logger.info("BookingService initialized with notification observers");
    }

    /**
     * Creates a new booking
     * @param booking Booking to create
     * @return Created booking
     */
    public Booking createBooking(Booking booking) {
        logger.info("Creating booking for room {} from {} to {}", 
                   booking.getRoomId(), booking.getStartTime(), booking.getEndTime());
        
        // Validate booking
        if (!validateBooking(booking)) {
            throw new IllegalArgumentException("Invalid booking data");
        }
        
        // Check room availability
       if (!bookingRepository.isRoomAvailable(
        booking.getRoomId(), 
        new java.sql.Date(booking.getStartTime().getTime()), 
        new java.sql.Date(booking.getEndTime().getTime()), 
        booking.getId())) {
    throw new RuntimeException("Room is not available for the selected time");
}
        
        // Create booking
        Booking createdBooking = bookingRepository.create(booking);
        
        // Notify observers
        notificationService.notifyBookingCreated(createdBooking);
        
        logger.info("Booking created successfully with ID: {}", createdBooking.getId());
        return createdBooking;
    }

    /**
     * Gets a booking by ID
     * @param id Booking ID
     * @return Booking object
     */
    public Booking getBookingById(Long id) {
        logger.debug("Fetching booking by ID: {}", id);
        return bookingRepository.findById(id);
    }

    /**
     * Gets all bookings
     * @return List of all bookings
     */
    public List<Booking> getAllBookings() {
        logger.debug("Fetching all bookings");
        return bookingRepository.findAll();
    }

    /**
     * Gets bookings by user ID
     * @param userId User ID
     * @return List of user's bookings
     */
    public List<Booking> getBookingsByUserId(Long userId) {
        logger.debug("Fetching bookings for user ID: {}", userId);
        return bookingRepository.findByUserId(userId);
    }

    /**
     * Gets bookings by room ID
     * @param roomId Room ID
     * @return List of room's bookings
     */
    public List<Booking> getBookingsByRoomId(Long roomId) {
        logger.debug("Fetching bookings for room ID: {}", roomId);
        return bookingRepository.findByRoomId(roomId);
    }

    /**
     * Updates a booking
     * @param booking Booking to update
     * @return Updated booking
     */
    public Booking updateBooking(Booking booking) {
        logger.info("Updating booking ID: {}", booking.getId());
        
        // Validate booking exists
        Booking existingBooking = bookingRepository.findById(booking.getId());
        if (existingBooking == null) {
            throw new RuntimeException("Booking not found");
        }
        
        // Check room availability (excluding current booking)
       if (!bookingRepository.isRoomAvailable(
        booking.getRoomId(), 
        new java.sql.Date(booking.getStartTime().getTime()), 
        new java.sql.Date(booking.getEndTime().getTime()), 
        booking.getId())) {
    throw new RuntimeException("Room is not available for the selected time");
}
        
        // Update booking
        Booking updatedBooking = bookingRepository.update(booking);
        
        // Notify observers
        notificationService.notifyBookingUpdated(updatedBooking);
        
        logger.info("Booking updated successfully: {}", updatedBooking.getId());
        return updatedBooking;
    }

    /**
     * Cancels a booking
     * @param id Booking ID to cancel
     * @return Cancelled booking
     */
    public Booking cancelBooking(Long id) {
        logger.info("Cancelling booking ID: {}", id);
        
        Booking booking = bookingRepository.findById(id);
        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }
        
        booking.cancel();
        Booking cancelledBooking = bookingRepository.update(booking);
        
        // Notify observers
        notificationService.notifyBookingCancelled(cancelledBooking);
        
        logger.info("Booking cancelled successfully: {}", id);
        return cancelledBooking;
    }

    /**
     * Confirms a booking
     * @param id Booking ID to confirm
     * @return Confirmed booking
     */
    public Booking confirmBooking(Long id) {
        logger.info("Confirming booking ID: {}", id);
        
        Booking booking = bookingRepository.findById(id);
        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }
        
        booking.confirm();
        Booking confirmedBooking = bookingRepository.update(booking);
        
        logger.info("Booking confirmed successfully: {}", id);
        return confirmedBooking;
    }

    /**
     * Deletes a booking
     * @param id Booking ID to delete
     * @return true if deleted successfully
     */
    public boolean deleteBooking(Long id) {
        logger.info("Deleting booking ID: {}", id);
        return bookingRepository.delete(id);
    }

    /**
     * Validates booking data
     * @param booking Booking to validate
     * @return true if valid
     */
    private boolean validateBooking(Booking booking) {
        if (booking.getUserId() == null || booking.getRoomId() == null) {
            logger.error("User ID or Room ID is null");
            return false;
        }
        
        if (booking.getStartTime() == null || booking.getEndTime() == null) {
            logger.error("Start time or End time is null");
            return false;
        }
        
        if (booking.getStartTime().after(booking.getEndTime())) {
            logger.error("Start time is after end time");
            return false;
        }
        
        if (booking.getStartTime().before(new Date())) {
            logger.error("Start time is in the past");
            return false;
        }
        
        if (booking.getAttendees() <= 0) {
            logger.error("Attendees must be greater than 0");
            return false;
        }
        
        return true;
    }
}
