package Frontend;

import backend.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ManageUsers extends JFrame {

    private JTable userTable;
    private DefaultTableModel model;
    private JButton addButton, editButton, deleteButton, backButton;
    private String adminName;
    private UserService userService;

    public ManageUsers(String adminName) {
        this.adminName = adminName;
        this.userService = new UserService();

        setTitle("Manage Users - Traffic Controller System");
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

        JLabel titleLabel = new JLabel("Manage Users", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.add(titleLabel, BorderLayout.CENTER);

        background.add(header, BorderLayout.NORTH);

        // ===== User Table =====
        String[] columns = {"ID", "Full Name", "Email", "Phone"};
        model = new DefaultTableModel(columns, 0);
        userTable = new JTable(model);
        userTable.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        userTable.setRowHeight(28);
        userTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));

        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(33, 70, 139), 2, true));
        background.add(scrollPane, BorderLayout.CENTER);

        // ===== Buttons =====
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(230, 240, 255));

        addButton = new JButton("Add User");
        editButton = new JButton("Edit User");
        deleteButton = new JButton("Delete User");
        backButton = new JButton("Back to Dashboard");

        styleButton(addButton, new Color(33, 150, 83));
        styleButton(editButton, new Color(255, 165, 0));
        styleButton(deleteButton, new Color(220, 53, 69));
        styleButton(backButton, new Color(33, 70, 139));

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        background.add(buttonPanel, BorderLayout.SOUTH);
        add(background);

        // ===== Load Data from DB =====
        loadUsersFromDB();

        // ===== Button Actions =====
        addButton.addActionListener(e -> showAddDialog());
        editButton.addActionListener(e -> showEditDialog());
        deleteButton.addActionListener(e -> deleteUser());
        backButton.addActionListener(e -> {
            new AdminDashboard(adminName).setVisible(true);
            dispose();
        });
    }

    // ✅ Load all users from DB
    private void loadUsersFromDB() {
        try (ResultSet rs = userService.getAllUsers()) {
            model.setRowCount(0);
            while (rs != null && rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading users: " + e.getMessage());
        }
    }

    // ✅ Add User
    private void showAddDialog() {
        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextField phone = new JTextField();
        JTextField password = new JTextField();

        Object[] fields = {
                "Full Name:", name,
                "Email:", email,
                "Phone:", phone,
                "Password:", password
        };

        int option = JOptionPane.showConfirmDialog(this, fields,
                "Add New User", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            boolean success = userService.addUser(
                    name.getText(),
                    email.getText(),
                    phone.getText(),
                    password.getText()
            );

            if (success) {
                JOptionPane.showMessageDialog(this, "✅ User added successfully!");
                loadUsersFromDB();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Failed to add user!");
            }
        }
    }

    // ✅ Edit User
    private void showEditDialog() {
        int row = userTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to edit!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        JTextField name = new JTextField(model.getValueAt(row, 1).toString());
        JTextField email = new JTextField(model.getValueAt(row, 2).toString());
        JTextField phone = new JTextField(model.getValueAt(row, 3).toString());

        Object[] fields = {
                "Full Name:", name,
                "Email:", email,
                "Phone:", phone
        };

        int option = JOptionPane.showConfirmDialog(this, fields,
                "Edit User", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            boolean success = userService.updateUser(
                    id, name.getText(), email.getText(), phone.getText()
            );

            if (success) {
                JOptionPane.showMessageDialog(this, "✅ User updated successfully!");
                loadUsersFromDB();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Failed to update user!");
            }
        }
    }

    // ✅ Delete User
    private void deleteUser() {
        int row = userTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this user?",
                "Confirm Deletion", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = userService.deleteUser(id);
            if (success) {
                JOptionPane.showMessageDialog(this, "✅ User deleted successfully!");
                loadUsersFromDB();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Failed to delete user!");
            }
        }
    }

    // ===== Button Style =====
    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(160, 40));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ManageUsers("Admin").setVisible(true));
    }
}
