/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudang;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ReturnFrame extends JFrame {

    private JTextField txtKodeBarang, txtNamaBarang, txtKodeSupplier, txtNamaSupplier;
    private JTextField txtHargaSatuan, txtJumlah, txtTotalNilai;
    private JTextArea txtAlasan;
    private JButton btnCariBarang, btnProses, btnBersih;

    public ReturnFrame() {
        setTitle("Return Pembelian");
        setSize(520, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        buildUI();
    }

    private void buildUI() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 30, 45));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        add(panel);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblJudul = new JLabel("FORM RETURN PEMBELIAN", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblJudul.setForeground(new Color(255, 165, 50));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        panel.add(lblJudul, gbc);
        gbc.gridwidth = 1;

        gbc.gridy = 1; gbc.gridx = 0; panel.add(buatLabel("Kode Barang:"), gbc);
        gbc.gridx = 1; txtKodeBarang = new JTextField(); styleField(txtKodeBarang); panel.add(txtKodeBarang, gbc);
        gbc.gridx = 2; btnCariBarang = buatBtn("Cari", new Color(52, 120, 200));
        btnCariBarang.setPreferredSize(new Dimension(70, 30)); panel.add(btnCariBarang, gbc);

        gbc.gridy = 2; gbc.gridx = 0; panel.add(buatLabel("Nama Barang:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtNamaBarang = new JTextField(); txtNamaBarang.setEditable(false);
        styleField(txtNamaBarang); txtNamaBarang.setBackground(new Color(40, 40, 58)); panel.add(txtNamaBarang, gbc);

        gbc.gridy = 3; gbc.gridx = 0; gbc.gridwidth = 1; panel.add(buatLabel("Harga Satuan:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtHargaSatuan = new JTextField(); txtHargaSatuan.setEditable(false);
        styleField(txtHargaSatuan); txtHargaSatuan.setBackground(new Color(40, 40, 58)); panel.add(txtHargaSatuan, gbc);

        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 1; panel.add(buatLabel("Kode Supplier:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtKodeSupplier = new JTextField(); txtKodeSupplier.setEditable(false);
        styleField(txtKodeSupplier); txtKodeSupplier.setBackground(new Color(40, 40, 58)); panel.add(txtKodeSupplier, gbc);

        gbc.gridy = 5; gbc.gridx = 0; gbc.gridwidth = 1; panel.add(buatLabel("Nama Supplier:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtNamaSupplier = new JTextField(); txtNamaSupplier.setEditable(false);
        styleField(txtNamaSupplier); txtNamaSupplier.setBackground(new Color(40, 40, 58)); panel.add(txtNamaSupplier, gbc);

        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 1; panel.add(buatLabel("Jumlah Return:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtJumlah = new JTextField(); styleField(txtJumlah); panel.add(txtJumlah, gbc);

        gbc.gridy = 7; gbc.gridx = 0; gbc.gridwidth = 1; panel.add(buatLabel("Alasan Return:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.ipady = 50;
        txtAlasan = new JTextArea(3, 15);
        txtAlasan.setBackground(new Color(50, 50, 70)); txtAlasan.setForeground(Color.WHITE);
        txtAlasan.setCaretColor(Color.WHITE); txtAlasan.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtAlasan.setLineWrap(true); txtAlasan.setWrapStyleWord(true);
        txtAlasan.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 110)));
        panel.add(new JScrollPane(txtAlasan), gbc);
        gbc.ipady = 0;

        gbc.gridy = 8; gbc.gridx = 0; gbc.gridwidth = 1; panel.add(buatLabel("Total Nilai Return:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        txtTotalNilai = new JTextField(); txtTotalNilai.setEditable(false);
        styleField(txtTotalNilai);
        txtTotalNilai.setBackground(new Color(40, 55, 40));
        txtTotalNilai.setForeground(new Color(100, 220, 100));
        txtTotalNilai.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(txtTotalNilai, gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnPanel.setBackground(new Color(30, 30, 45));
        btnProses = buatBtn("Proses Return", new Color(200, 100, 30));
        btnProses.setPreferredSize(new Dimension(140, 35));
        btnBersih = buatBtn("Bersihkan", new Color(90, 90, 120));
        btnBersih.setPreferredSize(new Dimension(110, 35));
        btnPanel.add(btnProses); btnPanel.add(btnBersih);

        gbc.gridy = 9; gbc.gridx = 0; gbc.gridwidth = 3;
        panel.add(btnPanel, gbc);

        btnCariBarang.addActionListener(e -> cariBarang());
        txtKodeBarang.addActionListener(e -> cariBarang());
        btnProses.addActionListener(e -> prosesReturn());
        btnBersih.addActionListener(e -> bersihForm());
        txtJumlah.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) { hitungTotal(); }
        });
    }

    private void cariBarang() {
        String kode = txtKodeBarang.getText().trim();
        Barang b = DataStore.cariBarang(kode);
        if (b == null) {
            JOptionPane.showMessageDialog(this, "Barang '" + kode + "' tidak ditemukan!", "Tidak Ditemukan", JOptionPane.WARNING_MESSAGE);
            bersihInfoBarang(); return;
        }
        txtNamaBarang.setText(b.getNamaBarang());
        txtHargaSatuan.setText(String.valueOf(b.getHargaBeli()));
        txtKodeSupplier.setText(b.getKodeSupplier());
        Supplier s = DataStore.cariSupplier(b.getKodeSupplier());
        txtNamaSupplier.setText(s != null ? s.getNamaSupplier() : "Tidak ditemukan");
        hitungTotal(); txtJumlah.requestFocus();
    }

    private void hitungTotal() {
        try {
            double harga = Double.parseDouble(txtHargaSatuan.getText().trim());
            int jumlah = Integer.parseInt(txtJumlah.getText().trim());
            txtTotalNilai.setText("Rp " + String.format("%,.0f", harga * jumlah));
        } catch (NumberFormatException ex) { txtTotalNilai.setText(""); }
    }

    private void prosesReturn() {
        String kodeBarang   = txtKodeBarang.getText().trim();
        String namaBarang   = txtNamaBarang.getText().trim();
        String kodeSupplier = txtKodeSupplier.getText().trim();
        String namaSupplier = txtNamaSupplier.getText().trim();
        String alasan       = txtAlasan.getText().trim();

        if (kodeBarang.isEmpty() || namaBarang.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cari barang dulu!", "Peringatan", JOptionPane.WARNING_MESSAGE); return;
        }
        if (alasan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Alasan return wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE); return;
        }

        int jumlah;
        try {
            jumlah = Integer.parseInt(txtJumlah.getText().trim());
            if (jumlah <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Jumlah harus angka lebih dari 0!", "Error", JOptionPane.ERROR_MESSAGE); return;
        }

        Barang b = DataStore.cariBarang(kodeBarang);
        if (b == null) return;
        if (jumlah > b.getStok()) {
            JOptionPane.showMessageDialog(this, "Jumlah return melebihi stok (" + b.getStok() + ")!", "Error Stok", JOptionPane.ERROR_MESSAGE); return;
        }

        int konfirm = JOptionPane.showConfirmDialog(this,
            "Konfirmasi Return:\nBarang  : " + namaBarang + "\nJumlah  : " + jumlah +
            "\nSupplier: " + namaSupplier + "\nAlasan  : " + alasan +
            "\nTotal   : " + txtTotalNilai.getText() + "\n\nLanjutkan?",
            "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (konfirm != JOptionPane.YES_OPTION) return;

        try {
            Connection conn = DBConnection.getConnection();

            // Kurangi stok
            PreparedStatement ps1 = conn.prepareStatement("UPDATE barang SET stok=stok-? WHERE kode_barang=?");
            ps1.setInt(1, jumlah); ps1.setString(2, kodeBarang); ps1.executeUpdate();

            // Simpan return
            String idReturn = DataStore.generateIdReturn();
            double total = jumlah * b.getHargaBeli();
            PreparedStatement ps2 = conn.prepareStatement(
                "INSERT INTO return_pembelian VALUES (?,?,?,?,?,?,?,?,NOW())");
            ps2.setString(1, idReturn); ps2.setString(2, kodeBarang); ps2.setString(3, namaBarang);
            ps2.setString(4, kodeSupplier); ps2.setString(5, namaSupplier);
            ps2.setInt(6, jumlah); ps2.setString(7, alasan); ps2.setDouble(8, total);
            ps2.executeUpdate(); conn.close();

            JOptionPane.showMessageDialog(this, "✅ Return berhasil!\nID Return: " + idReturn, "Sukses", JOptionPane.INFORMATION_MESSAGE);
            bersihForm();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void bersihForm() {
        txtKodeBarang.setText(""); bersihInfoBarang();
        txtJumlah.setText(""); txtAlasan.setText(""); txtTotalNilai.setText("");
    }

    private void bersihInfoBarang() {
        txtNamaBarang.setText(""); txtHargaSatuan.setText("");
        txtKodeSupplier.setText(""); txtNamaSupplier.setText(""); txtTotalNilai.setText("");
    }

    private JLabel buatLabel(String teks) {
        JLabel lbl = new JLabel(teks);
        lbl.setForeground(Color.WHITE); lbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        return lbl;
    }

    private void styleField(JTextField f) {
        f.setBackground(new Color(50, 50, 70)); f.setForeground(Color.WHITE);
        f.setCaretColor(Color.WHITE); f.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 110)),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)));
    }

    private JButton buatBtn(String teks, Color warna) {
        JButton btn = new JButton(teks);
        btn.setBackground(warna); btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }
}

