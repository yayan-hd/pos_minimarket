// src/dao/SupplierDAO.java
package dao;

import config.DatabaseConnection;
import model.Supplier;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAO {
    
    public List<Supplier> findAll() throws SQLException {
        List<Supplier> list = new ArrayList<>();
        String sql = "SELECT * FROM supplier ORDER BY nama_supplier";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Supplier s = new Supplier();
                s.setIdSupplier(rs.getInt("id_supplier"));
                s.setNamaSupplier(rs.getString("nama_supplier"));
                s.setKontakPerson(rs.getString("kontak_person"));
                s.setTelepon(rs.getString("telepon"));
                s.setAlamat(rs.getString("alamat"));
                s.setEmail(rs.getString("email"));
                list.add(s);
            }
        }
        return list;
    }
    
    public void insert(Supplier supplier) throws SQLException {
        String sql = "INSERT INTO supplier (nama_supplier, kontak_person, telepon, alamat, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, supplier.getNamaSupplier());
            stmt.setString(2, supplier.getKontakPerson());
            stmt.setString(3, supplier.getTelepon());
            stmt.setString(4, supplier.getAlamat());
            stmt.setString(5, supplier.getEmail());
            stmt.executeUpdate();
        }
    }
    
    public void update(Supplier supplier) throws SQLException {
        String sql = "UPDATE supplier SET nama_supplier=?, kontak_person=?, telepon=?, alamat=?, email=? WHERE id_supplier=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, supplier.getNamaSupplier());
            stmt.setString(2, supplier.getKontakPerson());
            stmt.setString(3, supplier.getTelepon());
            stmt.setString(4, supplier.getAlamat());
            stmt.setString(5, supplier.getEmail());
            stmt.setInt(6, supplier.getIdSupplier());
            stmt.executeUpdate();
        }
    }
    
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM supplier WHERE id_supplier = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
