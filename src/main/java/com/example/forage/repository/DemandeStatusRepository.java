package com.example.forage.repository;

import com.example.forage.connexion.dbconnexion;
import com.example.forage.model.DemandeStatus;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DemandeStatusRepository {
    public List<DemandeStatus> findAll() {
        List<DemandeStatus> list = new ArrayList<>();
        String sql = "SELECT * FROM t_demande_status";
        try (Connection conn = dbconnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new DemandeStatus(
                    rs.getInt("id"),
                    rs.getInt("id_demande"),
                    rs.getInt("id_status"),
                    rs.getDate("daty")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void updateStatus(int idDemande, int idStatus, Date daty) {
        String sql = "INSERT INTO t_demande_status (id_demande, id_status, daty) VALUES (?, ?, ?)";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idDemande);
            pstmt.setInt(2, idStatus);
            pstmt.setDate(3, daty);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
