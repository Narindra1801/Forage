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
        String sql = "SELECT * FROM t_demande";
        try (Connection conn = dbconnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                demandes.add(new Demande(
                    rs.getInt("id"),
                    rs.getInt("id_client"),
                    rs.getString("district"),
                    rs.getString("lieu"),
                    rs.getDate("daty")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return demandes;
    }

    public void save(Demande demande) {
        String sql = "INSERT INTO t_demande (id_client, district, lieu, daty) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, demande.getIdClient());
            pstmt.setString(2, demande.getDistrict());
            pstmt.setString(3, demande.getLieu());
            pstmt.setDate(4, demande.getDaty());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // public void deleteByid(Long id) {
        
    // }

}
