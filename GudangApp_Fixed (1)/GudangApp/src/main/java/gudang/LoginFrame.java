/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudang;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JLabel lblStatus;

    // akun yang valid (bisa ditambah)
    private final String[][] akun = {
        {"admin", "admin123"},
        {"gudang", "gudang456"}
    };

    public LoginFrame() {
        setTitle("Login - Sistem Gudang Barang");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        buildUI();
    }

    private void buildUI() {
        // Panel utama dengan warna latar
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 30, 45));
        add(panel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Judul
        JLabel lblJudul = new JLabel("SISTEM GUDANG BARANG", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblJudul.setForeground(new Color(255, 165, 50));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblJudul, gbc);

        JLabel lblSub = new JLabel("Manajemen Return Pembelian", SwingConstants.CENTER);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblSub.setForeground(new Color(150, 150, 180));
        gbc.gridy = 1;
        panel.add(lblSub, gbc);

        // Username
        gbc.gridy = 2; gbc.gridwidth = 1; gbc.gridx = 0;
        JLabel lblUser = new JLabel("Username:");
        lblUser.setForeground(Color.WHITE);
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lblUser, gbc);

        gbc.gridx = 1;
        txtUsername = new JTextField(15);
        styleField(txtUsername);
        panel.add(txtUsername, gbc);

        // Password
        gbc.gridy = 3; gbc.gridx = 0;
        JLabel lblPass = new JLabel("Password:");
        lblPass.setForeground(Color.WHITE);
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(lblPass, gbc);

        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        styleField(txtPassword);
        panel.add(txtPassword, gbc);

        // Tombol Login
        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2;
        btnLogin = new JButton("MASUK");
        btnLogin.setBackground(new Color(255, 140, 0));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLogin.setBorderPainted(false);
        btnLogin.setPreferredSize(new Dimension(0, 38));
        panel.add(btnLogin, gbc);

        // Label status error
        gbc.gridy = 5;
        lblStatus = new JLabel("", SwingConstants.CENTER);
        lblStatus.setForeground(new Color(255, 80, 80));
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panel.add(lblStatus, gbc);

        // Hint akun
        gbc.gridy = 6;
        JLabel lblHint = new JLabel("Hint: admin / admin123", SwingConstants.CENTER);
        lblHint.setForeground(new Color(100, 100, 130));
        lblHint.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        panel.add(lblHint, gbc);

        // Action
        btnLogin.addActionListener(e -> prosesLogin());
        txtPassword.addActionListener(e -> prosesLogin()); // Enter di password field
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(50, 50, 70));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 110)),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }

    private void prosesLogin() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());

        for (String[] akun : akun) {
            if (akun[0].equals(user) && akun[1].equals(pass)) {
                dispose();
                new MenuUtama().setVisible(true);
                return;
            }
        }

        lblStatus.setText("Username atau password salah!");
        txtPassword.setText("");
        txtPassword.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new LoginFrame().setVisible(true);
        });
    }
}

