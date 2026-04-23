package com.example.forage.repository;

import com.example.forage.connexion.dbconnexion;
import com.example.forage.model.DemandeStatus;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DemandeStatusRepository {
    public List<DemandeStatus> findAll() {
        List<DemandeStatus> list = new ArrayList<>();
        String sql = "SELECT ds.*, c.nom as client_name, d.district, d.lieu " +
                     "FROM t_demande_status ds " +
                     "LEFT JOIN t_demande d ON ds.id_demande = d.id " +
                     "LEFT JOIN t_client c ON d.id_client = c.id " +
                     "ORDER BY ds.daty DESC";
        try (Connection conn = dbconnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new DemandeStatus(
                    rs.getInt("id"),
                    rs.getInt("id_demande"),
                    rs.getInt("id_status"),
                    rs.getTimestamp("daty").toLocalDateTime(),
                    rs.getString("observation"),
                    rs.getString("client_name"),
                    rs.getString("district"),
                    rs.getString("lieu")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<DemandeStatus> findByDemande(int idDemande) {
        List<DemandeStatus> list = new ArrayList<>();
        String sql = "SELECT ds.*, c.nom as client_name, d.district, d.lieu " +
                     "FROM t_demande_status ds " +
                     "LEFT JOIN t_demande d ON ds.id_demande = d.id " +
                     "LEFT JOIN t_client c ON d.id_client = c.id " +
                     "WHERE ds.id_demande = ? " +
                     "ORDER BY ds.daty DESC";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idDemande);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new DemandeStatus(
                        rs.getInt("id"),
                        rs.getInt("id_demande"),
                        rs.getInt("id_status"),
                        rs.getTimestamp("daty").toLocalDateTime(),
                        rs.getString("observation"),
                        rs.getString("client_name"),
                        rs.getString("district"),
                        rs.getString("lieu")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void updateStatus(int idDemande, int idStatus, LocalDateTime daty, String observation) {
        String sql = "INSERT INTO t_demande_status (id_demande, id_status, daty, observation) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idDemande);
            pstmt.setInt(2, idStatus);
            pstmt.setTimestamp(3, Timestamp.valueOf(daty));
            pstmt.setString(4, observation);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateObservation(int id, String observation) {
        String sql = "UPDATE t_demande_status SET observation = ? WHERE id = ?";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, observation);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM t_demande_status WHERE id = ?";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
