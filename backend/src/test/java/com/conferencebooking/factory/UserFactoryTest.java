package com.conferencebooking.factory;

import com.conferencebooking.model.Admin;
import com.conferencebooking.model.Employee;
import com.conferencebooking.model.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test class for UserFactory Factory pattern.
 * Tests user creation for different roles.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
class UserFactoryTest {

    /**
     * Tests creating an Employee user
     */
    @Test
    void testCreateEmployee() {
        User user = UserFactory.createUser("EMPLOYEE", "John", "Doe", 
                                          "john@example.com", "password123", 
                                          "555-1234", "Engineering,Developer,EMP001");
        
        assertNotNull(user, "User should not be null");
        assertTrue(user instanceof Employee, "User should be an instance of Employee");
        assertEquals("EMPLOYEE", user.getRole(), "Role should be EMPLOYEE");
        assertEquals("John Doe (Engineering)", user.getDisplayName(), "Display name should match");
        assertTrue(user.canBookRooms(), "Employee should be able to book rooms");
    }

    /**
     * Tests creating an Admin user
     */
    @Test
    void testCreateAdmin() {
        User user = UserFactory.createUser("ADMIN", "Jane", "Smith", 
                                          "jane@example.com", "admin123", 
                                          "555-5678", "SUPER");
        
        assertNotNull(user, "User should not be null");
        assertTrue(user instanceof Admin, "User should be an instance of Admin");
        assertEquals("ADMIN", user.getRole(), "Role should be ADMIN");
        assertEquals("Jane Smith (Admin)", user.getDisplayName(), "Display name should match");
        assertTrue(user.canBookRooms(), "Admin should be able to book rooms");
    }

    /**
     * Tests creating user with invalid role
     */
    @Test
    void testCreateUserInvalidRole() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            UserFactory.createUser("INVALID", "Test", "User", 
                                  "test@example.com", "password", 
                                  "555-0000", "extra");
        });
        
        assertTrue(exception.getMessage().contains("Invalid role"), 
                  "Exception message should mention invalid role");
    }

    /**
     * Tests polymorphism - different implementations of getRole()
     */
    @Test
    void testPolymorphism() {
        User employee = UserFactory.createEmployee("Alice", "Johnson", "alice@example.com", 
                                                   "pass123", "555-1111", "HR", "Manager", "EMP002");
        User admin = UserFactory.createAdmin("Bob", "Williams", "bob@example.com", 
                                            "admin123", "555-2222", "STANDARD");
        
        // Polymorphism - same method, different implementations
        assertNotEquals(employee.getRole(), admin.getRole(), 
                       "Employee and Admin should have different roles");
        assertNotEquals(employee.getDisplayName(), admin.getDisplayName(), 
                       "Employee and Admin should have different display names");
    }
}
