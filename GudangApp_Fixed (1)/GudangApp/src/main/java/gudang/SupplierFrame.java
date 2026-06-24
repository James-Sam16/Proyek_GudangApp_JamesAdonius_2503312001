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

public class SupplierFrame extends JFrame {

    private JTable tabel;
    private DefaultTableModel model;
    private JTextField txtKode, txtNama, txtTelepon, txtAlamat;
    private JButton btnTambah, btnEdit, btnHapus, btnBersih;

    public SupplierFrame() {
        setTitle("Data Supplier");
        setSize(680, 460);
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
            BorderFactory.createLineBorder(new Color(80, 80, 110)), "Form Supplier",
            0, 0, new Font("Segoe UI", Font.BOLD, 12), new Color(255, 165, 50)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        txtKode    = new JTextField(14); txtNama = new JTextField(14);
        txtTelepon = new JTextField(14); txtAlamat = new JTextField(14);
        String[] labels = {"Kode Supplier:", "Nama Supplier:", "Telepon:", "Alamat:"};
        JTextField[] fields = {txtKode, txtNama, txtTelepon, txtAlamat};
        int[][] pos = {{0,0},{2,0},{0,1},{2,1}};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = pos[i][0]; gbc.gridy = pos[i][1];
            JLabel lbl = new JLabel(labels[i]);
            lbl.setForeground(Color.WHITE); lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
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
        btnBersih = buatBtn("Bersih", new Color(90, 90, 120));
        btnPanel.add(btnTambah); btnPanel.add(btnEdit);
        btnPanel.add(btnHapus); btnPanel.add(btnBersih);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 4;
        formPanel.add(btnPanel, gbc);
        add(formPanel, BorderLayout.NORTH);

        String[] kolom = {"Kode Supplier", "Nama Supplier", "Telepon", "Alamat"};
        model = new DefaultTableModel(kolom, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(model);
        styleTable(tabel);
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.getViewport().setBackground(new Color(25, 25, 40));
        add(scroll, BorderLayout.CENTER);

        btnTambah.addActionListener(e -> tambahSupplier());
        btnEdit.addActionListener(e -> editSupplier());
        btnHapus.addActionListener(e -> hapusSupplier());
        btnBersih.addActionListener(e -> bersihForm());

        tabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tabel.getSelectedRow();
                if (row >= 0) {
                    txtKode.setText(model.getValueAt(row, 0).toString());
                    txtNama.setText(model.getValueAt(row, 1).toString());
                    txtTelepon.setText(model.getValueAt(row, 2).toString());
                    txtAlamat.setText(model.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void muatData() {
        model.setRowCount(0);
        for (Supplier s : DataStore.getSupplier()) {
            model.addRow(new Object[]{s.getKodeSupplier(), s.getNamaSupplier(), s.getTelepon(), s.getAlamat()});
        }
    }

    private void tambahSupplier() {
        String kode = txtKode.getText().trim(); String nama = txtNama.getText().trim();
        String telp = txtTelepon.getText().trim(); String almt = txtAlamat.getText().trim();
        if (kode.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kode dan Nama wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE); return;
        }
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO supplier VALUES (?,?,?,?)");
            ps.setString(1, kode); ps.setString(2, nama); ps.setString(3, telp); ps.setString(4, almt);
            ps.executeUpdate(); conn.close();
            muatData(); bersihForm();
            JOptionPane.showMessageDialog(this, "Supplier berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void editSupplier() {
        int row = tabel.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih supplier dulu!"); return; }
        try {
            String kode = model.getValueAt(row, 0).toString();
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE supplier SET nama_supplier=?, telepon=?, alamat=? WHERE kode_supplier=?");
            ps.setString(1, txtNama.getText().trim()); ps.setString(2, txtTelepon.getText().trim());
            ps.setString(3, txtAlamat.getText().trim()); ps.setString(4, kode);
            ps.executeUpdate(); conn.close();
            muatData(); bersihForm();
            JOptionPane.showMessageDialog(this, "Data supplier berhasil diubah!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void hapusSupplier() {
        int row = tabel.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih supplier dulu!"); return; }
        String kode = model.getValueAt(row, 0).toString();
        int confirm = JOptionPane.showConfirmDialog(this, "Hapus supplier " + kode + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM supplier WHERE kode_supplier=?");
                ps.setString(1, kode); ps.executeUpdate(); conn.close();
                muatData(); bersihForm();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }

    private void bersihForm() {
        txtKode.setText(""); txtNama.setText(""); txtTelepon.setText(""); txtAlamat.setText("");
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
        btn.setPreferredSize(new Dimension(90, 32));
        return btn;
    }
}

