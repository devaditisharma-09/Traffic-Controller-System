package Frontend;

import backend.ComplaintService;
import javax.swing.*;
import java.awt.*;

public class ComplaintForm extends JFrame {

    private JTextField nameField, vehicleField;
    private JComboBox<String> complaintTypeBox;
    private JTextArea descriptionArea;
    private JButton submitButton, backButton;

    private String username;
    private String userEmail;

    // ✅ Constructor with both username & email
    public ComplaintForm(String username, String userEmail) {
        this.username = username;
        this.userEmail = userEmail;
        initUI();
    }

    // ✅ Old constructor kept for backward compatibility
    public ComplaintForm(String username) {
        this(username, "");
    }

    private void initUI() {
        setTitle("Traffic Controller System - Complaint Form");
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

        JLabel titleLabel = new JLabel("Traffic Controller System - Complaint Form", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.add(titleLabel, BorderLayout.CENTER);
        background.add(header, BorderLayout.NORTH);

        // ===== Complaint Form Panel =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(33, 70, 139), 3),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        formPanel.setPreferredSize(new Dimension(550, 500));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // ===== Title =====
        JLabel heading = new JLabel("Register Complaint", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setForeground(new Color(33, 70, 139));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        formPanel.add(heading, gbc);

        gbc.gridwidth = 1;

        // ===== Name =====
        gbc.gridy = 1; gbc.gridx = 0;
        formPanel.add(label("Full Name:"), gbc);
        gbc.gridx = 1;
        nameField = textField();
        nameField.setText(username); // Prefill from login
        formPanel.add(nameField, gbc);

        // ===== Vehicle Number =====
        gbc.gridy = 2; gbc.gridx = 0;
        formPanel.add(label("Vehicle Number:"), gbc);
        gbc.gridx = 1;
        vehicleField = textField();
        formPanel.add(vehicleField, gbc);

        // ===== Complaint Type =====
        gbc.gridy = 3; gbc.gridx = 0;
        formPanel.add(label("Complaint Type:"), gbc);
        gbc.gridx = 1;
        complaintTypeBox = new JComboBox<>(new String[]{
                "Signal Violation", "Over Speeding", "Illegal Parking", "Accident Report", "Other"
        });
        complaintTypeBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        complaintTypeBox.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));
        formPanel.add(complaintTypeBox, gbc);

        // ===== Description =====
        gbc.gridy = 4; gbc.gridx = 0;
        formPanel.add(label("Description:"), gbc);
        gbc.gridx = 1;
        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));
        formPanel.add(new JScrollPane(descriptionArea), gbc);

        // ===== Buttons =====
        gbc.gridy = 5; gbc.gridx = 0;
        submitButton = new JButton("Submit");
        styleButton(submitButton, new Color(33, 150, 83));
        formPanel.add(submitButton, gbc);

        gbc.gridx = 1;
        backButton = new JButton("Back to Dashboard");
        styleButton(backButton, new Color(220, 53, 69));
        formPanel.add(backButton, gbc);

        // ===== Add to Background =====
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(formPanel);
        background.add(centerPanel, BorderLayout.CENTER);
        add(background);

        // ===== Button Actions =====
        submitButton.addActionListener(e -> handleSubmit());
        backButton.addActionListener(e -> {
            new UserDashBoard(username, userEmail).setVisible(true);
            dispose();
        });
    }

    private JLabel label(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        return lbl;
    }

    private JTextField textField() {
        JTextField tf = new JTextField(20);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tf.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));
        return tf;
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(200, 40));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
    }

    private void handleSubmit() {
        String name = nameField.getText().trim();
        String vehicle = vehicleField.getText().trim();
        String complaintType = complaintTypeBox.getSelectedItem().toString();
        String description = descriptionArea.getText().trim();

        if (name.isEmpty() || vehicle.isEmpty() || description.isEmpty()) {
            showMessage("All fields must be filled before submission.", "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ComplaintService service = new ComplaintService();
        boolean success = service.addComplaint(name, vehicle, complaintType, description);

        if (success) {
            showMessage(
                    "✅ Complaint Submitted Successfully!\n\n" +
                            "Name: " + name +
                            "\nVehicle No: " + vehicle +
                            "\nType: " + complaintType,
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            new UserDashBoard(username, userEmail).setVisible(true);
            dispose();
        } else {
            showMessage("❌ Error while saving complaint!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showMessage(String message, String title, int type) {
        JTextArea textArea = new JTextArea(message);
        textArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        textArea.setEditable(false);
        textArea.setBackground(new Color(245, 245, 245));
        textArea.setWrapStyleWord(true);
        textArea.setLineWrap(true);
        textArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JOptionPane.showMessageDialog(this, textArea, title, type);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ComplaintForm("DemoUser", "demo@gmail.com").setVisible(true));
    }
}
