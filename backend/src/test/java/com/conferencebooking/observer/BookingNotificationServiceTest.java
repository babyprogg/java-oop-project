package com.conferencebooking.observer;

import com.conferencebooking.model.Booking;
import com.conferencebooking.service.BookingNotificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test class for BookingNotificationService Observer pattern.
 * Tests observer attachment, detachment, and notifications.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
class BookingNotificationServiceTest {
    
    private BookingNotificationService notificationService;
    private EmailNotificationObserver emailObserver;
    private SMSNotificationObserver smsObserver;
    private Booking testBooking;

    /**
     * Sets up test fixtures before each test
     */
    @BeforeEach
    void setUp() {
        notificationService = new BookingNotificationService();
        emailObserver = new EmailNotificationObserver();
        smsObserver = new SMSNotificationObserver();
        
        // Create a test booking
        testBooking = new Booking(1L, 101L, new Date(), new Date(), "Team Meeting", 10);
        testBooking.setId(1L);
    }

    /**
     * Tests attaching observers
     */
    @Test
    void testAttachObserver() {
        notificationService.attach(emailObserver);
        notificationService.attach(smsObserver);
        
        assertEquals(2, notificationService.getObservers().size(), 
                    "Should have 2 observers attached");
    }

    /**
     * Tests detaching observers
     */
    @Test
    void testDetachObserver() {
        notificationService.attach(emailObserver);
        notificationService.attach(smsObserver);
        
        notificationService.detach(emailObserver);
        
        assertEquals(1, notificationService.getObservers().size(), 
                    "Should have 1 observer after detaching one");
    }

    /**
     * Tests notifying observers about booking creation
     */
    @Test
    void testNotifyBookingCreated() {
        notificationService.attach(emailObserver);
        notificationService.attach(smsObserver);
        
        // This should notify both observers
        assertDoesNotThrow(() -> notificationService.notifyBookingCreated(testBooking), 
                          "Notifying observers should not throw exception");
    }

    /**
     * Tests notifying observers about booking update
     */
    @Test
    void testNotifyBookingUpdated() {
        notificationService.attach(emailObserver);
        
        assertDoesNotThrow(() -> notificationService.notifyBookingUpdated(testBooking), 
                          "Notifying observers should not throw exception");
    }

    /**
     * Tests notifying observers about booking cancellation
     */
    @Test
    void testNotifyBookingCancelled() {
        notificationService.attach(smsObserver);
        
        assertDoesNotThrow(() -> notificationService.notifyBookingCancelled(testBooking), 
                          "Notifying observers should not throw exception");
    }

    /**
     * Tests that attaching same observer twice doesn't duplicate
     */
    @Test
    void testAttachDuplicateObserver() {
        notificationService.attach(emailObserver);
        notificationService.attach(emailObserver);
        
        assertEquals(1, notificationService.getObservers().size(), 
                    "Should only have 1 observer even when attached twice");
    }
}
