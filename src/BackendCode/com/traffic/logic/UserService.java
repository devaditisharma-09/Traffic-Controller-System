package com.traffic.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import com.traffic.db.DBConnection;

public class UserService {

    public boolean registerUser(String fullName, String email, String password, String phone, String role) {
        String sql = "INSERT INTO users (full_name, email, password, phone, role) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, phone);
            ps.setString(5, role);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("❌ Error in registerUser: " + e.getMessage());
            return false;
        }
    }
    public boolean validateLogin(String email, String password) {
        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            System.out.println("❌ Error in validateLogin: " + e.getMessage());
            return false;
        }
    }

    public boolean isAdmin(String email) {
        String sql = "SELECT role FROM users WHERE email=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return "admin".equalsIgnoreCase(rs.getString("role"));
            }

        } catch (Exception e) {
            System.out.println("❌ Error in isAdmin: " + e.getMessage());
        }

        return false;
    }

    public void getAllUsers() {
        String sql = "SELECT id, full_name, email, phone, role FROM users ORDER BY id ASC";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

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
            System.out.println("❌ Error in getAllUsers: " + e.getMessage());
        }
    }
}

