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
        String sql = "SELECT d.*, " +
                     "(SELECT s.libelle FROM t_demande_status ds JOIN t_status s ON ds.id_status = s.id WHERE ds.id_demande = d.id ORDER BY ds.id DESC LIMIT 1) as status_name, " +
                     "c.nom as client_name " +
                     "FROM t_demande d " +
                     "JOIN t_client c ON d.id_client = c.id " +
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
                    rs.getTimestamp("daty").toLocalDateTime(),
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
            pstmt.setTimestamp(4, Timestamp.valueOf(demande.getDaty()));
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
    public Demande findById(int id) {
        String sql = "SELECT d.*, " +
                     "(SELECT s.libelle FROM t_demande_status ds JOIN t_status s ON ds.id_status = s.id WHERE ds.id_demande = d.id ORDER BY ds.id DESC LIMIT 1) as status_name, " +
                     "c.nom as client_name " +
                     "FROM t_demande d " +
                     "JOIN t_client c ON d.id_client = c.id " +
                     "WHERE d.id = ?";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Demande(
                        rs.getInt("id"),
                        rs.getInt("id_client"),
                        rs.getString("district"),
                        rs.getString("lieu"),
                        rs.getTimestamp("daty").toLocalDateTime(),
                        rs.getString("status_name"),
                        rs.getString("client_name")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Demande> findByStatus(int idStatus) {
        List<Demande> demandes = new ArrayList<>();
        String sql = "SELECT d.*, " +
                     "(SELECT s.libelle FROM t_demande_status ds JOIN t_status s ON ds.id_status = s.id WHERE ds.id_demande = d.id ORDER BY ds.id DESC LIMIT 1) as status_name, " +
                     "c.nom as client_name " +
                     "FROM t_demande d " +
                     "JOIN t_client c ON d.id_client = c.id " +
                     "WHERE (SELECT ds.id_status FROM t_demande_status ds WHERE ds.id_demande = d.id ORDER BY ds.id DESC LIMIT 1) = ? " +
                     "ORDER BY d.id DESC";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idStatus);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    demandes.add(new Demande(
                        rs.getInt("id"),
                        rs.getInt("id_client"),
                        rs.getString("district"),
                        rs.getString("lieu"),
                        rs.getTimestamp("daty").toLocalDateTime(),
                        rs.getString("status_name"),
                        rs.getString("client_name")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return demandes;
    }

    public List<Demande> findByClient(int idClient) {
        List<Demande> demandes = new ArrayList<>();
        String sql = "SELECT d.*, " +
                     "(SELECT s.libelle FROM t_demande_status ds JOIN t_status s ON ds.id_status = s.id WHERE ds.id_demande = d.id ORDER BY ds.id DESC LIMIT 1) as status_name, " +
                     "c.nom as client_name " +
                     "FROM t_demande d " +
                     "JOIN t_client c ON d.id_client = c.id " +
                     "WHERE d.id_client = ? " +
                     "ORDER BY d.id DESC";
        try (Connection conn = dbconnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, idClient);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    demandes.add(new Demande(
                        rs.getInt("id"),
                        rs.getInt("id_client"),
                        rs.getString("district"),
                        rs.getString("lieu"),
                        rs.getTimestamp("daty").toLocalDateTime(),
                        rs.getString("status_name"),
                        rs.getString("client_name")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return demandes;
    }
}
