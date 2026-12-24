package backend;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import backend.DBConnection;

public class UserService {

    // Register new user
    public boolean registerUser(String name, String email, String password, String phone) {
        String sql = "INSERT INTO users (full_name, email, password, phone) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, phone);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("Error in registerUser: " + e.getMessage());
            return false;
        }
    }

    // Validate login credentials
    public boolean validateLogin(String email, String password) {
        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            System.out.println("Error in validateLogin: " + e.getMessage());
            return false;
        }
    }

    // Fetch and display all users
    public ResultSet getAllUsers() {
        String sql = "SELECT id, full_name, email, phone FROM users";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            return ps.executeQuery(); // ✅ Return data to frontend
        } catch (Exception e) {
            System.out.println("Error in getAllUsers: " + e.getMessage());
            return null;
        }
    }

 // ===== Get Full Name by Email =====
    public String getFullNameByEmail(String email) {
        String sql = "SELECT full_name FROM users WHERE email=?";
        String fullName = "";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                fullName = rs.getString("full_name");
            }

        } catch (Exception e) {
            System.out.println("Error in getFullNameByEmail: " + e.getMessage());
        }

        return fullName;
    }

    public ResultSet getAllUsersResultSet() {
        String sql = "SELECT id, full_name, email, phone FROM users";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            return ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Error fetching users: " + e.getMessage());
            return null;
        }
    }
    // ✅ Add new user
    public boolean addUser(String fullName, String email, String phone, String password) {
        String sql = "INSERT INTO users (full_name, email, phone, password) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, password);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error in addUser: " + e.getMessage());
            return false;
        }
    }

    // ✅ Update user
    public boolean updateUser(int id, String fullName, String email, String phone) {
        String sql = "UPDATE users SET full_name=?, email=?, phone=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error in updateUser: " + e.getMessage());
            return false;
        }
    }

    // ✅ Delete user
    public boolean deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error in deleteUser: " + e.getMessage());
            return false;
        }
    }
}
