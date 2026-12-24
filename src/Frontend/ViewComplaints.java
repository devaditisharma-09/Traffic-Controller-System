package Frontend;
import backend.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class ViewComplaints extends JFrame {

    private JTable complaintTable;
    private JButton backButton;

    public ViewComplaints(String adminName) {
        setTitle("Traffic Controller System - View Complaints");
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

        JLabel titleLabel = new JLabel("Complaint Reports - Admin View", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.add(titleLabel, BorderLayout.CENTER);

        background.add(header, BorderLayout.NORTH);

        // ===== Table Data (dummy for now) =====
        String[] columns = {"Name", "Vehicle No", "Complaint Type", "Description"};
        Object[][] data = {
                {"Kanan Jain", "UP14AB1234", "Over Speeding", "Vehicle was exceeding 90km/h on city road."},
                {"Aditi Sharma", "DL08AC9988", "Illegal Parking", "Car was parked in no-parking zone."},
                {"Ayushi Mehta", "UP32BB1122", "Signal Violation", "Jumped red light at main crossing."}
        };

        DefaultTableModel model = new DefaultTableModel(data, columns);
        complaintTable = new JTable(model);
        complaintTable.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        complaintTable.setRowHeight(28);
        complaintTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));

        JScrollPane scrollPane = new JScrollPane(complaintTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(33, 70, 139), 2, true));
        background.add(scrollPane, BorderLayout.CENTER);

        // ===== Back Button =====
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(230, 240, 255));
        backButton = new JButton("Back to Dashboard");
        styleButton(backButton, new Color(220, 53, 69));
        bottomPanel.add(backButton);
        background.add(bottomPanel, BorderLayout.SOUTH);

        add(background);

        // ===== Back Action =====
        backButton.addActionListener(e -> {
            new AdminDashboard(adminName).setVisible(true);
            dispose();
        });
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(220, 45));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ViewComplaints("Admin").setVisible(true));
    }
}
