package com.booking.service;

import com.booking.util.ConnectionPool;
import com.booking.model.*;
import java.sql.*;
import java.util.*;

public class DatabaseService {
    private ConnectionPool pool = ConnectionPool.getInstance();

    // ============ USER METHODS ============

    public boolean registerUser(User user) {
        String sql = "INSERT INTO users (username, password, email, full_name, role, active) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) {
                System.out.println("✗ No connection available");
                return false;
            }
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getFullName());
            stmt.setString(5, user.getRole());
            stmt.setBoolean(6, user.isActive());
            int result = stmt.executeUpdate();
            stmt.close();
            System.out.println("✓ User registered: " + user.getUsername());
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error registering user: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    public User loginUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND active = true";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) {
                System.out.println("✗ No connection available");
                return null;
            }
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setFullName(rs.getString("full_name"));
                user.setRole(rs.getString("role"));
                user.setActive(rs.getBoolean("active"));
                user.setCreatedAt(rs.getString("created_at"));
                stmt.close();
                System.out.println("✓ User logged in: " + username);
                return user;
            }
            stmt.close();
            System.out.println("✗ Login failed for user: " + username);
            return null;
        } catch (SQLException e) {
            System.out.println("✗ Error logging in user: " + e.getMessage());
            return null;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    // ============ ROOM METHODS ============

    public boolean addRoom(Room room) {
        String sql = "INSERT INTO rooms (name, location, capacity, description, equipment_list, cost_per_hour, active) VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return false;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, room.getName());
            stmt.setString(2, room.getLocation());
            stmt.setInt(3, room.getCapacity());
            stmt.setString(4, room.getDescription());
            stmt.setString(5, room.getEquipmentList());
            stmt.setDouble(6, room.getCostPerHour());
            stmt.setBoolean(7, room.isActive());
            int result = stmt.executeUpdate();
            stmt.close();
            System.out.println("✓ Room added: " + room.getName());
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error adding room: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE active = true";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return rooms;
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Room room = new Room();
                room.setId(rs.getInt("id"));
                room.setName(rs.getString("name"));
                room.setLocation(rs.getString("location"));
                room.setCapacity(rs.getInt("capacity"));
                room.setDescription(rs.getString("description"));
                room.setEquipmentList(rs.getString("equipment_list"));
                room.setCostPerHour(rs.getDouble("cost_per_hour"));
                room.setActive(rs.getBoolean("active"));
                room.setCreatedAt(rs.getString("created_at"));
                rooms.add(room);
            }
            stmt.close();
            System.out.println("✓ Retrieved " + rooms.size() + " rooms");
        } catch (SQLException e) {
            System.out.println("✗ Error getting rooms: " + e.getMessage());
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
        return rooms;
    }

    public Room getRoomById(int id) {
        String sql = "SELECT * FROM rooms WHERE id = ?";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return null;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Room room = new Room();
                room.setId(rs.getInt("id"));
                room.setName(rs.getString("name"));
                room.setLocation(rs.getString("location"));
                room.setCapacity(rs.getInt("capacity"));
                room.setDescription(rs.getString("description"));
                room.setEquipmentList(rs.getString("equipment_list"));
                room.setCostPerHour(rs.getDouble("cost_per_hour"));
                room.setActive(rs.getBoolean("active"));
                room.setCreatedAt(rs.getString("created_at"));
                stmt.close();
                return room;
            }
            stmt.close();
        } catch (SQLException e) {
            System.out.println("✗ Error getting room: " + e.getMessage());
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
        return null;
    }

    public boolean updateRoom(Room room) {
        String sql = "UPDATE rooms SET name = ?, location = ?, capacity = ?, description = ?, equipment_list = ?, cost_per_hour = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return false;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, room.getName());
            stmt.setString(2, room.getLocation());
            stmt.setInt(3, room.getCapacity());
            stmt.setString(4, room.getDescription());
            stmt.setString(5, room.getEquipmentList());
            stmt.setDouble(6, room.getCostPerHour());
            stmt.setInt(7, room.getId());
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error updating room: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    // ============ BOOKING METHODS ============

    public boolean addBooking(Booking booking) {
        String sql = "INSERT INTO bookings (user_id, room_id, start_time, end_time, purpose, attendees, equipment_requested, status, total_cost) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return false;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, booking.getUserId());
            stmt.setInt(2, booking.getRoomId());
            stmt.setTimestamp(3, Timestamp.valueOf(booking.getStartTime()));
            stmt.setTimestamp(4, Timestamp.valueOf(booking.getEndTime()));
            stmt.setString(5, booking.getPurpose());
            stmt.setInt(6, booking.getAttendees());
            stmt.setString(7, booking.getEquipmentRequested());
            stmt.setString(8, booking.getStatus());
            stmt.setDouble(9, booking.getTotalCost());
            int result = stmt.executeUpdate();
            stmt.close();
            System.out.println("✓ Booking created: " + booking.getPurpose());
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error adding booking: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings ORDER BY start_time DESC";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return bookings;
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId(rs.getInt("id"));
                booking.setUserId(rs.getInt("user_id"));
                booking.setRoomId(rs.getInt("room_id"));
                booking.setStartTime(rs.getTimestamp("start_time").toLocalDateTime());
                booking.setEndTime(rs.getTimestamp("end_time").toLocalDateTime());
                booking.setPurpose(rs.getString("purpose"));
                booking.setAttendees(rs.getInt("attendees"));
                booking.setEquipmentRequested(rs.getString("equipment_requested"));
                booking.setStatus(rs.getString("status"));
                booking.setTotalCost(rs.getDouble("total_cost"));
                booking.setNotes(rs.getString("notes"));
                booking.setCreatedAt(rs.getString("created_at"));
                bookings.add(booking);
            }
            stmt.close();
        } catch (SQLException e) {
            System.out.println("✗ Error getting bookings: " + e.getMessage());
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
        return bookings;
    }

    public List<Booking> getBookingsByUserId(int userId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE user_id = ? ORDER BY start_time DESC";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return bookings;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId(rs.getInt("id"));
                booking.setUserId(rs.getInt("user_id"));
                booking.setRoomId(rs.getInt("room_id"));
                booking.setStartTime(rs.getTimestamp("start_time").toLocalDateTime());
                booking.setEndTime(rs.getTimestamp("end_time").toLocalDateTime());
                booking.setPurpose(rs.getString("purpose"));
                booking.setAttendees(rs.getInt("attendees"));
                booking.setEquipmentRequested(rs.getString("equipment_requested"));
                booking.setStatus(rs.getString("status"));
                booking.setTotalCost(rs.getDouble("total_cost"));
                booking.setNotes(rs.getString("notes"));
                booking.setCreatedAt(rs.getString("created_at"));
                bookings.add(booking);
            }
            stmt.close();
        } catch (SQLException e) {
            System.out.println("✗ Error getting user bookings: " + e.getMessage());
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
        return bookings;
    }

    public List<Booking> getBookingsByRoomId(int roomId) {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE room_id = ? AND status != 'CANCELLED' ORDER BY start_time";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return bookings;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, roomId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId(rs.getInt("id"));
                booking.setUserId(rs.getInt("user_id"));
                booking.setRoomId(rs.getInt("room_id"));
                booking.setStartTime(rs.getTimestamp("start_time").toLocalDateTime());
                booking.setEndTime(rs.getTimestamp("end_time").toLocalDateTime());
                booking.setPurpose(rs.getString("purpose"));
                booking.setAttendees(rs.getInt("attendees"));
                booking.setEquipmentRequested(rs.getString("equipment_requested"));
                booking.setStatus(rs.getString("status"));
                booking.setTotalCost(rs.getDouble("total_cost"));
                booking.setNotes(rs.getString("notes"));
                booking.setCreatedAt(rs.getString("created_at"));
                bookings.add(booking);
            }
            stmt.close();
        } catch (SQLException e) {
            System.out.println("✗ Error getting room bookings: " + e.getMessage());
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
        return bookings;
    }

    public boolean updateBooking(Booking booking) {
        String sql = "UPDATE bookings SET start_time = ?, end_time = ?, purpose = ?, attendees = ?, equipment_requested = ?, status = ?, total_cost = ?, notes = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return false;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setTimestamp(1, Timestamp.valueOf(booking.getStartTime()));
            stmt.setTimestamp(2, Timestamp.valueOf(booking.getEndTime()));
            stmt.setString(3, booking.getPurpose());
            stmt.setInt(4, booking.getAttendees());
            stmt.setString(5, booking.getEquipmentRequested());
            stmt.setString(6, booking.getStatus());
            stmt.setDouble(7, booking.getTotalCost());
            stmt.setString(8, booking.getNotes());
            stmt.setInt(9, booking.getId());
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error updating booking: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    public boolean cancelBooking(int bookingId) {
        String sql = "UPDATE bookings SET status = 'CANCELLED' WHERE id = ?";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return false;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, bookingId);
            int result = stmt.executeUpdate();
            stmt.close();
            System.out.println("✓ Booking cancelled: ID " + bookingId);
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error cancelling booking: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    // ============ EQUIPMENT METHODS ============

    public boolean addEquipment(Equipment equipment) {
        String sql = "INSERT INTO equipment (name, description, type, room_id, available, condition) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return false;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, equipment.getName());
            stmt.setString(2, equipment.getDescription());
            stmt.setString(3, equipment.getType());
            stmt.setInt(4, equipment.getRoomId());
            stmt.setBoolean(5, equipment.isAvailable());
            stmt.setString(6, equipment.getCondition());
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error adding equipment: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    public List<Equipment> getEquipmentByRoomId(int roomId) {
        List<Equipment> equipmentList = new ArrayList<>();
        String sql = "SELECT * FROM equipment WHERE room_id = ?";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return equipmentList;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, roomId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Equipment equipment = new Equipment();
                equipment.setId(rs.getInt("id"));
                equipment.setName(rs.getString("name"));
                equipment.setDescription(rs.getString("description"));
                equipment.setType(rs.getString("type"));
                equipment.setAvailable(rs.getBoolean("available"));
                equipment.setRoomId(rs.getInt("room_id"));
                equipment.setCondition(rs.getString("condition"));
                equipment.setLastMaintenanceDate(rs.getString("last_maintenance_date"));
                equipment.setCreatedAt(rs.getString("created_at"));
                equipmentList.add(equipment);
            }
            stmt.close();
        } catch (SQLException e) {
            System.out.println("✗ Error getting equipment: " + e.getMessage());
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
        return equipmentList;
    }

    public boolean updateEquipment(Equipment equipment) {
        String sql = "UPDATE equipment SET name = ?, description = ?, type = ?, available = ?, condition = ?, last_maintenance_date = ? WHERE id = ?";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return false;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, equipment.getName());
            stmt.setString(2, equipment.getDescription());
            stmt.setString(3, equipment.getType());
            stmt.setBoolean(4, equipment.isAvailable());
            stmt.setString(5, equipment.getCondition());
            stmt.setString(6, equipment.getLastMaintenanceDate());
            stmt.setInt(7, equipment.getId());
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error updating equipment: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    // ============ NOTIFICATION METHODS ============

    public boolean addNotification(Notification notification) {
        String sql = "INSERT INTO notifications (user_id, type, subject, message, sent) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return false;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, notification.getUserId());
            stmt.setString(2, notification.getType());
            stmt.setString(3, notification.getSubject());
            stmt.setString(4, notification.getMessage());
            stmt.setBoolean(5, notification.isSent());
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error adding notification: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }

    public List<Notification> getUnsentNotifications() {
        List<Notification> notifications = new ArrayList<>();
        String sql = "SELECT * FROM notifications WHERE sent = false ORDER BY created_at";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return notifications;
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Notification notification = new Notification();
                notification.setId(rs.getInt("id"));
                notification.setUserId(rs.getInt("user_id"));
                notification.setType(rs.getString("type"));
                notification.setSubject(rs.getString("subject"));
                notification.setMessage(rs.getString("message"));
                notification.setSent(rs.getBoolean("sent"));
                notification.setSentAt(rs.getString("sent_at"));
                notification.setCreatedAt(rs.getString("created_at"));
                notifications.add(notification);
            }
            stmt.close();
        } catch (SQLException e) {
            System.out.println("✗ Error getting unsent notifications: " + e.getMessage());
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
        return notifications;
    }

    public boolean markNotificationAsSent(int notificationId) {
        String sql = "UPDATE notifications SET sent = true, sent_at = NOW() WHERE id = ?";
        Connection conn = null;
        try {
            conn = pool.getConnection();
            if (conn == null) return false;
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, notificationId);
            int result = stmt.executeUpdate();
            stmt.close();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("✗ Error marking notification as sent: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) pool.releaseConnection(conn);
        }
    }
}