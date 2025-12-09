package com.conferencebooking.factory;

import com.conferencebooking.model.Admin;
import com.conferencebooking.model.Employee;
import com.conferencebooking.model.User;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * UserFactory creates User objects based on role using the Factory Design Pattern.
 * Provides a centralized way to create different types of users.
 * 
 * Design Pattern: Factory Pattern
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class UserFactory {
    private static final Logger logger = LogManager.getLogger(UserFactory.class);

    /**
     * Creates a User based on the specified role
     * @param role The role of the user (EMPLOYEE or ADMIN)
     * @param firstName User's first name
     * @param lastName User's last name
     * @param email User's email
     * @param password User's password
     * @param phone User's phone number
     * @param extraInfo Additional role-specific information
     * @return User object (Employee or Admin)
     * @throws IllegalArgumentException if role is invalid
     */
    public static User createUser(String role, String firstName, String lastName, 
                                  String email, String password, String phone, 
                                  String extraInfo) {
        logger.info("Creating user with role: {}", role);
        
        switch (role.toUpperCase()) {
            case "EMPLOYEE":
                String[] employeeInfo = extraInfo.split(",");
                String department = employeeInfo.length > 0 ? employeeInfo[0] : "General";
                String position = employeeInfo.length > 1 ? employeeInfo[1] : "Employee";
                String employeeId = employeeInfo.length > 2 ? employeeInfo[2] : "EMP" + System.currentTimeMillis();
                
                Employee employee = new Employee(firstName, lastName, email, password, 
                                                phone, department, position, employeeId);
                logger.info("Created Employee: {}", employee.getDisplayName());
                return employee;
                
            case "ADMIN":
                String adminLevel = extraInfo != null && !extraInfo.isEmpty() ? extraInfo : "STANDARD";
                
                Admin admin = new Admin(firstName, lastName, email, password, 
                                       phone, adminLevel);
                logger.info("Created Admin: {}", admin.getDisplayName());
                return admin;
                
            default:
                logger.error("Invalid role specified: {}", role);
                throw new IllegalArgumentException("Invalid role: " + role + ". Must be EMPLOYEE or ADMIN.");
        }
    }

    /**
     * Creates an Employee user
     * @param firstName First name
     * @param lastName Last name
     * @param email Email
     * @param password Password
     * @param phone Phone
     * @param department Department
     * @param position Position
     * @param employeeId Employee ID
     * @return Employee object
     */
    public static Employee createEmployee(String firstName, String lastName, String email, 
                                         String password, String phone, String department, 
                                         String position, String employeeId) {
        logger.info("Creating Employee: {} {}", firstName, lastName);
        return new Employee(firstName, lastName, email, password, phone, 
                          department, position, employeeId);
    }

    /**
     * Creates an Admin user
     * @param firstName First name
     * @param lastName Last name
     * @param email Email
     * @param password Password
     * @param phone Phone
     * @param adminLevel Admin level
     * @return Admin object
     */
    public static Admin createAdmin(String firstName, String lastName, String email, 
                                   String password, String phone, String adminLevel) {
        logger.info("Creating Admin: {} {}", firstName, lastName);
        return new Admin(firstName, lastName, email, password, phone, adminLevel);
    }
}
