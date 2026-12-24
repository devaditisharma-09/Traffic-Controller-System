package Frontend;

import backend.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class UserDashBoard extends JFrame {

    private String username;
    private String userEmail;
    private JLabel welcomeLabel;
    private JButton parkingButton, complaintButton, logoutButton, trafficButton;

    public UserDashBoard(String username, String userEmail) {
        this.username = username;
        this.userEmail = userEmail;

        setTitle("User Dashboard - " + username);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);

        // ===== Background Setup =====
        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(new Color(230, 240, 255));

        // ===== Header Bar =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(33, 70, 139));
        header.setPreferredSize(new Dimension(getWidth(), 80));

        JLabel titleLabel = new JLabel("Traffic Controller System - User Dashboard", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.add(titleLabel, BorderLayout.CENTER);
        background.add(header, BorderLayout.NORTH);

        // ===== Center Content =====
        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Welcome Label =====
        welcomeLabel = new JLabel("Welcome, " + username + " 👋", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        welcomeLabel.setForeground(new Color(33, 70, 139));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        content.add(welcomeLabel, gbc);

        // ===== Buttons Row 1 =====
        gbc.gridwidth = 1;
        gbc.gridy = 1;

        // 🚦 Traffic Info Button
        gbc.gridx = 0;
        trafficButton = new JButton("Traffic Information");
        styleButton(trafficButton, new Color(0, 150, 136));
        content.add(trafficButton, gbc);

        // 🅿 Parking Info
        gbc.gridx = 1;
        parkingButton = new JButton("Parking Information");
        styleButton(parkingButton, new Color(0, 123, 255));
        content.add(parkingButton, gbc);

        // 🚨 Complaint
        gbc.gridx = 2;
        complaintButton = new JButton("Register Complaint");
        styleButton(complaintButton, new Color(255, 165, 0));
        content.add(complaintButton, gbc);

        // ===== Logout =====
        gbc.gridy = 2;
        gbc.gridx = 1;
        gbc.gridwidth = 1;
        logoutButton = new JButton("Logout");
        styleButton(logoutButton, new Color(220, 53, 69));
        content.add(logoutButton, gbc);

        background.add(content, BorderLayout.CENTER);
        add(background);

        // ===== Button Actions =====
        trafficButton.addActionListener(e -> {
            new TrafficLightPanel(username, userEmail).setVisible(true);
            dispose();
        });

        parkingButton.addActionListener(e -> {
            new ParkingInfo(username, userEmail).setVisible(true);
            dispose();
        });

        complaintButton.addActionListener(e -> {
            new ComplaintForm(username, userEmail).setVisible(true);
            dispose();
        });

        logoutButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to logout?",
                    "Confirm Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                new LoginPage().setVisible(true);
                dispose();
            }
        });
    }

    // ===== Helper Method for Button Styling =====
    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(220, 45));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    // ===== Parking Panel =====
    private void openParkingPanel() {
        ParkingService service = new ParkingService();

        // ✅ Check for existing booking popup
        try (ResultSet bookings = service.getUserBookings(userEmail)) {
            if (bookings != null && bookings.next()) {
                String loc = bookings.getString("location");
                JOptionPane.showMessageDialog(this,
                        "ℹ You already have a booked slot at: " + loc,
                        "Booking Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error checking bookings: " + e.getMessage());
        }

        // Table setup
        String[] cols = {"Location", "Slots", "Timing", "Charge/hr", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        try (ResultSet rs = service.getAllParking()) {
            while (rs != null && rs.next()) {
                int slots = rs.getInt("available_slots");
                String location = rs.getString("location");
                String status = service.hasUserBooked(userEmail, location)
                        ? "Booked by You"
                        : (slots == 0 ? "FULL" : "Available");

                model.addRow(new Object[]{
                        location, slots, rs.getString("timing"),
                        "₹" + rs.getDouble("charges_per_hour"), status
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading parking info: " + e.getMessage());
        }

        // Color rows based on status
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object val, boolean sel,
                                                           boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(table, val, sel, focus, row, col);
                String status = (String) table.getValueAt(row, 4);
                if ("FULL".equals(status)) c.setBackground(new Color(255, 102, 102));
                else if ("Booked by You".equals(status)) c.setBackground(new Color(144, 238, 144));
                else c.setBackground(Color.WHITE);
                return c;
            }
        });

        JComboBox<String> locBox = new JComboBox<>();
        for (int i = 0; i < model.getRowCount(); i++) locBox.addItem((String) model.getValueAt(i, 0));

        JButton bookBtn = new JButton("Book Slot");
        styleButton(bookBtn, new Color(33, 150, 83));

        JPanel bottom = new JPanel();
        bottom.add(new JLabel("Select:"));
        bottom.add(locBox);
        bottom.add(bookBtn);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        JDialog dialog = new JDialog(this, "🅿 Parking Info", true);
        dialog.add(panel);
        dialog.setSize(700, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        // Booking Action
        bookBtn.addActionListener(e -> {
            String selected = (String) locBox.getSelectedItem();
            if (service.hasUserBooked(userEmail, selected)) {
                JOptionPane.showMessageDialog(dialog, "⚠ You already booked this slot!");
                return;
            }

            boolean success = service.bookSlot(selected);
            if (success) {
                service.recordBooking(userEmail, selected);
                JOptionPane.showMessageDialog(dialog,
                        "✅ Slot booked successfully!\n📍 Location: " + selected,
                        "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                openParkingPanel();
            } else {
                JOptionPane.showMessageDialog(dialog, "❌ No available slots!");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UserDashBoard("Kanan", "kanan@gmail.com").setVisible(true));
    }
}
