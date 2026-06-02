// src/dao/ProdukDAO.java
package dao;

import config.DatabaseConnection;
import model.Produk;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdukDAO {
    
    public List<Produk> findAll() throws SQLException {
        List<Produk> list = new ArrayList<>();
        String sql = """
            SELECT p.*, k.nama_kategori, s.nama_supplier 
            FROM produk p 
            LEFT JOIN kategori k ON p.id_kategori = k.id_kategori
            LEFT JOIN supplier s ON p.id_supplier = s.id_supplier
            ORDER BY p.nama_produk
        """;
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }
    
    public Produk findByKode(String kode) throws SQLException {
        String sql = """
            SELECT p.*, k.nama_kategori, s.nama_supplier 
            FROM produk p 
            LEFT JOIN kategori k ON p.id_kategori = k.id_kategori
            LEFT JOIN supplier s ON p.id_supplier = s.id_supplier
            WHERE p.kode_barang = ?
        """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, kode);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }
        }
        return null;
    }
    
    public void insert(Produk p) throws SQLException {
        String sql = """
            INSERT INTO produk (kode_barang, nama_produk, id_kategori, id_supplier, 
                               harga_beli, harga_jual, stok, satuan, expired_date) 
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getKodeBarang());
            stmt.setString(2, p.getNamaProduk());
            stmt.setInt(3, p.getIdKategori());
            stmt.setInt(4, p.getIdSupplier());
            stmt.setBigDecimal(5, p.getHargaBeli());
            stmt.setBigDecimal(6, p.getHargaJual());
            stmt.setInt(7, p.getStok());
            stmt.setString(8, p.getSatuan());
            stmt.setDate(9, p.getExpiredDate() != null ? Date.valueOf(p.getExpiredDate()) : null);
            stmt.executeUpdate();
        }
    }
    
    public void updateStok(int idProduk, int newStok) throws SQLException {
        String sql = "UPDATE produk SET stok = ? WHERE id_produk = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, newStok);
            stmt.setInt(2, idProduk);
            stmt.executeUpdate();
        }
    }
    
    private Produk mapResultSet(ResultSet rs) throws SQLException {
        Produk p = new Produk();
        p.setIdProduk(rs.getInt("id_produk"));
        p.setKodeBarang(rs.getString("kode_barang"));
        p.setNamaProduk(rs.getString("nama_produk"));
        p.setIdKategori(rs.getInt("id_kategori"));
        p.setIdSupplier(rs.getInt("id_supplier"));
        p.setHargaBeli(rs.getBigDecimal("harga_beli"));
        p.setHargaJual(rs.getBigDecimal("harga_jual"));
        p.setStok(rs.getInt("stok"));
        p.setSatuan(rs.getString("satuan"));
        Date expDate = rs.getDate("expired_date");
        p.setExpiredDate(expDate != null ? expDate.toLocalDate() : null);
        p.setNamaKategori(rs.getString("nama_kategori"));
        p.setNamaSupplier(rs.getString("nama_supplier"));
        return p;
    }
}
