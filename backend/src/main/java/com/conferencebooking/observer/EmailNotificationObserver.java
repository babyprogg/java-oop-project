package com.conferencebooking.observer;

import com.conferencebooking.model.Booking;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Email notification observer that sends email notifications for booking events.
 * Implements the Observer interface from the Observer Design Pattern.
 * 
 * Design Pattern: Observer Pattern (Concrete Observer)
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class EmailNotificationObserver implements Observer {
    private static final Logger logger = LogManager.getLogger(EmailNotificationObserver.class);

    /**
     * Sends email notification when booking is created
     * @param booking The booking that was created
     */
    @Override
    public void onBookingCreated(Booking booking) {
        logger.info("Sending email notification for new booking: {}", booking.getId());
        sendEmail(booking, "Booking Confirmation", 
                 "Your conference room booking has been created successfully.");
    }

    /**
     * Sends email notification when booking is updated
     * @param booking The booking that was updated
     */
    @Override
    public void onBookingUpdated(Booking booking) {
        logger.info("Sending email notification for updated booking: {}", booking.getId());
        sendEmail(booking, "Booking Updated", 
                 "Your conference room booking has been updated.");
    }

    /**
     * Sends email notification when booking is cancelled
     * @param booking The booking that was cancelled
     */
    @Override
    public void onBookingCancelled(Booking booking) {
        logger.info("Sending email notification for cancelled booking: {}", booking.getId());
        sendEmail(booking, "Booking Cancelled", 
                 "Your conference room booking has been cancelled.");
    }

    /**
     * Simulates sending an email (in production, would integrate with email service)
     * @param booking The booking
     * @param subject Email subject
     * @param message Email message
     */
    private void sendEmail(Booking booking, String subject, String message) {
        // In production, integrate with email service (SendGrid, AWS SES, etc.)
        logger.info("EMAIL SENT - Subject: {}, Message: {}, Booking ID: {}", 
                   subject, message, booking.getId());
    }
}
