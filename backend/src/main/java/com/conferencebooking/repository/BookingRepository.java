package com.conferencebooking.repository;

import com.conferencebooking.model.Booking;
import com.conferencebooking.singleton.DatabaseConnection;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * BookingRepository handles database operations for bookings.
 * Uses the DatabaseConnection Singleton for database access.
 * 
 * @author Conference Booking Team
 * @version 1.0
 * @since 2025-01-21
 */
public class BookingRepository {
    private static final Logger logger = LogManager.getLogger(BookingRepository.class);
    private final DatabaseConnection dbConnection;

    /**
     * Constructor initializes repository with Singleton database connection
     */
    public BookingRepository() {
        this.dbConnection = DatabaseConnection.getInstance();
        logger.info("BookingRepository initialized with Singleton database connection");
    }

    /**
     * Creates a new booking in the database
     * @param booking Booking to create
     * @return Created booking with ID
     */
    public Booking create(Booking booking) {
        String sql = "INSERT INTO bookings (user_id, room_id, start_time, end_time, purpose, attendees, status, notes) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setLong(1, booking.getUserId());
            stmt.setLong(2, booking.getRoomId());
            stmt.setTimestamp(3, new Timestamp(booking.getStartTime().getTime()));
            stmt.setTimestamp(4, new Timestamp(booking.getEndTime().getTime()));
            stmt.setString(5, booking.getPurpose());
            stmt.setInt(6, booking.getAttendees());
            stmt.setString(7, booking.getStatus());
            stmt.setString(8, booking.getNotes());
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                booking.setId(rs.getLong("id"));
                logger.info("Created booking with ID: {}", booking.getId());
            }
        } catch (SQLException e) {
            logger.error("Error creating booking", e);
            throw new RuntimeException("Failed to create booking", e);
        }
        
        return booking;
    }

    /**
     * Finds a booking by ID
     * @param id Booking ID
     * @return Booking object or null if not found
     */
    public Booking findById(Long id) {
        String sql = "SELECT * FROM bookings WHERE id = ?";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToBooking(rs);
            }
        } catch (SQLException e) {
            logger.error("Error finding booking by ID: {}", id, e);
        }
        
        return null;
    }

    /**
     * Finds all bookings
     * @return List of all bookings
     */
    public List<Booking> findAll() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings ORDER BY start_time DESC";
        
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                bookings.add(mapResultSetToBooking(rs));
            }
            
            logger.info("Found {} bookings", bookings.size());
        } catch (SQLException e) {
            logger.error("Error finding all bookings", e);
        }
        
        return bookings;
    }

    /**
     * Finds bookings by user ID
     * @param userId User ID
     * @return List of user's bookings
     */
    public List<Booking> findByUserId(Long userId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE user_id = ? ORDER BY start_time DESC";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setLong(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                bookings.add(mapResultSetToBooking(rs));
            }
        } catch (SQLException e) {
            logger.error("Error finding bookings by user ID: {}", userId, e);
        }
        
        return bookings;
    }

    /**
     * Finds bookings by room ID
     * @param roomId Room ID
     * @return List of room's bookings
     */
    public List<Booking> findByRoomId(Long roomId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE room_id = ? ORDER BY start_time";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setLong(1, roomId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                bookings.add(mapResultSetToBooking(rs));
            }
        } catch (SQLException e) {
            logger.error("Error finding bookings by room ID: {}", roomId, e);
        }
        
        return bookings;
    }

    /**
     * Updates a booking
     * @param booking Booking to update
     * @return Updated booking
     */
    public Booking update(Booking booking) {
        String sql = "UPDATE bookings SET user_id = ?, room_id = ?, start_time = ?, end_time = ?, " +
                    "purpose = ?, attendees = ?, status = ?, notes = ?, updated_at = CURRENT_TIMESTAMP " +
                    "WHERE id = ?";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setLong(1, booking.getUserId());
            stmt.setLong(2, booking.getRoomId());
            stmt.setTimestamp(3, new Timestamp(booking.getStartTime().getTime()));
            stmt.setTimestamp(4, new Timestamp(booking.getEndTime().getTime()));
            stmt.setString(5, booking.getPurpose());
            stmt.setInt(6, booking.getAttendees());
            stmt.setString(7, booking.getStatus());
            stmt.setString(8, booking.getNotes());
            stmt.setLong(9, booking.getId());
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                logger.info("Updated booking ID: {}", booking.getId());
            }
        } catch (SQLException e) {
            logger.error("Error updating booking", e);
            throw new RuntimeException("Failed to update booking", e);
        }
        
        return booking;
    }

    /**
     * Deletes a booking
     * @param id Booking ID to delete
     * @return true if deleted successfully
     */
    public boolean delete(Long id) {
        String sql = "DELETE FROM bookings WHERE id = ?";
        
        try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
            stmt.setLong(1, id);
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                logger.info("Deleted booking ID: {}", id);
                return true;
            }
        } catch (SQLException e) {
            logger.error("Error deleting booking ID: {}", id, e);
        }
        
        return false;
    }

    /**
     * Checks if a room is available for the given time period
     * @param roomId Room ID
     * @param startTime Start time
     * @param endTime End time
     * @param excludeBookingId Booking ID to exclude (for updates)
     * @return true if room is available
     */
    public boolean isRoomAvailable(Long roomId, Date startTime, Date endTime, Long excludeBookingId) {
    String sql = "SELECT COUNT(*) FROM bookings WHERE room_id = ? AND status != 'CANCELLED' " +
                "AND start_time < ? AND end_time > ?";
    
    if (excludeBookingId != null) {
        sql += " AND id != ?";
    }
    
    try (PreparedStatement stmt = dbConnection.getConnection().prepareStatement(sql)) {
        stmt.setLong(1, roomId);
        stmt.setTimestamp(2, new Timestamp(endTime.getTime()));   // Use endTime, not date2
        stmt.setTimestamp(3, new Timestamp(startTime.getTime())); // Use startTime, not date
        
        if (excludeBookingId != null) {
            stmt.setLong(4, excludeBookingId);
        }
        
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) == 0;
        }
    } catch (SQLException e) {
        logger.error("Error checking room availability", e);
    }
    
    return false;
}

    /**
     * Maps a ResultSet row to a Booking object
     * @param rs ResultSet
     * @return Booking object
     * @throws SQLException if mapping fails
     */
    private Booking mapResultSetToBooking(ResultSet rs) throws SQLException {
        Booking booking = new Booking();
        booking.setId(rs.getLong("id"));
        booking.setUserId(rs.getLong("user_id"));
        booking.setRoomId(rs.getLong("room_id"));
        booking.setStartTime(rs.getTimestamp("start_time"));
        booking.setEndTime(rs.getTimestamp("end_time"));
        booking.setPurpose(rs.getString("purpose"));
        booking.setAttendees(rs.getInt("attendees"));
        booking.setStatus(rs.getString("status"));
        booking.setNotes(rs.getString("notes"));
        booking.setCreatedAt(rs.getTimestamp("created_at"));
        booking.setUpdatedAt(rs.getTimestamp("updated_at"));
        return booking;
    }

    public boolean isRoomAvailable(Long roomId, Date startTime, Date endTime,
            Object excludeBookingId) {
        throw new UnsupportedOperationException("Unimplemented method 'isRoomAvailable'");
    }
}
