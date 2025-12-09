package com.conferencebooking.service;

import com.conferencebooking.model.Booking;
import com.conferencebooking.observer.Observer;
import com.conferencebooking.observer.Subject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

/**
 * BookingNotificationService manages booking notifications using the Observer pattern.
 * Acts as the Subject in the Observer Design Pattern.
 * 
 * Design Pattern: Observer Pattern (Concrete Subject)
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class BookingNotificationService implements Subject {
    private static final Logger logger = LogManager.getLogger(BookingNotificationService.class);
    
    private List<Observer> observers;
    private Booking currentBooking;
    private String eventType;

    /**
     * Constructor initializes the observers list
     */
    public BookingNotificationService() {
        this.observers = new ArrayList<>();
    }

    /**
     * Attaches an observer to receive notifications
     * @param observer The observer to attach
     */
    @Override
    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            logger.info("Observer attached: {}", observer.getClass().getSimpleName());
        }
    }

    /**
     * Detaches an observer from receiving notifications
     * @param observer The observer to detach
     */
    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
        logger.info("Observer detached: {}", observer.getClass().getSimpleName());
    }

    /**
     * Notifies all attached observers based on event type
     */
    @Override
    public void notifyObservers() {
        logger.info("Notifying {} observers for event: {}", observers.size(), eventType);
        
        for (Observer observer : observers) {
            switch (eventType) {
                case "CREATED":
                    observer.onBookingCreated(currentBooking);
                    break;
                case "UPDATED":
                    observer.onBookingUpdated(currentBooking);
                    break;
                case "CANCELLED":
                    observer.onBookingCancelled(currentBooking);
                    break;
                default:
                    logger.warn("Unknown event type: {}", eventType);
            }
        }
    }

    /**
     * Notifies observers about a new booking
     * @param booking The booking that was created
     */
    public void notifyBookingCreated(Booking booking) {
        this.currentBooking = booking;
        this.eventType = "CREATED";
        notifyObservers();
    }

    /**
     * Notifies observers about an updated booking
     * @param booking The booking that was updated
     */
    public void notifyBookingUpdated(Booking booking) {
        this.currentBooking = booking;
        this.eventType = "UPDATED";
        notifyObservers();
    }

    /**
     * Notifies observers about a cancelled booking
     * @param booking The booking that was cancelled
     */
    public void notifyBookingCancelled(Booking booking) {
        this.currentBooking = booking;
        this.eventType = "CANCELLED";
        notifyObservers();
    }

    /**
     * Gets the list of observers
     * @return list of observers
     */
    public List<Observer> getObservers() {
        return observers;
    }
}
