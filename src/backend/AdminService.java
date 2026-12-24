package Frontend;

import backend.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDashboard extends JFrame {

    private JLabel welcomeLabel;
    private JButton manageUsersButton, viewReportsButton, trafficStatsButton, trafficControlButton, logoutButton;
    private String adminName;

    // ✅ Add AdminService reference
    private AdminService adminService;

    public AdminDashboard(String adminName) {
        this.adminName = adminName;
        this.adminService = new AdminService(); // ✅ Initialize AdminService

        setTitle("Admin Dashboard - " + adminName);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);

        // ===== Background =====
        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(new Color(230, 240, 255));

        // ===== Header =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(33, 70, 139));
        header.setPreferredSize(new Dimension(getWidth(), 80));

        JLabel titleLabel = new JLabel("Traffic Controller System - Admin Dashboard", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.add(titleLabel, BorderLayout.CENTER);
        background.add(header, BorderLayout.NORTH);

        // ===== Center Panel =====
        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(25, 25, 25, 25);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Welcome Message =====
        welcomeLabel = new JLabel("Welcome, " + adminName + " 👋", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        welcomeLabel.setForeground(new Color(33, 70, 139));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        content.add(welcomeLabel, gbc);

        gbc.gridwidth = 1;

        // ===== Manage Users =====
        gbc.gridy = 1;
        gbc.gridx = 0;
        manageUsersButton = new JButton("Manage Users");
        styleButton(manageUsersButton, new Color(33, 150, 83));
        content.add(manageUsersButton, gbc);

        // ===== View Reports =====
        gbc.gridx = 1;
        viewReportsButton = new JButton("View Complaint Reports");
        styleButton(viewReportsButton, new Color(255, 165, 0));
        content.add(viewReportsButton, gbc);

        // ===== Traffic Stats =====
        gbc.gridy = 2;
        gbc.gridx = 0;
        trafficStatsButton = new JButton("Traffic Statistics");
        styleButton(trafficStatsButton, new Color(0, 123, 255));
        content.add(trafficStatsButton, gbc);

        // ===== Traffic Control =====
        gbc.gridx = 1;
        trafficControlButton = new JButton("Traffic Control Panel");
        styleButton(trafficControlButton, new Color(156, 39, 176));
        content.add(trafficControlButton, gbc);

        // ===== Logout =====
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;

        logoutButton = new JButton("Logout");
        styleButton(logoutButton, new Color(220, 53, 69));
        content.add(logoutButton, gbc);

        background.add(content, BorderLayout.CENTER);
        add(background);

        // ===== Button Actions =====
        manageUsersButton.addActionListener(e -> viewUsersPopup());
        viewReportsButton.addActionListener(e -> viewComplaintsPopup());
        trafficStatsButton.addActionListener(e -> viewTrafficStatsPopup());
        trafficControlButton.addActionListener(e -> new TrafficControlPanel(adminName).setVisible(true));
        logoutButton.addActionListener(e -> logout());
    }

    // ===== Show Users Popup =====
    private void viewUsersPopup() {
        try {
            ResultSet rs = new UserService().getAllUsersResultSet();
            JTable table = new JTable(AdminTableUtil.buildTableModel(rs));
            showTableDialog("Registered Users", table);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading users: " + e.getMessage());
        }
    }

    // ===== Show Complaints Popup =====
    private void viewComplaintsPopup() {
        try {
            ResultSet rs = new ComplaintService().getAllComplaintsResultSet();
            JTable table = new JTable(AdminTableUtil.buildTableModel(rs));
            showTableDialog("Complaint Reports", table);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading complaints: " + e.getMessage());
        }
    }

    // ===== Show Traffic Logs =====
    private void viewTrafficStatsPopup() {
        try {
            ResultSet rs = new TrafficLogger().getSignalStatistics();
            JTable table = new JTable(AdminTableUtil.buildTableModel(rs));
            showTableDialog("Traffic Signal Statistics", table);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading traffic stats: " + e.getMessage());
        }
    }

    // ===== Show Data in Table Popup =====
    private void showTableDialog(String title, JTable table) {
        JScrollPane scrollPane = new JScrollPane(table);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.setGridColor(new Color(200, 200, 200));

        JDialog dialog = new JDialog(this, title, true);
        dialog.setLayout(new BorderLayout());
        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.setSize(800, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // ===== Logout =====
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                "Logout Confirmation", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginPage().setVisible(true);
            dispose();
        }
    }

    // ===== Style Helper =====
    private void styleButton(JButton btn, Color color) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(260, 50));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminDashboard("Admin").setVisible(true));
    }
}
