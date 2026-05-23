package controller;

import database.DatabaseConnection;
import model.Kendaraan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class KendaraanController {


    public List<Kendaraan> getAllKendaraan() {
        List<Kendaraan> list = new ArrayList<>();

        String sql = "SELECT * FROM kendaraan"; 
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Kendaraan(
                    rs.getInt("id"),
                    rs.getString("plat_nomor"),
                    rs.getString("jenis"),
                    rs.getString("merk")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error ambil data kendaraan: " + e.getMessage());
        }
        return list;
    }


    public List<Kendaraan> searchKendaraan(String keyword) {
        List<Kendaraan> list = new ArrayList<>();

        String sql = "SELECT * FROM kendaraan WHERE plat_nomor LIKE ? OR merk LIKE ?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%"); 
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Kendaraan(
                    rs.getInt("id"),
                    rs.getString("plat_nomor"),
                    rs.getString("jenis"),
                    rs.getString("merk")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error pencarian kendaraan: " + e.getMessage());
        }
        return list;
    }


    public boolean tambahKendaraan(String platNomor, String jenis, String merk) {

        String sql = "INSERT INTO kendaraan (plat_nomor, jenis, merk) VALUES (?, ?, ?)";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, platNomor);
            ps.setString(2, jenis);
            ps.setString(3, merk);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error tambah kendaraan: " + e.getMessage());
        }
        return false;
    }

    public boolean editKendaraan(int id, String platNomor, String jenis, String merk) {
        String sql = "UPDATE kendaraan SET plat_nomor=?, jenis=?, merk=? WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, platNomor);
            ps.setString(2, jenis);
            ps.setString(3, merk);
            ps.setInt(4, id); 
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error edit kendaraan: " + e.getMessage());
        }
        return false;
    }


    public boolean hapusKendaraan(int id) {
        String sql = "DELETE FROM kendaraan WHERE id=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error hapus kendaraan: " + e.getMessage());
        }
        return false;
    }
}