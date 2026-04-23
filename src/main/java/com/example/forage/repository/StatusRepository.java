package com.example.forage.repository;

import com.example.forage.connexion.dbconnexion;
import com.example.forage.model.Status;
import com.example.forage.model.StatusStatDTO;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StatusRepository {
    public List<Status> findAll() {
        List<Status> statuses = new ArrayList<>();
        String sql = "SELECT * FROM t_status";
        try (Connection conn = dbconnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                statuses.add(new Status(
                    rs.getInt("id"),
                    rs.getString("libelle")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return statuses;
    }

    public List<StatusStatDTO> getStatusStats() {
        List<StatusStatDTO> stats = new ArrayList<>();
        String sql = "SELECT s.id, s.libelle, " +
                     "(SELECT COUNT(*) FROM t_demande d WHERE " +
                     "(SELECT ds.id_status FROM t_demande_status ds WHERE ds.id_demande = d.id ORDER BY ds.id DESC LIMIT 1) = s.id) as count " +
                     "FROM t_status s";
        try (Connection conn = dbconnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                stats.add(new StatusStatDTO(
                    rs.getInt("id"),
                    rs.getString("libelle"),
                    rs.getInt("count")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stats;
    }
}
