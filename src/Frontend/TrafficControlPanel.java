package Frontend;
import backend.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.Timer;

public class TrafficControlPanel extends JFrame {

    private JComboBox<String> locationDropdown;
    private JButton redButton, yellowButton, greenButton;
    private JButton divertButton, backButton;
    private JLabel signalLabel, diversionLabel;

    private Map<String, Integer> signalStatus;
    private String adminName;

    public TrafficControlPanel(String adminName) {
        this.adminName = adminName;

        setTitle("Admin Traffic Control Panel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // ===== Background =====
        JPanel background = new JPanel(new BorderLayout());
        background.setBackground(new Color(230, 240, 255));

        // ===== Header =====
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 70, 139));
        header.setPreferredSize(new Dimension(getWidth(), 80));

        JLabel title = new JLabel("Admin Traffic Control Panel", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.add(title);
        background.add(header, BorderLayout.NORTH);

        // ===== Center Panel =====
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(230, 240, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);

        // ===== Location Selector =====
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel locLabel = new JLabel("Select Location:");
        locLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        panel.add(locLabel, gbc);

        gbc.gridx = 1;
        locationDropdown = new JComboBox<>(new String[]{
                "Sector 18", "JIIT Crossing", "DLF Mall", "Atta Market", "Noida Gate"
        });
        locationDropdown.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        panel.add(locationDropdown, gbc);

        // ===== Signal Status Label =====
        gbc.gridy = 1; gbc.gridx = 0; gbc.gridwidth = 2;
        signalLabel = new JLabel("Current Signal: RED", SwingConstants.CENTER);
        signalLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        signalLabel.setForeground(Color.RED);
        panel.add(signalLabel, gbc);

        // ===== Light Buttons =====
        gbc.gridwidth = 1;
        gbc.gridy = 2; gbc.gridx = 0;
        redButton = new JButton("Set RED");
        styleButton(redButton, Color.RED);
        panel.add(redButton, gbc);

        gbc.gridx = 1;
        yellowButton = new JButton("Set YELLOW");
        styleButton(yellowButton, Color.ORANGE);
        panel.add(yellowButton, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        greenButton = new JButton("Set GREEN");
        styleButton(greenButton, new Color(0, 150, 0));
        panel.add(greenButton, gbc);

        // ===== Route Diversion =====
        gbc.gridx = 1;
        divertButton = new JButton("Divert Traffic Routes");
        styleButton(divertButton, new Color(33, 70, 139));
        panel.add(divertButton, gbc);

        // ===== Diversion Info =====
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        diversionLabel = new JLabel("", SwingConstants.CENTER);
        diversionLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        diversionLabel.setForeground(new Color(120, 50, 0));
        panel.add(diversionLabel, gbc);

        // ===== Back Button =====
        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 2;
        backButton = new JButton("Back to Dashboard");
        styleButton(backButton, new Color(220, 53, 69));
        panel.add(backButton, gbc);

        background.add(panel, BorderLayout.CENTER);
        add(background);

        // ===== Signal Data =====
        signalStatus = new HashMap<>();
        for (String loc : new String[]{"Sector 18", "JIIT Crossing", "DLF Mall", "Atta Market", "Noida Gate"}) {
            signalStatus.put(loc, 0); // Default RED
        }

        // ===== Button Actions =====
        redButton.addActionListener(e -> changeSignal(0));
        yellowButton.addActionListener(e -> changeSignal(1));
        greenButton.addActionListener(e -> changeSignal(2));

        divertButton.addActionListener(e -> divertRoute());
        backButton.addActionListener(e -> {
            new AdminDashboard(adminName).setVisible(true);
            dispose();
        });
    }

    // ✅ Change signal manually
    private void changeSignal(int code) {
        String location = locationDropdown.getSelectedItem().toString();
        signalStatus.put(location, code);

        if (code == 0) {
            signalLabel.setText("Current Signal: RED");
            signalLabel.setForeground(Color.RED);
        } else if (code == 1) {
            signalLabel.setText("Current Signal: YELLOW");
            signalLabel.setForeground(Color.ORANGE);
        } else {
            signalLabel.setText("Current Signal: GREEN");
            signalLabel.setForeground(new Color(0, 150, 0));
        }

        JOptionPane.showMessageDialog(this,
                "Signal at " + location + " changed successfully!",
                "Signal Updated",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ✅ Divert route options
    private void divertRoute() {
        String location = locationDropdown.getSelectedItem().toString();

        String[] routes = {
                "Use alternate route: Sector 16 → Botanical Garden",
                "Use elevated road near Wave Mall",
                "Use service lane to avoid main traffic",
                "Use metro road at Noida City Center"
        };

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "Select diversion route for " + location + ":",
                "Divert Traffic",
                JOptionPane.PLAIN_MESSAGE,
                null,
                routes,
                routes[0]
        );

        if (selected != null) {
            diversionLabel.setText("Diversion Applied: " + selected);
        }
    }

    // ✅ Button styling
    private void styleButton(JButton btn, Color color) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(220, 45));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrafficControlPanel("Admin").setVisible(true));
    }
}
