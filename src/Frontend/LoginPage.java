package Frontend;

import backend.UserService;
import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton, clearButton;

    public LoginPage() {
        setTitle("Traffic Controller System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(true);

        // ===== Background Panel =====
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(230, 240, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== Form Panel =====
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setPreferredSize(new Dimension(450, 400));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(33, 70, 139), 3),
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));

        GridBagConstraints fbc = new GridBagConstraints();
        fbc.insets = new Insets(12, 12, 12, 12);
        fbc.fill = GridBagConstraints.HORIZONTAL;
        fbc.weightx = 1;

        // ===== Title =====
        JLabel title = new JLabel("Traffic Controller System", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(33, 70, 139));
        fbc.gridx = 0;
        fbc.gridy = 0;
        fbc.gridwidth = 2;
        formPanel.add(title, fbc);

        // ===== Email =====
        fbc.gridwidth = 1;
        fbc.gridx = 0;
        fbc.gridy = 1;
        formPanel.add(new JLabel("Email:"), fbc);

        fbc.gridx = 1;
        emailField = new JTextField(20);
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        emailField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));
        formPanel.add(emailField, fbc);

        // ===== Password =====
        fbc.gridx = 0;
        fbc.gridy = 2;
        formPanel.add(new JLabel("Password:"), fbc);

        fbc.gridx = 1;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));
        formPanel.add(passwordField, fbc);

        // ===== Buttons =====
        fbc.gridx = 0;
        fbc.gridy = 3;
        loginButton = new JButton("Login");
        styleButton(loginButton, new Color(33, 150, 83));
        formPanel.add(loginButton, fbc);

        fbc.gridx = 1;
        clearButton = new JButton("Clear");
        styleButton(clearButton, new Color(220, 53, 69));
        formPanel.add(clearButton, fbc);

        // ===== Registration Link =====
        fbc.gridx = 0;
        fbc.gridy = 4;
        fbc.gridwidth = 2;
        JLabel registerLink = new JLabel("<html><a href='#'>New Registration?</a></html>", SwingConstants.CENTER);
        registerLink.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        registerLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        formPanel.add(registerLink, fbc);

        // ===== Add form to background =====
        gbc.gridx = 0;
        gbc.gridy = 0;
        background.add(formPanel, gbc);
        add(background);

        // ===== Action Listeners =====
        loginButton.addActionListener(e -> handleLogin());
        clearButton.addActionListener(e -> {
            emailField.setText("");
            passwordField.setText("");
        });
        registerLink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                new RegistrationPage().setVisible(true);
                dispose();
            }
        });
    }

    // ===== Style Button =====
    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 40));
    }

    // ===== Handle Login =====
    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (email.isEmpty() || password.isEmpty()) {
            showCustomMessage("Please enter both email and password.", "Missing Fields", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UserService userService = new UserService();
        boolean isValid = userService.validateLogin(email, password);

        if (isValid) {
            // Derive username (you can also fetch from DB if needed)
            String username = email.split("@")[0];
            showCustomMessage("Login Successful!\nWelcome " + username + "!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // ✅ Open User Dashboard and pass both username & email
            new UserDashBoard(username, email).setVisible(true);
            dispose();
        } else {
            showCustomMessage("Invalid credentials. Try again or register a new account.", "Access Denied", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===== Custom Message Box =====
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
        SwingUtilities.invokeLater(() -> new LoginPage().setVisible(true));
    }
}
