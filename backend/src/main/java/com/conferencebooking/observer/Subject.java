package com.conferencebooking.observer;

/**
 * Subject interface for the Observer Design Pattern.
 * Defines methods for managing observers.
 * 
 * Design Pattern: Observer Pattern
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public interface Subject {
    /**
     * Attaches an observer to receive notifications
     * @param observer The observer to attach
     */
    void attach(Observer observer);

    /**
     * Detaches an observer from receiving notifications
     * @param observer The observer to detach
     */
    void detach(Observer observer);

    /**
     * Notifies all attached observers
     */
    void notifyObservers();
}
