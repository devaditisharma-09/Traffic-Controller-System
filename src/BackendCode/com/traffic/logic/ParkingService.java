package com.traffic.logic;

import java.sql.*;
import com.traffic.db.DBConnection;

public class ParkingService {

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
            System.out.println("❌ Error in addParking: " + e.getMessage());
            return false;
        }
    }

    public void viewAllParking() {
        String sql = "SELECT * FROM parking_info";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n🅿️ Available Parking Areas:");
            System.out.println("-----------------------------------------------------------");
            System.out.printf("%-25s %-10s %-20s %-10s%n", "Location", "Slots", "Timing", "Charge/hr");
            System.out.println("-----------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-25s %-10d %-20s ₹%-10.2f%n",
                        rs.getString("location"),
                        rs.getInt("available_slots"),
                        rs.getString("timing"),
                        rs.getDouble("charges_per_hour"));
            }

        } catch (Exception e) {
            System.out.println("❌ Error in viewAllParking: " + e.getMessage());
        }
    }

    public boolean bookSlot(String location) {
        String sql = "UPDATE parking_info SET available_slots = available_slots - 1 WHERE location=? AND available_slots > 0";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, location);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("❌ Error in bookSlot: " + e.getMessage());
            return false;
        }
    }

    public boolean releaseSlot(String location) {
        String sql = "UPDATE parking_info SET available_slots = available_slots + 1 WHERE location=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, location);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("❌ Error in releaseSlot: " + e.getMessage());
            return false;
        }
    }
}
