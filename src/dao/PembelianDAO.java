// src/dao/PembelianDAO.java
package dao;

import config.DatabaseConnection;
import model.DetailPembelian;
import model.Pembelian;
import java.sql.*;

public class PembelianDAO {
    
    public int createPembelian(Pembelian pembelian) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        conn.setAutoCommit(false);
        
        try {
            // Insert pembelian
            String sqlPembelian = """
                INSERT INTO pembelian (id_supplier, id_kasir, total, status) 
                VALUES (?, ?, ?, 'selesai')
            """;
            PreparedStatement stmtPembelian = conn.prepareStatement(sqlPembelian, Statement.RETURN_GENERATED_KEYS);
            stmtPembelian.setInt(1, pembelian.getIdSupplier());
            stmtPembelian.setInt(2, pembelian.getIdKasir());
            stmtPembelian.setBigDecimal(3, pembelian.getTotal());
            stmtPembelian.executeUpdate();
            
            ResultSet rs = stmtPembelian.getGeneratedKeys();
            rs.next();
            int idPembelian = rs.getInt(1);
            
            // Insert detail & update stok
            String sqlDetail = """
                INSERT INTO detail_pembelian (id_pembelian, id_produk, qty, harga_beli_saat_transaksi, subtotal) 
                VALUES (?, ?, ?, ?, ?)
            """;
            PreparedStatement stmtDetail = conn.prepareStatement(sqlDetail);
            
            ProdukDAO produkDAO = new ProdukDAO();
            StokLogDAO stokLogDAO = new StokLogDAO();
            
            for (DetailPembelian detail : pembelian.getDetails()) {
                stmtDetail.setInt(1, idPembelian);
                stmtDetail.setInt(2, detail.getIdProduk());
                stmtDetail.setInt(3, detail.getQty());
                stmtDetail.setBigDecimal(4, detail.getHargaBeliSaatTransaksi());
                stmtDetail.setBigDecimal(5, detail.getSubtotal());
                stmtDetail.addBatch();
                
                // Get current stok
                String sqlStok = "SELECT stok FROM produk WHERE id_produk = ?";
                PreparedStatement stmtStok = conn.prepareStatement(sqlStok);
                stmtStok.setInt(1, detail.getIdProduk());
                ResultSet rsStok = stmtStok.executeQuery();
                rsStok.next();
                int stokSebelum = rsStok.getInt("stok");
                int stokSesudah = stokSebelum + detail.getQty();
                
                // Update stok
                produkDAO.updateStok(detail.getIdProduk(), stokSesudah);
                
                // Log stok
                stokLogDAO.insert(detail.getIdProduk(), pembelian.getIdKasir(), "masuk",
                    stokSebelum, detail.getQty(), stokSesudah,
                    "PEMBELIAN#" + idPembelian, "Penerimaan barang dari supplier");
            }
            stmtDetail.executeBatch();
            
            conn.commit();
            return idPembelian;
            
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }
}
