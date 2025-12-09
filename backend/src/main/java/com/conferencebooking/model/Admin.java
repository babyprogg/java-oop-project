package com.conferencebooking.model;

/**
 * Admin class representing an administrator who can manage rooms and view all bookings.
 * Demonstrates OOP principles: Inheritance (extends User), Polymorphism (overrides abstract methods).
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class Admin extends User {
    private String adminLevel;
    private boolean canManageRooms;

    /**
     * Default constructor
     */
    public Admin() {
        super();
        this.canManageRooms = true;
    }

    /**
     * Parameterized constructor
     * @param firstName Admin's first name
     * @param lastName Admin's last name
     * @param email Admin's email
     * @param password Admin's password
     * @param phone Admin's phone
     * @param adminLevel Admin's access level
     */
    public Admin(String firstName, String lastName, String email, String password, 
                String phone, String adminLevel) {
        super(firstName, lastName, email, password, phone);
        this.adminLevel = adminLevel;
        this.canManageRooms = true;
    }

    /**
     * Gets admin level
     * @return admin level
     */
    public String getAdminLevel() {
        return adminLevel;
    }

    /**
     * Sets admin level
     * @param adminLevel admin level
     */
    public void setAdminLevel(String adminLevel) {
        this.adminLevel = adminLevel;
    }

    /**
     * Checks if admin can manage rooms
     * @return true if can manage rooms
     */
    public boolean isCanManageRooms() {
        return canManageRooms;
    }

    /**
     * Sets room management permission
     * @param canManageRooms room management permission
     */
    public void setCanManageRooms(boolean canManageRooms) {
        this.canManageRooms = canManageRooms;
    }

    // Polymorphism - Override abstract methods from User
    
    /**
     * Gets role - returns "ADMIN"
     * @return role string
     */
    @Override
    public String getRole() {
        return "ADMIN";
    }

    /**
     * Gets display name - format: "FirstName LastName (Admin)"
     * @return formatted display name
     */
    @Override
    public String getDisplayName() {
        return getFullName() + " (Admin)";
    }

    /**
     * Checks if admin can book rooms - admins can book
     * @return true
     */
    @Override
    public boolean canBookRooms() {
        return true;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "id=" + getId() +
                ", name='" + getFullName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", adminLevel='" + adminLevel + '\'' +
                ", canManageRooms=" + canManageRooms +
                '}';
    }
}
