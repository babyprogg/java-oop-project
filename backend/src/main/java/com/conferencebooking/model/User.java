package com.conferencebooking.model;

import java.util.Date;

/**
 * Abstract base class representing a user in the conference room booking system.
 * Demonstrates OOP principles: Encapsulation, Abstraction, and serves as parent for inheritance.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public abstract class User {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private Date createdAt;
    private Date updatedAt;

    /**
     * Default constructor
     */
    public User() {
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    /**
     * Parameterized constructor
     * @param firstName User's first name
     * @param lastName User's last name
     * @param email User's email address
     * @param password User's password
     * @param phone User's phone number
     */
    public User(String firstName, String lastName, String email, String password, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    // Getters and Setters (Encapsulation)
    
    /**
     * Gets user ID
     * @return user ID
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets user ID
     * @param id user ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets first name
     * @return first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Sets first name
     * @param firstName first name
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Gets last name
     * @return last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Sets last name
     * @param lastName last name
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Gets email
     * @return email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets email
     * @param email email address
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets password
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets password
     * @param password password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Gets phone number
     * @return phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets phone number
     * @param phone phone number
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Gets created date
     * @return creation date
     */
    public Date getCreatedAt() {
        return createdAt;
    }

    /**
     * Sets created date
     * @param createdAt creation date
     */
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Gets updated date
     * @return last update date
     */
    public Date getUpdatedAt() {
        return updatedAt;
    }

    /**
     * Sets updated date
     * @param updatedAt last update date
     */
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    // Abstract methods (Abstraction - must be implemented by subclasses)
    
    /**
     * Abstract method to get user role
     * @return user role as string
     */
    public abstract String getRole();

    /**
     * Abstract method to get display name
     * @return formatted display name
     */
    public abstract String getDisplayName();

    /**
     * Checks if user can book rooms
     * @return true if user has booking permissions
     */
    public abstract boolean canBookRooms();

    /**
     * Gets full name of user
     * @return full name combining first and last name
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", role='" + getRole() + '\'' +
                '}';
    }
}
