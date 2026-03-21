package com.example.forage.repository;

import com.example.forage.connexion.dbconnexion;
import com.example.forage.model.Status;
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
                    rs.getInt("id_demande_status"),
                    rs.getString("libelle")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return statuses;
    }
}
