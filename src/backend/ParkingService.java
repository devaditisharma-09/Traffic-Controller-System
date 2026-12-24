package backend;

import java.sql.*;

public class ParkingService {

    // ✅ Add parking entry
    public boolean addParking(String location, int availableSlots, String timing, double charge) {
        String sql = "INSERT INTO parking_info (location, available_slots, timing, charges_per_hour) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, location);
            ps.setInt(2, availableSlots);
            ps.setString(3, timing);
            ps.setDouble(4, charge);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error in addParking: " + e.getMessage());
            return false;
        }
    }

    // ✅ Get all parking data
    public ResultSet getAllParking() {
        String sql = "SELECT * FROM parking_info";
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            return stmt.executeQuery(sql);
        } catch (Exception e) {
            System.out.println("Error in getAllParking: " + e.getMessage());
            return null;
        }
    }

    // ✅ Book a slot (reduce count)
    public boolean bookSlot(String location) {
        String sql = "UPDATE parking_info SET available_slots = available_slots - 1 WHERE location=? AND available_slots > 0";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, location);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error in bookSlot: " + e.getMessage());
            return false;
        }
    }

    // ✅ Record booking in user_bookings
    public boolean recordBooking(String userEmail, String location) {
        String sql = "INSERT INTO user_bookings (user_email, location) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userEmail);
            ps.setString(2, location);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error in recordBooking: " + e.getMessage());
            return false;
        }
    }

    // ✅ Check if user has a booking
    public boolean hasUserBooked(String userEmail, String location) {
        String sql = "SELECT * FROM user_bookings WHERE user_email=? AND location=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, userEmail);
            ps.setString(2, location);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("Error in hasUserBooked: " + e.getMessage());
            return false;
        }
    }

    // ✅ Fetch all user bookings (for popup info)
    public ResultSet getUserBookings(String userEmail) {
        String sql = "SELECT * FROM user_bookings WHERE user_email=?";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, userEmail);
            return ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Error in getUserBookings: " + e.getMessage());
            return null;
        }
    }
}
