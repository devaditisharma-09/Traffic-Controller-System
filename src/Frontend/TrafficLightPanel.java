package Frontend;

import backend.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.swing.Timer;

public class TrafficLightPanel extends JFrame {

    private JTextField locationField;
    private JButton checkButton, backButton;
    private LightPanel lightPanel;
    private JLabel statusLabel, trafficLabel;
    private String username, userEmail;
    private Map<String, Integer> locationStatus; // 0=Red, 1=Yellow, 2=Green
    private Map<String, Integer> trafficDensity; // % traffic
    private Timer autoUpdateTimer;
    private String currentLocation = "";
    private TrafficLogger logger; // ✅ Add Logger instance

    // ✅ Updated Constructor
    public TrafficLightPanel(String username, String userEmail) {
        this.username = username;
        this.userEmail = userEmail;
        this.logger = new TrafficLogger(); // ✅ Initialize Logger
        initUI();
    }

    // ✅ Optional backward compatibility
    public TrafficLightPanel(String username) {
        this(username, "");
    }

    private void initUI() {
        setTitle("Traffic Controller System - Live Traffic Status");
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

        JLabel titleLabel = new JLabel("🚦 Live Traffic Light Status", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.add(titleLabel, BorderLayout.CENTER);
        background.add(header, BorderLayout.NORTH);

        // ===== Center =====
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(230, 240, 255));

        // ===== Input =====
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        inputPanel.setBackground(new Color(230, 240, 255));

        JLabel locationLabel = new JLabel("Enter Location:");
        locationLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

        locationField = new JTextField(20);
        locationField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        locationField.setBorder(BorderFactory.createLineBorder(new Color(33, 70, 139), 2));

        checkButton = new JButton("Check Status");
        styleButton(checkButton, new Color(33, 150, 83));

        inputPanel.add(locationLabel);
        inputPanel.add(locationField);
        inputPanel.add(checkButton);

        centerPanel.add(inputPanel, BorderLayout.NORTH);

        // ===== Light Panel =====
        lightPanel = new LightPanel();
        JPanel lightHolder = new JPanel();
        lightHolder.setBackground(new Color(230, 240, 255));
        lightHolder.add(lightPanel);
        centerPanel.add(lightHolder, BorderLayout.CENTER);

        // ===== Status Labels =====
        JPanel statusPanel = new JPanel(new GridLayout(2, 1));
        statusPanel.setBackground(new Color(230, 240, 255));

        statusLabel = new JLabel("Enter a location to view its traffic light.", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        statusLabel.setForeground(new Color(33, 70, 139));

        trafficLabel = new JLabel("", SwingConstants.CENTER);
        trafficLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        trafficLabel.setForeground(new Color(33, 70, 139));

        statusPanel.add(statusLabel);
        statusPanel.add(trafficLabel);

        centerPanel.add(statusPanel, BorderLayout.SOUTH);
        background.add(centerPanel, BorderLayout.CENTER);

        // ===== Bottom =====
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(230, 240, 255));

        backButton = new JButton("Back to Dashboard");
        styleButton(backButton, new Color(220, 53, 69));
        bottomPanel.add(backButton);

        background.add(bottomPanel, BorderLayout.SOUTH);
        add(background);

        // ===== Data Setup =====
        locationStatus = new HashMap<>();
        trafficDensity = new HashMap<>();
        String[] knownLocations = {"Sector 18", "JIIT Crossing", "Noida Gate", "DLF Mall", "Wave City Center"};
        Random random = new Random();
        for (String loc : knownLocations) {
            locationStatus.put(loc, random.nextInt(3));
            trafficDensity.put(loc, 20 + random.nextInt(80)); // 20–100%
        }

        // ===== Actions =====
        checkButton.addActionListener(e -> showTrafficStatus());
        backButton.addActionListener(e -> {
            if (autoUpdateTimer != null) autoUpdateTimer.stop();
            new UserDashBoard(username, userEmail).setVisible(true);
            dispose();
        });

        // ===== Auto-Update Timer =====
        autoUpdateTimer = new Timer(4000, e -> updateTrafficData());
        autoUpdateTimer.start();
    }

    // ===== Update Traffic Data Randomly Every Few Seconds =====
    private void updateTrafficData() {
        Random random = new Random();
        for (String loc : locationStatus.keySet()) {
            locationStatus.put(loc, random.nextInt(3));
            trafficDensity.put(loc, 20 + random.nextInt(80));
        }

        if (!currentLocation.isEmpty()) {
            showTrafficStatus();
        }
    }

    // ===== Show Status for Current Location =====
    private void showTrafficStatus() {
        String location = locationField.getText().trim();
        if (location.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a location name!", "Input Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        currentLocation = location;

        int status;
        int density;

        if (locationStatus.containsKey(location)) {
            status = locationStatus.get(location);
            density = trafficDensity.get(location);
        } else {
            Random random = new Random();
            status = random.nextInt(3);
            density = 20 + random.nextInt(80);
            locationStatus.put(location, status);
            trafficDensity.put(location, density);
        }

        // ✅ Determine color string for logging
        String colorName = switch (status) {
            case 0 -> "RED";
            case 1 -> "YELLOW";
            case 2 -> "GREEN";
            default -> "UNKNOWN";
        };

        // ✅ Log this signal color to the database
        boolean logged = logger.logSignal(colorName);
        if (logged) {
            System.out.println("✅ Logged signal: " + colorName);
        } else {
            System.out.println("⚠ Failed to log signal: " + colorName);
        }

        lightPanel.setCurrentLight(status);
        lightPanel.repaint();

        String message;
        switch (status) {
            case 0 -> message = "🔴 RED Light - Heavy Traffic (" + density + "%)";
            case 1 -> message = "🟡 YELLOW Light - Moderate Traffic (" + density + "%)";
            case 2 -> message = "🟢 GREEN Light - Light Traffic (" + density + "%)";
            default -> message = "";
        }

        statusLabel.setText("📍 Location: " + location + " → " + message);

        if (status == 0) trafficLabel.setForeground(Color.RED);
        else if (status == 1) trafficLabel.setForeground(new Color(255, 140, 0));
        else trafficLabel.setForeground(new Color(0, 153, 0));

        trafficLabel.setText("🚗 Live Traffic Density: " + density + "% vehicles");
    }

    // ===== Style Button Helper =====
    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 45));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    // ===== Inner LightPanel Class =====
    private static class LightPanel extends JPanel {
        private int currentLight = 0;

        public LightPanel() {
            setPreferredSize(new Dimension(250, 500));
            setBackground(new Color(230, 240, 255));
        }

        public void setCurrentLight(int light) {
            this.currentLight = light;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(Color.DARK_GRAY);
            g2.fillRoundRect(70, 60, 110, 300, 30, 30);

            g2.setColor(currentLight == 0 ? Color.RED : new Color(100, 0, 0));
            g2.fillOval(95, 80, 60, 60);

            g2.setColor(currentLight == 1 ? Color.YELLOW : new Color(100, 100, 0));
            g2.fillOval(95, 170, 60, 60);

            g2.setColor(currentLight == 2 ? Color.GREEN : new Color(0, 80, 0));
            g2.fillOval(95, 260, 60, 60);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrafficLightPanel("DemoUser", "demo@gmail.com").setVisible(true));
    }
}
