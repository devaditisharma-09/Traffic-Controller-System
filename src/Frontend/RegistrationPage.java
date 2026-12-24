package Frontend;

import backend.UserService;
import javax.swing.*;
import java.awt.*;

public class RegistrationPage extends JFrame {

    private JTextField nameField, emailField, phoneField;
    private JPasswordField passwordField;
    private JButton registerButton, backButton;

    public RegistrationPage() {
        setTitle("Traffic Controller System - Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Full screen
        setResizable(true);

        // ===== Background panel =====
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(230, 240, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Form panel =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setPreferredSize(new Dimension(550, 500));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(33, 70, 139), 3),
                BorderFactory.createEmptyBorder(40, 50, 40, 50)
        ));

        GridBagConstraints fbc = new GridBagConstraints();
        fbc.insets = new Insets(15, 15, 15, 15);
        fbc.fill = GridBagConstraints.HORIZONTAL;
        fbc.anchor = GridBagConstraints.CENTER;
        fbc.weightx = 1;

        // ===== Title =====
        JLabel title = new JLabel("New User Registration", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(33, 70, 139));
        fbc.gridx = 0;
        fbc.gridy = 0;
        fbc.gridwidth = 2;
        formPanel.add(title, fbc);

        fbc.gridwidth = 1;

        // ===== Name =====
        fbc.gridx = 0;
        fbc.gridy = 1;
        formPanel.add(label("Full Name:"), fbc);
        fbc.gridx = 1;
        nameField = textField();
        formPanel.add(nameField, fbc);

        // ===== Email =====
        fbc.gridx = 0;
        fbc.gridy = 2;
        formPanel.add(label("Email:"), fbc);
        fbc.gridx = 1;
        emailField = textField();
        formPanel.add(emailField, fbc);

        // ===== Password =====
        fbc.gridx = 0;
        fbc.gridy = 3;
        formPanel.add(label("Password:"), fbc);
        fbc.gridx = 1;
        passwordField = passwordField();
        formPanel.add(passwordField, fbc);

        // ===== Phone =====
        fbc.gridx = 0;
        fbc.gridy = 4;
        formPanel.add(label("Phone Number:"), fbc);
        fbc.gridx = 1;
        phoneField = textField();
        formPanel.add(phoneField, fbc);

        // ===== Buttons =====
        fbc.gridy = 5;
        fbc.gridx = 0;
        registerButton = new JButton("Register");
        styleButton(registerButton, new Color(33, 150, 83));
        formPanel.add(registerButton, fbc);

        fbc.gridx = 1;
        backButton = new JButton("Back to Login");
        styleButton(backButton, new Color(220, 53, 69));
        formPanel.add(backButton, fbc);

        // Add form to background
        gbc.gridx = 0;
        gbc.gridy = 0;
        background.add(formPanel, gbc);
        add(background);

        // ===== Action Listeners =====
        registerButton.addActionListener(e -> handleRegistration());
        backButton.addActionListener(e -> {
            new LoginPage().setVisible(true);
            dispose();
        });
    }

    // ===== Helper Methods =====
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

    private JPasswordField passwordField() {
        JPasswordField pf = new JPasswordField(20);
        pf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        pf.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));
        return pf;
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 40));
    }

    // ===== Registration Handler =====
    private void handleRegistration() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String phone = phoneField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty()) {
            showCustomMessage("All fields are required.", "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            showCustomMessage("Please enter a valid email address.", "Invalid Email", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!phone.matches("\\d{10}")) {
            showCustomMessage("Please enter a valid 10-digit phone number.", "Invalid Phone", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            UserService userService = new UserService();
            String role = "user"; // default role for new registrations
            boolean success = userService.registerUser(name, email, password, phone);

            if (success) {
                showCustomMessage(
                        "Registration Successful!\n\nName: " + name +
                                "\nEmail: " + email +
                                "\nPhone: " + phone,
                        "Success", JOptionPane.INFORMATION_MESSAGE);

                new LoginPage().setVisible(true);
                dispose();
            } else {
                showCustomMessage("Registration failed. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception ex) {
            showCustomMessage("Error during registration: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showCustomMessage(String message, String title, int type) {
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
        SwingUtilities.invokeLater(() -> new RegistrationPage().setVisible(true));
    }
}
