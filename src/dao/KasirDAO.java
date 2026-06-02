// src/dao/KasirDAO.java
package dao;

import config.DatabaseConnection;
import model.Kasir;
import java.sql.*;

public class KasirDAO {
    
    public Kasir login(String username, String password) throws SQLException {
        String sql = "SELECT * FROM kasir WHERE username = ? AND password_hash = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Kasir kasir = new Kasir();
                kasir.setIdKasir(rs.getInt("id_kasir"));
                kasir.setNamaKasir(rs.getString("nama_kasir"));
                kasir.setUsername(rs.getString("username"));
                kasir.setRole(rs.getString("role"));
                return kasir;
            }
        }
        return null;
    }
}
