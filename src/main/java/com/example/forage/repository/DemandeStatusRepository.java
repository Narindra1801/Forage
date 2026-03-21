package com.example.forage.repository;

import com.example.forage.connexion.dbconnexion;
import org.springframework.stereotype.Repository;
import java.sql.*;

@Repository
public class DemandeStatusRepository {
    public void updateStatus(int idDemande, int idStatus) {
        String sql = "INSERT INTO demande_status (id_demande, id_status, date_changement) VALUES (?, ?, CURRENT_TIMESTAMP)";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idDemande);
            pstmt.setInt(2, idStatus);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
