-- Jalankan script ini di MySQL / HeidiSQL / phpMyAdmin

CREATE DATABASE IF NOT EXISTS db_gudang;
USE db_gudang;

-- Tabel supplier
CREATE TABLE IF NOT EXISTS supplier (
    kode_supplier VARCHAR(10) PRIMARY KEY,
    nama_supplier VARCHAR(100) NOT NULL,
    telepon       VARCHAR(20),
    alamat        VARCHAR(200)
);

-- Tabel barang
CREATE TABLE IF NOT EXISTS barang (
    kode_barang   VARCHAR(10) PRIMARY KEY,
    nama_barang   VARCHAR(100) NOT NULL,
    stok          INT NOT NULL DEFAULT 0,
    harga_beli    DOUBLE NOT NULL DEFAULT 0,
    kode_supplier VARCHAR(10),
    FOREIGN KEY (kode_supplier) REFERENCES supplier(kode_supplier)
);

-- Tabel return pembelian
CREATE TABLE IF NOT EXISTS return_pembelian (
    id_return     VARCHAR(10) PRIMARY KEY,
    kode_barang   VARCHAR(10),
    nama_barang   VARCHAR(100),
    kode_supplier VARCHAR(10),
    nama_supplier VARCHAR(100),
    jumlah_return INT,
    alasan_return TEXT,
    total_nilai   DOUBLE,
    tanggal       DATETIME DEFAULT NOW()
);

-- Data contoh (opsional, boleh dihapus)
INSERT IGNORE INTO supplier VALUES ('SUP001', 'PT Maju Jaya', '081234567890', 'Jl. Sudirman No. 1');
INSERT IGNORE INTO supplier VALUES ('SUP002', 'CV Berkah', '082233445566', 'Jl. Gatot Subroto No. 5');

INSERT IGNORE INTO barang VALUES ('BRG001', 'Laptop ASUS', 10, 8000000, 'SUP001');
INSERT IGNORE INTO barang VALUES ('BRG002', 'Mouse Logitech', 25, 150000, 'SUP001');
INSERT IGNORE INTO barang VALUES ('BRG003', 'Keyboard Mechanical', 15, 350000, 'SUP002');
