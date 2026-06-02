// src/dao/StokLogDAO.java
package dao;

import config.DatabaseConnection;
import model.StokLog;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StokLogDAO {
    
    public void insert(int idProduk, int idKasir, String jenisMutasi, 
                       int qtySebelum, int qtyPerubahan, int qtySesudah,
                       String sumberReferensi, String keterangan) throws SQLException {
        String sql = """
            INSERT INTO stok_log (id_produk, id_kasir, jenis_mutasi, qty_sebelum, 
                                  qty_perubahan, qty_sesudah, sumber_referensi, keterangan) 
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idProduk);
            stmt.setInt(2, idKasir);
            stmt.setString(3, jenisMutasi);
            stmt.setInt(4, qtySebelum);
            stmt.setInt(5, qtyPerubahan);
            stmt.setInt(6, qtySesudah);
            stmt.setString(7, sumberReferensi);
            stmt.setString(8, keterangan);
            stmt.executeUpdate();
        }
    }
    
    public List<StokLog> findAll() throws SQLException {
        List<StokLog> list = new ArrayList<>();
        String sql = """
            SELECT sl.*, p.kode_barang, p.nama_produk, k.nama_kasir 
            FROM stok_log sl
            JOIN produk p ON sl.id_produk = p.id_produk
            JOIN kasir k ON sl.id_kasir = k.id_kasir
            ORDER BY sl.tanggal DESC
        """;
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                StokLog log = new StokLog();
                log.setIdStokLog(rs.getInt("id_stok_log"));
                log.setIdProduk(rs.getInt("id_produk"));
                log.setIdKasir(rs.getInt("id_kasir"));
                log.setTanggal(rs.getTimestamp("tanggal").toLocalDateTime());
                log.setJenisMutasi(rs.getString("jenis_mutasi"));
                log.setQtySebelum(rs.getInt("qty_sebelum"));
                log.setQtyPerubahan(rs.getInt("qty_perubahan"));
                log.setQtySesudah(rs.getInt("qty_sesudah"));
                log.setSumberReferensi(rs.getString("sumber_referensi"));
                log.setKeterangan(rs.getString("keterangan"));
                log.setKodeBarang(rs.getString("kode_barang"));
                log.setNamaProduk(rs.getString("nama_produk"));
                log.setNamaKasir(rs.getString("nama_kasir"));
                list.add(log);
            }
        }
        return list;
    }
}
