/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudang;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class HistoryReturnFrame extends JFrame {

    private JTable tabel;
    private DefaultTableModel model;
    private JLabel lblTotal;

    public HistoryReturnFrame() {
        setTitle("History Return Pembelian");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        buildUI();
        muatData();
    }

    private void buildUI() {
        setLayout(new BorderLayout(0, 8));
        getContentPane().setBackground(new Color(30, 30, 45));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(20, 20, 35));
        header.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        JLabel lblJudul = new JLabel("RIWAYAT RETURN PEMBELIAN");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblJudul.setForeground(new Color(255, 165, 50));
        header.add(lblJudul, BorderLayout.WEST);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBackground(new Color(52, 120, 200)); btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnRefresh.setFocusPainted(false); btnRefresh.setBorderPainted(false);
        btnRefresh.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRefresh.addActionListener(e -> muatData());
        header.add(btnRefresh, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        String[] kolom = {"ID Return", "Kode Barang", "Nama Barang", "Supplier", "Jumlah", "Total Nilai", "Alasan", "Tanggal"};
        model = new DefaultTableModel(kolom, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(model);
        tabel.setBackground(new Color(30, 30, 48)); tabel.setForeground(Color.WHITE);
        tabel.setGridColor(new Color(60, 60, 85)); tabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabel.setRowHeight(28); tabel.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tabel.getTableHeader().setBackground(new Color(20, 20, 35));
        tabel.getTableHeader().setForeground(new Color(255, 165, 50));
        tabel.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        int[] lebar = {80, 90, 140, 130, 60, 110, 160, 130};
        for (int i = 0; i < lebar.length; i++) tabel.getColumnModel().getColumn(i).setPreferredWidth(lebar[i]);

        JScrollPane scroll = new JScrollPane(tabel);
        scroll.getViewport().setBackground(new Color(25, 25, 40));
        add(scroll, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(new Color(20, 20, 35));
        footer.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        lblTotal = new JLabel("Total Return: 0 transaksi");
        lblTotal.setForeground(new Color(200, 200, 200));
        lblTotal.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footer.add(lblTotal);
        add(footer, BorderLayout.SOUTH);
    }

    private void muatData() {
        model.setRowCount(0);
        double grandTotal = 0;
        int count = 0;
        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM return_pembelian ORDER BY tanggal DESC");
            while (rs.next()) {
                double total = rs.getDouble("total_nilai");
                grandTotal += total;
                count++;
                model.addRow(new Object[]{
                    rs.getString("id_return"), rs.getString("kode_barang"),
                    rs.getString("nama_barang"), rs.getString("nama_supplier"),
                    rs.getInt("jumlah_return"), "Rp " + String.format("%,.0f", total),
                    rs.getString("alasan_return"), rs.getString("tanggal")
                });
            }
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
        lblTotal.setText("Total Return: " + count + " transaksi  |  Total Nilai: Rp " + String.format("%,.0f", grandTotal));
    }
}


