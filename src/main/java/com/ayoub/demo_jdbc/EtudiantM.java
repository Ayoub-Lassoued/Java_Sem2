package com.ayoub.demo_jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class EtudiantM {
    private Connection cn = connexion.getCn();
    public boolean create(Etudiant o) {
        String sql = "insert into Etudiant (nom, prenom, filiere, sexe) values (?, ?, ?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, o.getNom());
            ps.setString(2, o.getPrenom());
            ps.setString(3, o.getFiliere());
            ps.setString(4, o.getSexe());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur  " + e.getMessage());
            return false;
        }
    }
    public boolean delete(Etudiant o) {
        String sql = "delete from Etudiant where id = ?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, o.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur delete : " + e.getMessage());
            return false;
        }
    }
    public boolean update(Etudiant o) {
        String sql = "update Etudiant set nom=?, prenom=?, filiere=?, sexe=? where id=?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, o.getNom());
            ps.setString(2, o.getPrenom());
            ps.setString(3, o.getFiliere());
            ps.setString(4, o.getSexe());
            ps.setInt(5, o.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    public Etudiant findById(int id) {
        String sql = "select * from Etudiant where id = ?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Etudiant(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("sexe"),
                        rs.getString("filiere")
                );
            }
        } catch (SQLException e) {
            System.out.println("Erreur find : " + e.getMessage());
        }
        return null;
    }
    public List<Etudiant> findAll() {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT * FROM Etudiant";
        try (Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(new Etudiant(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("sexe"),
                        rs.getString("filiere")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erreur findAll : " + e.getMessage());
        }
        return liste;
    }





}
