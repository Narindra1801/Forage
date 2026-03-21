package com.example.forage.repository;

import com.example.forage.connexion.dbconnexion;
import com.example.forage.model.TypeDevis;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TypeDevisRepository {
    public List<TypeDevis> findAll() {
        List<TypeDevis> types = new ArrayList<>();
        String sql = "SELECT * FROM t_type_devis";
        try (Connection conn = dbconnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                types.add(new TypeDevis(
                    rs.getInt("id"),
                    rs.getString("libelle")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return types;
    }

    public void save(TypeDevis typeDevis) {
        String sql = "INSERT INTO t_type_devis (libelle) VALUES (?)";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, typeDevis.getLibelle());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
