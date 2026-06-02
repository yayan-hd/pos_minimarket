// src/dao/PenjualanDAO.java
package dao;

import config.DatabaseConnection;
import model.DetailPenjualan;
import model.Penjualan;
import java.sql.*;
import java.math.BigDecimal;

public class PenjualanDAO {
    
    public int createPenjualan(Penjualan penjualan) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        conn.setAutoCommit(false);
        
        try {
            // Insert penjualan
            String sqlPenjualan = """
                INSERT INTO penjualan (id_kasir, total_harga, bayar, kembalian, status) 
                VALUES (?, ?, ?, ?, 'selesai')
            """;
            PreparedStatement stmtPenjualan = conn.prepareStatement(sqlPenjualan, Statement.RETURN_GENERATED_KEYS);
            stmtPenjualan.setInt(1, penjualan.getIdKasir());
            stmtPenjualan.setBigDecimal(2, penjualan.getTotalHarga());
            stmtPenjualan.setBigDecimal(3, penjualan.getBayar());
            stmtPenjualan.setBigDecimal(4, penjualan.getKembalian());
            stmtPenjualan.executeUpdate();
            
            ResultSet rs = stmtPenjualan.getGeneratedKeys();
            rs.next();
            int idPenjualan = rs.getInt(1);
            
            // Insert detail penjualan & update stok
            String sqlDetail = """
                INSERT INTO detail_penjualan (id_penjualan, id_produk, qty, harga_saat_transaksi, subtotal) 
                VALUES (?, ?, ?, ?, ?)
            """;
            PreparedStatement stmtDetail = conn.prepareStatement(sqlDetail);
            
            ProdukDAO produkDAO = new ProdukDAO();
            StokLogDAO stokLogDAO = new StokLogDAO();
            
            for (DetailPenjualan detail : penjualan.getDetails()) {
                stmtDetail.setInt(1, idPenjualan);
                stmtDetail.setInt(2, detail.getIdProduk());
                stmtDetail.setInt(3, detail.getQty());
                stmtDetail.setBigDecimal(4, detail.getHargaSaatTransaksi());
                stmtDetail.setBigDecimal(5, detail.getSubtotal());
                stmtDetail.addBatch();
                
                // Get current stok
                String sqlStok = "SELECT stok FROM produk WHERE id_produk = ?";
                PreparedStatement stmtStok = conn.prepareStatement(sqlStok);
                stmtStok.setInt(1, detail.getIdProduk());
                ResultSet rsStok = stmtStok.executeQuery();
                rsStok.next();
                int stokSebelum = rsStok.getInt("stok");
                int stokSesudah = stokSebelum - detail.getQty();
                
                // Update stok
                produkDAO.updateStok(detail.getIdProduk(), stokSesudah);
                
                // Log stok
                stokLogDAO.insert(detail.getIdProduk(), penjualan.getIdKasir(), "keluar",
                    stokSebelum, detail.getQty(), stokSesudah, 
                    "PENJUALAN#" + idPenjualan, "Penjualan produk");
            }
            stmtDetail.executeBatch();
            
            // Insert pembayaran
            String sqlPembayaran = """
                INSERT INTO pembayaran (id_penjualan, metode, jumlah_dibayar, status) 
                VALUES (?, 'tunai', ?, 'lunas')
            """;
            PreparedStatement stmtPembayaran = conn.prepareStatement(sqlPembayaran);
            stmtPembayaran.setInt(1, idPenjualan);
            stmtPembayaran.setBigDecimal(2, penjualan.getBayar());
            stmtPembayaran.executeUpdate();
            
            conn.commit();
            return idPenjualan;
            
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }
}
