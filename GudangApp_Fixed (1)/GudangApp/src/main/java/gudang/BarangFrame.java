/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudang;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BarangFrame extends JFrame {

    private JTable tabel;
    private DefaultTableModel model;
    private JTextField txtKode, txtNama, txtStok, txtHarga, txtKodeSupplier;
    private JButton btnTambah, btnEdit, btnHapus, btnBersih;

    public BarangFrame() {
        setTitle("Data Barang");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        buildUI();
        muatData();
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(30, 30, 45));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(40, 40, 60));
        formPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 110)), "Form Barang",
            0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(255, 165, 50)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] labelTeks = {"Kode Barang:", "Nama Barang:", "Stok:", "Harga Beli:", "Kode Supplier:"};
        txtKode         = new JTextField(12);
        txtNama         = new JTextField(12);
        txtStok         = new JTextField(12);
        txtHarga        = new JTextField(12);
        txtKodeSupplier = new JTextField(12);
        JTextField[] fields = {txtKode, txtNama, txtStok, txtHarga, txtKodeSupplier};

        for (int i = 0; i < labelTeks.length; i++) {
            if (i == 0) { gbc.gridx = 0; gbc.gridy = 0; }
            else if (i == 1) { gbc.gridx = 2; gbc.gridy = 0; }
            else if (i == 2) { gbc.gridx = 0; gbc.gridy = 1; }
            else if (i == 3) { gbc.gridx = 2; gbc.gridy = 1; }
            else { gbc.gridx = 0; gbc.gridy = 2; }

            JLabel lbl = new JLabel(labelTeks[i]);
            lbl.setForeground(Color.WHITE);
            lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            formPanel.add(lbl, gbc);
            gbc.gridx++;
            styleField(fields[i]);
            formPanel.add(fields[i], gbc);
        }

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        btnPanel.setBackground(new Color(40, 40, 60));
        btnTambah = buatBtn("Tambah", new Color(52, 160, 80));
        btnEdit   = buatBtn("Edit", new Color(200, 140, 30));
        btnHapus  = buatBtn("Hapus", new Color(200, 60, 60));
        btnBersih = buatBtn("Bersihkan", new Color(90, 90, 120));
        btnPanel.add(btnTambah); btnPanel.add(btnEdit);
        btnPanel.add(btnHapus); btnPanel.add(btnBersih);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 4;
        formPanel.add(btnPanel, gbc);
        add(formPanel, BorderLayout.NORTH);

        String[] kolom = {"Kode", "Nama Barang", "Stok", "Harga Beli", "Kode Supplier"};
        model = new DefaultTableModel(kolom, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(model);
        styleTable(tabel);
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.getViewport().setBackground(new Color(25, 25, 40));
        add(scroll, BorderLayout.CENTER);

        btnTambah.addActionListener(e -> tambahBarang());
        btnEdit.addActionListener(e -> editBarang());
        btnHapus.addActionListener(e -> hapusBarang());
        btnBersih.addActionListener(e -> bersihForm());

        tabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tabel.getSelectedRow();
                if (row >= 0) {
                    txtKode.setText(model.getValueAt(row, 0).toString());
                    txtNama.setText(model.getValueAt(row, 1).toString());
                    txtStok.setText(model.getValueAt(row, 2).toString());
                    txtHarga.setText(model.getValueAt(row, 3).toString());
                    txtKodeSupplier.setText(model.getValueAt(row, 4).toString());
                }
            }
        });
    }

    private void muatData() {
        model.setRowCount(0);
        for (Barang b : DataStore.getBarang()) {
            model.addRow(new Object[]{b.getKodeBarang(), b.getNamaBarang(), b.getStok(), b.getHargaBeli(), b.getKodeSupplier()});
        }
    }

    private void tambahBarang() {
        try {
            String kode = txtKode.getText().trim();
            String nama = txtNama.getText().trim();
            int stok = Integer.parseInt(txtStok.getText().trim());
            double harga = Double.parseDouble(txtHarga.getText().trim());
            String kodeSupplier = txtKodeSupplier.getText().trim();

            if (kode.isEmpty() || nama.isEmpty() || kodeSupplier.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua field wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (DataStore.cariBarang(kode) != null) {
                JOptionPane.showMessageDialog(this, "Kode barang sudah ada!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO barang VALUES (?,?,?,?,?)");
            ps.setString(1, kode); ps.setString(2, nama);
            ps.setInt(3, stok); ps.setDouble(4, harga); ps.setString(5, kodeSupplier);
            ps.executeUpdate();
            conn.close();

            muatData(); bersihForm();
            JOptionPane.showMessageDialog(this, "Barang berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Stok dan Harga harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error database: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editBarang() {
        int row = tabel.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih barang dulu!"); return; }
        try {
            String kode = model.getValueAt(row, 0).toString();
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE barang SET nama_barang=?, stok=?, harga_beli=?, kode_supplier=? WHERE kode_barang=?");
            ps.setString(1, txtNama.getText().trim());
            ps.setInt(2, Integer.parseInt(txtStok.getText().trim()));
            ps.setDouble(3, Double.parseDouble(txtHarga.getText().trim()));
            ps.setString(4, txtKodeSupplier.getText().trim());
            ps.setString(5, kode);
            ps.executeUpdate();
            conn.close();
            muatData(); bersihForm();
            JOptionPane.showMessageDialog(this, "Data berhasil diubah!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusBarang() {
        int row = tabel.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih barang dulu!"); return; }
        String kode = model.getValueAt(row, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus barang " + kode + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM barang WHERE kode_barang=?");
                ps.setString(1, kode);
                ps.executeUpdate();
                conn.close();
                muatData(); bersihForm();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }

    private void bersihForm() {
        txtKode.setText(""); txtNama.setText(""); txtStok.setText("");
        txtHarga.setText(""); txtKodeSupplier.setText("");
        tabel.clearSelection();
    }

    private void styleField(JTextField f) {
        f.setBackground(new Color(50, 50, 70)); f.setForeground(Color.WHITE);
        f.setCaretColor(Color.WHITE); f.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 110)),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)));
    }

    private void styleTable(JTable t) {
        t.setBackground(new Color(30, 30, 48)); t.setForeground(Color.WHITE);
        t.setGridColor(new Color(60, 60, 85)); t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        t.setRowHeight(28);
        t.getTableHeader().setBackground(new Color(20, 20, 35));
        t.getTableHeader().setForeground(new Color(255, 165, 50));
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        t.setSelectionBackground(new Color(255, 140, 0, 120));
    }

    private JButton buatBtn(String teks, Color warna) {
        JButton btn = new JButton(teks);
        btn.setBackground(warna); btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(100, 32));
        return btn;
    }
}

