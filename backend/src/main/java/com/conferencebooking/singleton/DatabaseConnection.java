package com.conferencebooking.singleton;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection class implements the Singleton Design Pattern.
 * Ensures only one database connection instance exists throughout the application.
 * 
 * Design Pattern: Singleton Pattern
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class DatabaseConnection {
    private static final Logger logger = LogManager.getLogger(DatabaseConnection.class);
    
    // The single instance (Singleton)
    private static DatabaseConnection instance;
    
    // Database connection object
    private Connection connection;
    
    // Database configuration
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/conference_booking";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "password";

    /**
     * Private constructor to prevent instantiation from outside.
     * Implements Singleton pattern by making constructor private.
     */
    private DatabaseConnection() {
        try {
            logger.info("Initializing database connection...");
            Class.forName("org.postgresql.Driver");
            this.connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            logger.info("Database connection established successfully");
        } catch (ClassNotFoundException e) {
            logger.error("PostgreSQL Driver not found", e);
            throw new RuntimeException("PostgreSQL Driver not found", e);
        } catch (SQLException e) {
            logger.error("Failed to create database connection", e);
            throw new RuntimeException("Failed to create database connection", e);
        }
    }

    /**
     * Gets the single instance of DatabaseConnection (Singleton pattern).
     * Creates instance if it doesn't exist, otherwise returns existing instance.
     * Thread-safe implementation using synchronized.
     * 
     * @return The single DatabaseConnection instance
     */
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            logger.info("Creating new DatabaseConnection instance");
            instance = new DatabaseConnection();
        } else {
            logger.debug("Returning existing DatabaseConnection instance");
        }
        return instance;
    }

    /**
     * Gets the database connection
     * @return Connection object
     */
    public Connection getConnection() {
        try {
            // Check if connection is closed and reconnect if necessary
            if (connection == null || connection.isClosed()) {
                logger.warn("Connection was closed, reconnecting...");
                this.connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            }
        } catch (SQLException e) {
            logger.error("Error checking connection status", e);
        }
        return connection;
    }

    /**
     * Closes the database connection
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                logger.info("Database connection closed");
            }
        } catch (SQLException e) {
            logger.error("Error closing database connection", e);
        }
    }

    /**
     * Checks if connection is valid
     * @return true if connection is valid
     */
    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            logger.error("Error checking connection validity", e);
            return false;
        }
    }
}
