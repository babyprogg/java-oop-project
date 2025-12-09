package com.conferencebooking.model;

/**
 * Employee class representing a regular employee who can book conference rooms.
 * Demonstrates OOP principles: Inheritance (extends User), Polymorphism (overrides abstract methods).
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class Employee extends User {
    private String department;
    private String position;
    private String employeeId;

    /**
     * Default constructor
     */
    public Employee() {
        super();
    }

    /**
     * Parameterized constructor
     * @param firstName Employee's first name
     * @param lastName Employee's last name
     * @param email Employee's email
     * @param password Employee's password
     * @param phone Employee's phone
     * @param department Employee's department
     * @param position Employee's position
     * @param employeeId Employee's ID
     */
    public Employee(String firstName, String lastName, String email, String password, 
                   String phone, String department, String position, String employeeId) {
        super(firstName, lastName, email, password, phone);
        this.department = department;
        this.position = position;
        this.employeeId = employeeId;
    }

    /**
     * Gets department
     * @return department name
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets department
     * @param department department name
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Gets position
     * @return position title
     */
    public String getPosition() {
        return position;
    }

    /**
     * Sets position
     * @param position position title
     */
    public void setPosition(String position) {
        this.position = position;
    }

    /**
     * Gets employee ID
     * @return employee ID
     */
    public String getEmployeeId() {
        return employeeId;
    }

    /**
     * Sets employee ID
     * @param employeeId employee ID
     */
    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    // Polymorphism - Override abstract methods from User
    
    /**
     * Gets role - returns "EMPLOYEE"
     * @return role string
     */
    @Override
    public String getRole() {
        return "EMPLOYEE";
    }

    /**
     * Gets display name - format: "FirstName LastName (Department)"
     * @return formatted display name
     */
    @Override
    public String getDisplayName() {
        return getFullName() + " (" + department + ")";
    }

    /**
     * Checks if employee can book rooms - employees can book
     * @return true
     */
    @Override
    public boolean canBookRooms() {
        return true;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + getId() +
                ", name='" + getFullName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                ", employeeId='" + employeeId + '\'' +
                '}';
    }
}
