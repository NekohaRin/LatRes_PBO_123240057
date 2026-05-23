package controller; // Package "controller" berisi logika bisnis dan komunikasi ke database

import database.DatabaseConnection; 
import model.User;                  
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class AuthController {

    public User login(String username, String password) {

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try {
            Connection conn = DatabaseConnection.getConnection();

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username); 
            ps.setString(2, password); 

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                    rs.getInt("id"),          
                    rs.getString("username"),  
                    rs.getString("password")   
                );
            }

        } catch (SQLException e) {
            System.err.println("Error saat login: " + e.getMessage());
        }

        return null;
    }
}