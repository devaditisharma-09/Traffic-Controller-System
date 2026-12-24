package com.traffic.logic;

import com.traffic.db.DBConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReportService {

    public void viewUsers() {
        String query = "SELECT id, full_name, email, phone, role FROM users";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n👥 Registered Users:");
            System.out.println("-------------------------------------------------------------");
            System.out.printf("%-5s %-20s %-25s %-15s %-10s%n", "ID", "Name", "Email", "Phone", "Role");
            System.out.println("-------------------------------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("full_name");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                String role = rs.getString("role");

                System.out.printf("%-5d %-20s %-25s %-15s %-10s%n", id, name, email, phone, role);
            }

        } catch (Exception e) {
            System.out.println("❌ Error fetching users: " + e.getMessage());
        }
    }

    public void viewTrafficLogs() {
        String query = "SELECT * FROM traffic_logs ORDER BY changed_at DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n🚦 Traffic Signal Logs:");
            System.out.println("--------------------------------------------------");
            System.out.printf("%-5s %-15s %-25s%n", "ID", "Signal", "Changed At");
            System.out.println("--------------------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String color = rs.getString("signal_color");
                String changed = rs.getString("changed_at");
                System.out.printf("%-5d %-15s %-25s%n", id, color, changed);
            }

        } catch (Exception e) {
            System.out.println("❌ Error fetching traffic logs: " + e.getMessage());
        }
    }

    public void viewComplaints() {
        String query = "SELECT * FROM complaints ORDER BY created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n🚨 Complaints Report:");
            System.out.println("--------------------------------------------------------------------------");
            System.out.printf("%-5s %-20s %-15s %-20s %-30s%n", "ID", "Name", "Vehicle", "Type", "Description");
            System.out.println("--------------------------------------------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("full_name");
                String vehicle = rs.getString("vehicle_number");
                String type = rs.getString("complaint_type");
                String desc = rs.getString("description");

                System.out.printf("%-5d %-20s %-15s %-20s %-30s%n", id, name, vehicle, type, desc);
            }

        } catch (Exception e) {
            System.out.println("❌ Error fetching complaints: " + e.getMessage());
        }
    }
}
// optional