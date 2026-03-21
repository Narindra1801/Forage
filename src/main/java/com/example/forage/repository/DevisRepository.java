package com.example.forage.repository;

import com.example.forage.connexion.dbconnexion;
import com.example.forage.model.Devis;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DevisRepository {
    public List<Devis> findAll() {
        List<Devis> devisList = new ArrayList<>();
        String sql = "SELECT * FROM t_devis";
        try (Connection conn = dbconnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                devisList.add(new Devis(
                    rs.getInt("id"),
                    rs.getInt("id_type_devis"),
                    rs.getInt("id_demande"),
                    rs.getDouble("montant_total"),
                    rs.getDate("daty")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return devisList;
    }

    public void save(Devis devis) {
        String sql = "INSERT INTO t_devis (id_type_devis, id_demande, montant_total, daty) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, devis.getIdTypeDevis());
            pstmt.setInt(2, devis.getIdDemande());
            pstmt.setDouble(3, devis.getMontantTotal());
            pstmt.setDate(4, devis.getDaty());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
