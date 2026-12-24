package Frontend;

import backend.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ParkingInfo extends JFrame {

    private String username;
    private String userEmail;
    private JTable parkingTable;
    private JButton bookButton, backButton;
    private JComboBox<String> locationBox;

    public ParkingInfo(String username, String userEmail) {
        this.username = username;
        this.userEmail = userEmail;

        setTitle("Traffic Controller System - Parking Information");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);

        // ===== Background Panel =====
        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(new Color(230, 240, 255));

        // ===== Header =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(33, 70, 139));
        header.setPreferredSize(new Dimension(getWidth(), 80));

        JLabel titleLabel = new JLabel("🅿 Parking Slot Availability", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.add(titleLabel, BorderLayout.CENTER);
        background.add(header, BorderLayout.NORTH);

        // ===== Table Setup =====
        String[] columns = {"Location", "Available Slots", "Timing", "Charges/hr"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        parkingTable = new JTable(model);
        parkingTable.setRowHeight(28);
        parkingTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        parkingTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        parkingTable.setGridColor(new Color(200, 200, 200));

        JScrollPane scrollPane = new JScrollPane(parkingTable);
        background.add(scrollPane, BorderLayout.CENTER);

        // ===== Bottom Panel (Buttons) =====
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(230, 240, 255));

        locationBox = new JComboBox<>();
        locationBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        bookButton = new JButton("Book Selected Slot");
        styleButton(bookButton, new Color(33, 150, 83));

        backButton = new JButton("Back to Dashboard");
        styleButton(backButton, new Color(220, 53, 69));

        bottomPanel.add(new JLabel("Select Location:"));
        bottomPanel.add(locationBox);
        bottomPanel.add(bookButton);
        bottomPanel.add(backButton);

        background.add(bottomPanel, BorderLayout.SOUTH);
        add(background);

        // ===== Load Data =====
        loadParkingData(model);

        // ===== Button Actions =====
        bookButton.addActionListener(e -> bookSelectedSlot());
        backButton.addActionListener(e -> {
            new UserDashBoard(username, userEmail).setVisible(true);
            dispose();
        });
    }

    // ===== Load Parking Data from DB =====
    private void loadParkingData(DefaultTableModel model) {
        ParkingService service = new ParkingService();
        try (ResultSet rs = service.getAllParking()) {
            model.setRowCount(0);
            locationBox.removeAllItems();

            while (rs != null && rs.next()) {
                String location = rs.getString("location");
                int slots = rs.getInt("available_slots");
                String timing = rs.getString("timing");
                double charge = rs.getDouble("charges_per_hour");

                model.addRow(new Object[]{location, slots, timing, "₹" + charge});
                locationBox.addItem(location);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading parking info: " + e.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== Book Selected Slot =====
    private void bookSelectedSlot() {
        String location = (String) locationBox.getSelectedItem();
        if (location == null || location.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a parking location!",
                    "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ParkingService service = new ParkingService();

        // Check if user already booked
        if (service.hasUserBooked(userEmail, location)) {
            JOptionPane.showMessageDialog(this,
                    "⚠ You have already booked a slot at this location!",
                    "Duplicate Booking", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean success = service.bookSlot(location);

        if (success) {
            service.recordBooking(userEmail, location);
            JOptionPane.showMessageDialog(this,
                    "✅ Parking slot booked successfully!\n📍 Location: " + location,
                    "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
            loadParkingData((DefaultTableModel) parkingTable.getModel());
        } else {
            JOptionPane.showMessageDialog(this,
                    "❌ No available slots at this location.",
                    "Booking Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== Style Buttons =====
    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 40));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ParkingInfo("DemoUser", "demo@gmail.com").setVisible(true));
    }
}
