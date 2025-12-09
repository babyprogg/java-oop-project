package com.conferencebooking.singleton;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test class for DatabaseConnection Singleton pattern.
 * Tests that only one instance of DatabaseConnection exists.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
class DatabaseConnectionTest {

    /**
     * Tests that getInstance returns the same instance (Singleton behavior)
     */
    @Test
    void testSingletonInstance() {
        DatabaseConnection instance1 = DatabaseConnection.getInstance();
        DatabaseConnection instance2 = DatabaseConnection.getInstance();
        
        assertNotNull(instance1, "First instance should not be null");
        assertNotNull(instance2, "Second instance should not be null");
        assertSame(instance1, instance2, "Both instances should be the same (Singleton)");
    }

    /**
     * Tests that the connection is valid
     */
    @Test
    void testConnectionIsValid() {
        DatabaseConnection dbConnection = DatabaseConnection.getInstance();
        assertTrue(dbConnection.isConnected(), "Database connection should be valid");
    }

    /**
     * Tests that getConnection returns a non-null connection
     */
    @Test
    void testGetConnection() {
        DatabaseConnection dbConnection = DatabaseConnection.getInstance();
        assertNotNull(dbConnection.getConnection(), "Connection object should not be null");
    }
}
