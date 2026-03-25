package com.example.forage.repository;

import com.example.forage.connexion.dbconnexion;
import com.example.forage.model.Demande;
import org.springframework.stereotype.Repository;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DemandeRepository {
    public List<Demande> findAll() {
        List<Demande> demandes = new ArrayList<>();
        String sql = "SELECT d.*, s.libelle as status_name, c.nom as client_name " +
                     "FROM t_demande d " +
                     "JOIN t_client c ON d.id_client = c.id " +
                     "LEFT JOIN (SELECT id_demande, MAX(id) as last_id FROM t_demande_status GROUP BY id_demande) last_ds ON d.id = last_ds.id_demande " +
                     "LEFT JOIN t_demande_status ds ON last_ds.last_id = ds.id " +
                     "LEFT JOIN t_status s ON ds.id_status = s.id " +
                     "ORDER BY d.id DESC";
        try (Connection conn = dbconnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                demandes.add(new Demande(
                    rs.getInt("id"),
                    rs.getInt("id_client"),
                    rs.getString("district"),
                    rs.getString("lieu"),
                    rs.getDate("daty"),
                    rs.getString("status_name"),
                    rs.getString("client_name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return demandes;
    }

    public int save(Demande demande) {
        String sql = "INSERT INTO t_demande (id_client, district, lieu, daty) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, demande.getIdClient());
            pstmt.setString(2, demande.getDistrict());
            pstmt.setString(3, demande.getLieu());
            pstmt.setDate(4, demande.getDaty());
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

    // public void deleteByid(Long id) {
        
    // }

}
