/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudang;

import javax.swing.*;
import java.awt.*;

public class MenuUtama extends JFrame {

    public MenuUtama() {
        setTitle("Sistem Gudang Barang - Menu Utama");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        buildUI();
    }

    private void buildUI() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 30, 45));
        add(panel);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(20, 20, 35));
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel lblJudul = new JLabel("SISTEM GUDANG BARANG");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblJudul.setForeground(new Color(255, 165, 50));
        header.add(lblJudul, BorderLayout.WEST);

        JButton btnLogout = new JButton("Keluar");
        btnLogout.setBackground(new Color(180, 60, 60));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnLogout.setFocusPainted(false);
        btnLogout.setBorderPainted(false);
        btnLogout.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin mau keluar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });
        header.add(btnLogout, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);

        // Grid menu tombol
        JPanel grid = new JPanel(new GridLayout(2, 2, 15, 15));
        grid.setBackground(new Color(30, 30, 45));
        grid.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        grid.add(buatTombolMenu("📦  Data Barang", "Kelola stok dan info barang", new Color(52, 120, 200), e -> new BarangFrame().setVisible(true)));
        grid.add(buatTombolMenu("🔄  Return Pembelian", "Proses return barang ke supplier", new Color(200, 100, 30), e -> new ReturnFrame().setVisible(true)));
        grid.add(buatTombolMenu("📋  History Return", "Lihat riwayat semua return", new Color(60, 160, 100), e -> new HistoryReturnFrame().setVisible(true)));
        grid.add(buatTombolMenu("🏢  Data Supplier", "Kelola daftar supplier", new Color(130, 60, 180), e -> new SupplierFrame().setVisible(true)));

        panel.add(grid, BorderLayout.CENTER);

        // Footer info
        JLabel lblFooter = new JLabel("Aplikasi Gudang Barang v1.0", SwingConstants.CENTER);
        lblFooter.setForeground(new Color(80, 80, 110));
        lblFooter.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblFooter.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        panel.add(lblFooter, BorderLayout.SOUTH);
    }

    private JButton buatTombolMenu(String teks, String deskripsi, Color warna, java.awt.event.ActionListener action) {
        JButton btn = new JButton("<html><center><b style='font-size:13px'>" + teks + "</b><br><span style='font-size:10px;color:#cccccc'>" + deskripsi + "</span></center></html>");
        btn.setBackground(warna);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(220, 100));
        btn.addActionListener(action);

        // Efek hover
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = warna;
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(originalColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(originalColor);
            }
        });

        return btn;
    }
}

