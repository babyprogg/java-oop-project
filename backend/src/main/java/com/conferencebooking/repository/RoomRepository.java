package com.conferencebooking.repository;

import com.conferencebooking.model.ConferenceRoom;
import com.conferencebooking.singleton.DatabaseConnection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * RoomRepository handles database operations for conference rooms.
 * Uses the DatabaseConnection Singleton for database access.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class RoomRepository {
    private static final Logger logger = LogManager.getLogger(RoomRepository.class);
    private final DatabaseConnection dbConnection;

    /**
     * Constructor initializes repository with Singleton database connection
     */
    public RoomRepository() {
        this.dbConnection = DatabaseConnection.getInstance();
        logger.info("RoomRepository initialized with Singleton database connection");
    }

    /**
     * Creates a new conference room in the database
     * @param room Conference room to create
     * @return Created room with ID
     */
    public ConferenceRoom create(ConferenceRoom room) {
        String sql = "INSERT INTO conference_rooms (name, location, capacity, description, equipment, available, image_url) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, room.getName());
            stmt.setString(2, room.getLocation());
            stmt.setInt(3, room.getCapacity());
            stmt.setString(4, room.getDescription());
            stmt.setString(5, String.join(",", room.getEquipment()));
            stmt.setBoolean(6, room.isAvailable());
            stmt.setString(7, room.getImageUrl());
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                room.setId(rs.getLong("id"));
                logger.info("Created conference room with ID: {}", room.getId());
            }
        } catch (SQLException e) {
            logger.error("Error creating conference room", e);
            throw new RuntimeException("Failed to create conference room", e);
        }
        
        return room;
    }

    /**
     * Finds a room by ID
     * @param id Room ID
     * @return ConferenceRoom object or null if not found
     */
    public ConferenceRoom findById(Long id) {
        String sql = "SELECT * FROM conference_rooms WHERE id = ?";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToRoom(rs);
            }
        } catch (SQLException e) {
            logger.error("Error finding room by ID: {}", id, e);
        }
        
        return null;
    }

    /**
     * Finds all rooms
     * @return List of all conference rooms
     */
    public List<ConferenceRoom> findAll() {
        List<ConferenceRoom> rooms = new ArrayList<>();
        String sql = "SELECT * FROM conference_rooms ORDER BY name";
        
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                rooms.add(mapResultSetToRoom(rs));
            }
            
            logger.info("Found {} conference rooms", rooms.size());
        } catch (SQLException e) {
            logger.error("Error finding all rooms", e);
        }
        
        return rooms;
    }

    /**
     * Finds available rooms
     * @return List of available conference rooms
     */
    public List<ConferenceRoom> findAvailable() {
        List<ConferenceRoom> rooms = new ArrayList<>();
        String sql = "SELECT * FROM conference_rooms WHERE available = true ORDER BY name";
        
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                rooms.add(mapResultSetToRoom(rs));
            }
        } catch (SQLException e) {
            logger.error("Error finding available rooms", e);
        }
        
        return rooms;
    }

    /**
     * Searches rooms by criteria
     * @param location Location filter (optional)
     * @param minCapacity Minimum capacity filter
     * @return List of matching rooms
     */
    public List<ConferenceRoom> search(String location, int minCapacity) {
        List<ConferenceRoom> rooms = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM conference_rooms WHERE available = true");
        
        if (location != null && !location.isEmpty()) {
            sql.append(" AND LOWER(location) LIKE ?");
        }
        if (minCapacity > 0) {
            sql.append(" AND capacity >= ?");
        }
        sql.append(" ORDER BY name");
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql.toString())) {
            int paramIndex = 1;
            
            if (location != null && !location.isEmpty()) {
                stmt.setString(paramIndex++, "%" + location.toLowerCase() + "%");
            }
            if (minCapacity > 0) {
                stmt.setInt(paramIndex, minCapacity);
            }
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                rooms.add(mapResultSetToRoom(rs));
            }
        } catch (SQLException e) {
            logger.error("Error searching rooms", e);
        }
        
        return rooms;
    }

    /**
     * Updates a conference room
     * @param room Room to update
     * @return Updated room
     */
    public ConferenceRoom update(ConferenceRoom room) {
        String sql = "UPDATE conference_rooms SET name = ?, location = ?, capacity = ?, description = ?, " +
                    "equipment = ?, available = ?, image_url = ?, updated_at = CURRENT_TIMESTAMP " +
                    "WHERE id = ?";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, room.getName());
            stmt.setString(2, room.getLocation());
            stmt.setInt(3, room.getCapacity());
            stmt.setString(4, room.getDescription());
            stmt.setString(5, String.join(",", room.getEquipment()));
            stmt.setBoolean(6, room.isAvailable());
            stmt.setString(7, room.getImageUrl());
            stmt.setLong(8, room.getId());
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                logger.info("Updated room ID: {}", room.getId());
            }
        } catch (SQLException e) {
            logger.error("Error updating room", e);
            throw new RuntimeException("Failed to update room", e);
        }
        
        return room;
    }

    /**
     * Deletes a room
     * @param id Room ID to delete
     * @return true if deleted successfully
     */
    public boolean delete(Long id) {
        String sql = "DELETE FROM conference_rooms WHERE id = ?";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setLong(1, id);
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                logger.info("Deleted room ID: {}", id);
                return true;
            }
        } catch (SQLException e) {
            logger.error("Error deleting room ID: {}", id, e);
        }
        
        return false;
    }

    /**
     * Maps a ResultSet row to a ConferenceRoom object
     * @param rs ResultSet
     * @return ConferenceRoom object
     * @throws SQLException if mapping fails
     */
    private ConferenceRoom mapResultSetToRoom(ResultSet rs) throws SQLException {
        ConferenceRoom room = new ConferenceRoom();
        room.setId(rs.getLong("id"));
        room.setName(rs.getString("name"));
        room.setLocation(rs.getString("location"));
        room.setCapacity(rs.getInt("capacity"));
        room.setDescription(rs.getString("description"));
        
        String equipmentStr = rs.getString("equipment");
        if (equipmentStr != null && !equipmentStr.isEmpty()) {
            room.setEquipment(Arrays.asList(equipmentStr.split(",")));
        }
        
        room.setAvailable(rs.getBoolean("available"));
        room.setImageUrl(rs.getString("image_url"));
        room.setCreatedAt(rs.getTimestamp("created_at"));
        room.setUpdatedAt(rs.getTimestamp("updated_at"));
        return room;
    }
}
