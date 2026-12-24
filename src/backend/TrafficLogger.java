package backend;

import java.sql.*;
import backend.DBConnection;

public class TrafficLogger {

    public boolean logSignal(String color) {
        String sql = "INSERT INTO traffic_logs (signal_color) VALUES (?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, color);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error in logSignal: " + e.getMessage());
            return false;
        }
    }

    public void viewSignalStatistics() {
        String sql = "SELECT signal_color, COUNT(*) AS count FROM traffic_logs GROUP BY signal_color";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n🚦 Traffic Signal Statistics:");
            System.out.println("-------------------------------------------");
            System.out.printf("%-15s %-10s%n", "Color", "Count");
            System.out.println("-------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-15s %-10d%n", rs.getString("signal_color"), rs.getInt("count"));
            }

        } catch (Exception e) {
            System.out.println("Error in viewSignalStatistics: " + e.getMessage());
        }
    }
    public ResultSet getSignalStatistics() {
        String sql = "SELECT signal_color, COUNT(*) AS count FROM traffic_logs GROUP BY signal_color";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            return ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Error fetching signal stats: " + e.getMessage());
            return null;
        }
    }

}
