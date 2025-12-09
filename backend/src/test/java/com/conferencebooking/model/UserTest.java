package com.conferencebooking.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test class for User model classes.
 * Tests OOP principles: Inheritance, Polymorphism, Encapsulation.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
class UserTest {

    /**
     * Tests Employee creation and encapsulation
     */
    @Test
    void testEmployeeCreation() {
        Employee employee = new Employee("John", "Doe", "john@example.com", 
                                        "password123", "555-1234", 
                                        "Engineering", "Software Developer", "EMP001");
        
        assertEquals("John", employee.getFirstName(), "First name should match");
        assertEquals("Doe", employee.getLastName(), "Last name should match");
        assertEquals("john@example.com", employee.getEmail(), "Email should match");
        assertEquals("Engineering", employee.getDepartment(), "Department should match");
        assertEquals("EMPLOYEE", employee.getRole(), "Role should be EMPLOYEE");
    }

    /**
     * Tests Admin creation and encapsulation
     */
    @Test
    void testAdminCreation() {
        Admin admin = new Admin("Jane", "Smith", "jane@example.com", 
                               "admin123", "555-5678", "SUPER");
        
        assertEquals("Jane", admin.getFirstName(), "First name should match");
        assertEquals("ADMIN", admin.getRole(), "Role should be ADMIN");
        assertTrue(admin.isCanManageRooms(), "Admin should be able to manage rooms");
    }

    /**
     * Tests polymorphism - getDisplayName() returns different values
     */
    @Test
    void testPolymorphicDisplayName() {
        Employee employee = new Employee("Alice", "Johnson", "alice@example.com", 
                                        "pass123", "555-1111", "HR", "Manager", "EMP002");
        Admin admin = new Admin("Bob", "Williams", "bob@example.com", 
                               "admin123", "555-2222", "STANDARD");
        
        String employeeDisplay = employee.getDisplayName();
        String adminDisplay = admin.getDisplayName();
        
        assertTrue(employeeDisplay.contains("HR"), "Employee display name should contain department");
        assertTrue(adminDisplay.contains("Admin"), "Admin display name should contain Admin");
        assertNotEquals(employeeDisplay, adminDisplay, "Display names should be different");
    }

    /**
     * Tests inheritance - both Employee and Admin extend User
     */
    @Test
    void testInheritance() {
        Employee employee = new Employee();
        Admin admin = new Admin();
        
        assertTrue(employee instanceof User, "Employee should be instance of User");
        assertTrue(admin instanceof User, "Admin should be instance of User");
        assertTrue(employee.canBookRooms(), "Employee should be able to book rooms");
        assertTrue(admin.canBookRooms(), "Admin should be able to book rooms");
    }

    /**
     * Tests getFullName() method inherited from User
     */
    @Test
    void testGetFullName() {
        Employee employee = new Employee("John", "Doe", "john@example.com", 
                                        "pass", "555-1234", "IT", "Dev", "EMP001");
        
        assertEquals("John Doe", employee.getFullName(), "Full name should combine first and last name");
    }
}
