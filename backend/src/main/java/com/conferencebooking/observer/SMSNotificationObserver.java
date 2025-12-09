package com.conferencebooking.observer;

import com.conferencebooking.model.Booking;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * SMS notification observer that sends SMS notifications for booking events.
 * Implements the Observer interface from the Observer Design Pattern.
 * 
 * Design Pattern: Observer Pattern (Concrete Observer)
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class SMSNotificationObserver implements Observer {
    private static final Logger logger = LogManager.getLogger(SMSNotificationObserver.class);

    /**
     * Sends SMS notification when booking is created
     * @param booking The booking that was created
     */
    @Override
    public void onBookingCreated(Booking booking) {
        logger.info("Sending SMS notification for new booking: {}", booking.getId());
        sendSMS(booking, "Your conference room booking #" + booking.getId() + " has been confirmed.");
    }

    /**
     * Sends SMS notification when booking is updated
     * @param booking The booking that was updated
     */
    @Override
    public void onBookingUpdated(Booking booking) {
        logger.info("Sending SMS notification for updated booking: {}", booking.getId());
        sendSMS(booking, "Your conference room booking #" + booking.getId() + " has been updated.");
    }

    /**
     * Sends SMS notification when booking is cancelled
     * @param booking The booking that was cancelled
     */
    @Override
    public void onBookingCancelled(Booking booking) {
        logger.info("Sending SMS notification for cancelled booking: {}", booking.getId());
        sendSMS(booking, "Your conference room booking #" + booking.getId() + " has been cancelled.");
    }

    /**
     * Simulates sending an SMS (in production, would integrate with SMS service)
     * @param booking The booking
     * @param message SMS message
     */
    private void sendSMS(Booking booking, String message) {
        // In production, integrate with SMS service (Twilio, AWS SNS, etc.)
        logger.info("SMS SENT - Message: {}, Booking ID: {}", message, booking.getId());
    }
}
