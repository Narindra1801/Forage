package com.example.forage.repository;

import com.example.forage.connexion.dbconnexion;
import com.example.forage.model.DetailsDevis;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DetailsDevisRepository {
    public List<DetailsDevis> findByDevisId(int idDevis) {
        List<DetailsDevis> details = new ArrayList<>();
        String sql = "SELECT * FROM t_details_devis WHERE id_devis = ?";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idDevis);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    details.add(new DetailsDevis(
                        rs.getInt("id"),
                        rs.getInt("id_devis"),
                        rs.getString("libelle"),
                        rs.getDouble("pu"),
                        rs.getInt("quantite")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return details;
    }

    public void save(DetailsDevis detail) {
        String sql = "INSERT INTO t_details_devis (id_devis, libelle, pu, quantite) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, detail.getIdDevis());
            pstmt.setString(2, detail.getLibelle());
            pstmt.setDouble(3, detail.getPu());
            pstmt.setInt(4, detail.getQuantite());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
