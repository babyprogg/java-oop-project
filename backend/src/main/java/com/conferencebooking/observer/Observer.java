package com.conferencebooking.observer;

import com.conferencebooking.model.Booking;

/**
 * Observer interface for the Observer Design Pattern.
 * Classes implementing this interface will be notified of booking events.
 * 
 * Design Pattern: Observer Pattern
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public interface Observer {
    /**
     * Called when a booking is created
     * @param booking The booking that was created
     */
    void onBookingCreated(Booking booking);

    /**
     * Called when a booking is updated
     * @param booking The booking that was updated
     */
    void onBookingUpdated(Booking booking);

    /**
     * Called when a booking is cancelled
     * @param booking The booking that was cancelled
     */
    void onBookingCancelled(Booking booking);
}
