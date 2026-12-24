package Frontend;
import backend.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.swing.Timer;

public class TrafficStats extends JFrame {

    private JTable statsTable;
    private DefaultTableModel model;
    private JButton backButton;
    private Timer autoUpdateTimer;
    private String adminName;

    private Map<String, Integer> locationLight;
    private Map<String, Integer> locationTraffic;

    public TrafficStats(String adminName) {
        this.adminName = adminName;

        setTitle("Traffic Controller System - Traffic Statistics");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);

        // ===== Background =====
        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(new Color(230, 240, 255));

        // ===== Header =====
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 70, 139));
        header.setPreferredSize(new Dimension(getWidth(), 80));

        JLabel titleLabel = new JLabel("Live Traffic Statistics", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.add(titleLabel);

        background.add(header, BorderLayout.NORTH);

        // ===== Table Setup =====
        String[] columns = {"Location", "Signal", "Traffic Density (%)"};
        model = new DefaultTableModel(columns, 0);
        statsTable = new JTable(model);

        statsTable.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        statsTable.setRowHeight(32);
        statsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 18));

        JScrollPane scrollPane = new JScrollPane(statsTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(33, 70, 139), 2));

        background.add(scrollPane, BorderLayout.CENTER);

        // ===== Bottom Buttons =====
        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(230, 240, 255));

        backButton = new JButton("Back to Dashboard");
        styleButton(backButton, new Color(220, 53, 69));
        bottom.add(backButton);

        background.add(bottom, BorderLayout.SOUTH);

        add(background);

        // ===== Data Setup =====
        locationLight = new HashMap<>();
        locationTraffic = new HashMap<>();

        String[] locations = {
                "Sector 18",
                "Wave City Center",
                "JIIT Crossing",
                "Noida Gate",
                "DLF Mall",
                "Atta Market",
                "Film City",
                "Botanical Garden",
                "Sector 62",
                "City Center"
        };

        Random random = new Random();
        for (String l : locations) {
            locationLight.put(l, random.nextInt(3));
            locationTraffic.put(l, 20 + random.nextInt(80)); // 20–100%
        }

        loadTableData();

        // ===== Auto Update Timer =====
        autoUpdateTimer = new Timer(3000, e -> updateTrafficStats());
        autoUpdateTimer.start();

        // ===== Back Button =====
        backButton.addActionListener(e -> {
            autoUpdateTimer.stop();
            new AdminDashboard(adminName).setVisible(true);
            dispose();
        });
    }

    // ✅ Load Table Initially
    private void loadTableData() {
        model.setRowCount(0);

        for (String location : locationLight.keySet()) {
            model.addRow(new Object[]{
                    location,
                    getSignalName(locationLight.get(location)),
                    locationTraffic.get(location) + "%"
            });
        }
    }

    // ✅ Auto Update Traffic Stats
    private void updateTrafficStats() {
        Random random = new Random();

        for (String location : locationLight.keySet()) {
            locationLight.put(location, random.nextInt(3));         // Change Signal
            locationTraffic.put(location, 20 + random.nextInt(80)); // Change Density
        }

        loadTableData();
    }

    // ✅ Convert Signal Code to Text
    private String getSignalName(int code) {
        return switch (code) {
            case 0 -> "RED";
            case 1 -> "YELLOW";
            case 2 -> "GREEN";
            default -> "UNKNOWN";
        };
    }

    // ✅ Button Styling
    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(220, 40));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrafficStats("Admin").setVisible(true));
    }
}
