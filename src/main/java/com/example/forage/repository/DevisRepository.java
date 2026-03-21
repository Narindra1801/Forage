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
        String sql = "SELECT * FROM devis";
        try (Connection conn = dbconnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                devisList.add(new Devis(
                    rs.getInt("id"),
                    rs.getInt("id_client"),
                    rs.getInt("id_type_devis"),
                    rs.getTimestamp("date_creation"),
                    rs.getDouble("montant_total")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return devisList;
    }
}
