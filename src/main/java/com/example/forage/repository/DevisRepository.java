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
                    rs.getTimestamp("daty").toLocalDateTime()
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return devisList;
    }

    public int save(Devis devis) {
        String sql = "INSERT INTO t_devis (id_type_devis, id_demande, montant_total, daty) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, devis.getIdTypeDevis());
            pstmt.setInt(2, devis.getIdDemande());
            pstmt.setDouble(3, devis.getMontantTotal());
            pstmt.setTimestamp(4, Timestamp.valueOf(devis.getDaty()));
            pstmt.executeUpdate();
            
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    public List<Devis> findByDemande(int idDemande) {
        List<Devis> devisList = new ArrayList<>();
        String sql = "SELECT * FROM t_devis WHERE id_demande = ?";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idDemande);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    devisList.add(new Devis(
                        rs.getInt("id"),
                        rs.getInt("id_type_devis"),
                        rs.getInt("id_demande"),
                        rs.getDouble("montant_total"),
                        rs.getTimestamp("daty").toLocalDateTime()
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return devisList;
    }

    public List<Devis> findByTypeDevis(int idType) {
        List<Devis> devisList = new ArrayList<>();
        String sql = "SELECT * FROM t_devis WHERE id_type_devis = ?";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idType);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    devisList.add(new Devis(
                        rs.getInt("id"),
                        rs.getInt("id_type_devis"),
                        rs.getInt("id_demande"),
                        rs.getDouble("montant_total"),
                        rs.getTimestamp("daty").toLocalDateTime()
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return devisList;
    }

    public double getChiffreAffaireGlobal() {
    double ca = 0;
    String sql = "SELECT SUM(montant_total) as ca_total FROM t_devis";
    
        try (Connection conn = dbconnexion.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                ca = rs.getDouble("ca_total");
            }
        } catch (SQLException e) { 
            e.printStackTrace(); 
        }
        return ca;
    }
}
