package controller;

import database.DatabaseConnection;
import model.Sopir;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SopirController {

    public List<Sopir> getAllSopir() {
        List<Sopir> list = new ArrayList<>();
        String sql = "SELECT * FROM sopir";
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new Sopir(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("no_sim"),
                    rs.getString("no_hp")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error ambil data sopir: " + e.getMessage());
        }
        return list;
    }

    public List<Sopir> searchSopir(String keyword) {
        List<Sopir> list = new ArrayList<>();
        String sql = "SELECT * FROM sopir WHERE nama LIKE ? OR no_sim LIKE ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Sopir(
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("no_sim"),
                    rs.getString("no_hp")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error pencarian sopir: " + e.getMessage());
        }
        return list;
    }

    public boolean tambahSopir(String nama, String noSim, String noHp) {
        String sql = "INSERT INTO sopir (nama, no_sim, no_hp) VALUES (?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, noSim);
            ps.setString(3, noHp);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error tambah sopir: " + e.getMessage());
        }
        return false;
    }

    public boolean editSopir(int id, String nama, String noSim, String noHp) {
        String sql = "UPDATE sopir SET nama=?, no_sim=?, no_hp=? WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setString(2, noSim);
            ps.setString(3, noHp);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error edit sopir: " + e.getMessage());
        }
        return false;
    }

    public boolean hapusSopir(int id) {
        String sql = "DELETE FROM sopir WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error hapus sopir: " + e.getMessage());
        }
        return false;
    }
}