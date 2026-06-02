-- pos_minimarket.sql

CREATE DATABASE pos_minimarket;
USE pos_minimarket;

-- Tabel Kategori
CREATE TABLE kategori (
    id_kategori INT AUTO_INCREMENT PRIMARY KEY,
    nama_kategori VARCHAR(100) NOT NULL,
    deskripsi TEXT
);

-- Tabel Supplier
CREATE TABLE supplier (
    id_supplier INT AUTO_INCREMENT PRIMARY KEY,
    nama_supplier VARCHAR(150) NOT NULL,
    kontak_person VARCHAR(100),
    telepon VARCHAR(20),
    alamat TEXT,
    email VARCHAR(100)
);

-- Tabel Kasir
CREATE TABLE kasir (
    id_kasir INT AUTO_INCREMENT PRIMARY KEY,
    nama_kasir VARCHAR(100) NOT NULL,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('admin', 'kasir') DEFAULT 'kasir',
    tanggal_bergabung DATE DEFAULT (CURRENT_DATE)
);

-- Tabel Produk
CREATE TABLE produk (
    id_produk INT AUTO_INCREMENT PRIMARY KEY,
    kode_barang VARCHAR(50) UNIQUE NOT NULL,
    nama_produk VARCHAR(150) NOT NULL,
    id_kategori INT,
    id_supplier INT,
    harga_beli DECIMAL(12,2) DEFAULT 0,
    harga_jual DECIMAL(12,2) DEFAULT 0,
    stok INT DEFAULT 0,
    satuan VARCHAR(30),
    expired_date DATE,
    FOREIGN KEY (id_kategori) REFERENCES kategori(id_kategori) ON DELETE SET NULL,
    FOREIGN KEY (id_supplier) REFERENCES supplier(id_supplier) ON DELETE SET NULL
);

-- Tabel Penjualan
CREATE TABLE penjualan (
    id_penjualan INT AUTO_INCREMENT PRIMARY KEY,
    tanggal DATETIME DEFAULT CURRENT_TIMESTAMP,
    id_kasir INT,
    total_harga DECIMAL(12,2) DEFAULT 0,
    bayar DECIMAL(12,2) DEFAULT 0,
    kembalian DECIMAL(12,2) DEFAULT 0,
    status ENUM('pending', 'selesai', 'batal') DEFAULT 'pending',
    FOREIGN KEY (id_kasir) REFERENCES kasir(id_kasir)
);

-- Tabel Detail Penjualan
CREATE TABLE detail_penjualan (
    id_detail_penjualan INT AUTO_INCREMENT PRIMARY KEY,
    id_penjualan INT,
    id_produk INT,
    qty INT DEFAULT 1,
    harga_saat_transaksi DECIMAL(12,2),
    subtotal DECIMAL(12,2),
    FOREIGN KEY (id_penjualan) REFERENCES penjualan(id_penjualan) ON DELETE CASCADE,
    FOREIGN KEY (id_produk) REFERENCES produk(id_produk)
);

-- Tabel Pembelian (Penerimaan Barang)
CREATE TABLE pembelian (
    id_pembelian INT AUTO_INCREMENT PRIMARY KEY,
    tanggal DATETIME DEFAULT CURRENT_TIMESTAMP,
    id_supplier INT,
    id_kasir INT,
    total DECIMAL(12,2) DEFAULT 0,
    status ENUM('pending', 'selesai', 'batal') DEFAULT 'pending',
    FOREIGN KEY (id_supplier) REFERENCES supplier(id_supplier),
    FOREIGN KEY (id_kasir) REFERENCES kasir(id_kasir)
);

-- Tabel Detail Pembelian
CREATE TABLE detail_pembelian (
    id_detail_pembelian INT AUTO_INCREMENT PRIMARY KEY,
    id_pembelian INT,
    id_produk INT,
    qty INT DEFAULT 1,
    harga_beli_saat_transaksi DECIMAL(12,2),
    subtotal DECIMAL(12,2),
    FOREIGN KEY (id_pembelian) REFERENCES pembelian(id_pembelian) ON DELETE CASCADE,
    FOREIGN KEY (id_produk) REFERENCES produk(id_produk)
);

-- Tabel Pembayaran
CREATE TABLE pembayaran (
    id_pembayaran INT AUTO_INCREMENT PRIMARY KEY,
    id_penjualan INT,
    tanggal_pembayaran DATETIME DEFAULT CURRENT_TIMESTAMP,
    metode ENUM('tunai', 'debit', 'kredit', 'qris') DEFAULT 'tunai',
    jumlah_dibayar DECIMAL(12,2),
    status ENUM('lunas', 'belum_lunas') DEFAULT 'lunas',
    FOREIGN KEY (id_penjualan) REFERENCES penjualan(id_penjualan)
);

-- Tabel Stok Log
CREATE TABLE stok_log (
    id_stok_log INT AUTO_INCREMENT PRIMARY KEY,
    id_produk INT,
    id_kasir INT,
    tanggal DATETIME DEFAULT CURRENT_TIMESTAMP,
    jenis_mutasi ENUM('masuk', 'keluar') NOT NULL,
    qty_sebelum INT,
    qty_perubahan INT,
    qty_sesudah INT,
    sumber_referensi VARCHAR(100),
    keterangan TEXT,
    FOREIGN KEY (id_produk) REFERENCES produk(id_produk),
    FOREIGN KEY (id_kasir) REFERENCES kasir(id_kasir)
);

-- Insert default admin (password: admin123)
INSERT INTO kasir (nama_kasir, username, password_hash, role) 
VALUES ('Administrator', 'admin', 'admin123', 'admin');

-- Sample data
INSERT INTO kategori (nama_kategori, deskripsi) VALUES 
('Makanan', 'Produk makanan ringan dan berat'),
('Minuman', 'Produk minuman'),
('Kebersihan', 'Produk kebersihan rumah tangga');

INSERT INTO supplier (nama_supplier, kontak_person, telepon, alamat, email) VALUES 
('PT Supplier Utama', 'Budi', '081234567890', 'Jakarta', 'supplier@email.com');
