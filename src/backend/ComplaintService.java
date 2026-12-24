package backend;

import java.sql.*;
import backend.DBConnection;

public class ComplaintService {

    public boolean addComplaint(String fullName, String vehicleNumber, String complaintType, String description) {
        String sql = "INSERT INTO complaints (full_name, vehicle_number, complaint_type, description) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, fullName);
            ps.setString(2, vehicleNumber);
            ps.setString(3, complaintType);
            ps.setString(4, description);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("❌ Error in addComplaint: " + e.getMessage());
            return false;
        }
    }

    public void viewAllComplaints() {
        String sql = "SELECT * FROM complaints ORDER BY created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n🚨 Complaint Reports:");
            System.out.println("--------------------------------------------------------------");
            System.out.printf("%-20s %-15s %-20s %-40s%n", "Name", "Vehicle No", "Type", "Description");
            System.out.println("--------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-20s %-15s %-20s %-40s%n",
                        rs.getString("full_name"),
                        rs.getString("vehicle_number"),
                        rs.getString("complaint_type"),
                        rs.getString("description"));
            }

        } catch (Exception e) {
            System.out.println("❌ Error in viewAllComplaints: " + e.getMessage());
        }
    }
    public ResultSet getAllComplaintsResultSet() {
        String sql = "SELECT id, full_name, vehicle_number, complaint_type, description, created_at FROM complaints";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            return ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Error fetching complaints: " + e.getMessage());
            return null;
        }
    }

}

