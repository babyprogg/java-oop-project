package com.conferencebooking;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class for Conference Room Booking System.
 * Entry point for the application.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
@SpringBootApplication
public class ConferenceBookingApplication {
    private static final Logger logger = LogManager.getLogger(ConferenceBookingApplication.class);

    /**
     * Main method - application entry point
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        logger.info("Starting Conference Room Booking System Application...");
        SpringApplication.run(ConferenceBookingApplication.class, args);
        logger.info("Conference Room Booking System Application started successfully");
    }
}
