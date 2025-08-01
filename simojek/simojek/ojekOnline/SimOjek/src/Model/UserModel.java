/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import Model.koneksiDatabase;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Model.User1;


//import java.sql.*;
/**
 *
 * @author Lenovo
 */
public class UserModel {
    private String currentRole;

    public String getCurrentRole() {
        return currentRole;
    }
    
    
    public boolean register(String fullName, String username, String email, String password) {
        String hashedPassword = HashUtil.sha256(password); // HASH di sini

        String query = "INSERT INTO users (full_name, username, email, password) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, fullName);
            stmt.setString(2, username);
            stmt.setString(3, email);
            stmt.setString(4, HashUtil.sha256(password)); 

            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Gagal register: " + e.getMessage());
            return false;
        }
    }
    
   public String login(String usernameOrEmail, String password) {
        String query = "SELECT * FROM users WHERE (username = ? OR email = ?) AND password = ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, usernameOrEmail);
            stmt.setString(2, usernameOrEmail);
            stmt.setString(3, HashUtil.sha256(password)); // hash dulu password-nya
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                currentRole = rs.getString("role");
                return currentRole;  // return rolenya
            }
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }
    
    public boolean resetPassword(String email, String newPassword) {
        String query = "UPDATE users SET password = ? WHERE email = ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, HashUtil.sha256(newPassword)); // pastikan password di-hash
            stmt.setString(2, email);

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (Exception e) {
            System.out.println("Reset password gagal: " + e.getMessage());
            return false;
        }
    }

    public boolean isEmailExist(String email) {
        String query = "SELECT * FROM users WHERE email = ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("Cek email gagal: " + e.getMessage());
            return false;
        }
    }
    
    
//    public int getUserIdByUsername(String username) {
//        int id = -1;
//        String query = "SELECT id FROM users WHERE username = ?";
//        try (Connection conn = koneksiDatabase.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(query)) {
//
//            stmt.setString(1, username);
//            ResultSet rs = stmt.executeQuery();
//            if (rs.next()) {
//                id = rs.getInt("id");
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return id;
//    }
    
    public int getUserIdByUsernameOrEmail(String usernameOrEmail) {
        String query = "SELECT user_id FROM users WHERE username = ? OR email = ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, usernameOrEmail);
            stmt.setString(2, usernameOrEmail);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("user_id");  // GANTI "id" jadi "user_id"
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;  // jika tidak ditemukan
    }


    public User getUserById(int userId) {
    User user = null;

        try {
            Connection conn = koneksiDatabase.getConnection();
            String sql = "SELECT username, email FROM users WHERE user_id = ?"; // diperbaiki
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String username = rs.getString("username");
                String email = rs.getString("email");
                user = new User(userId, username, email);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }
    
    
    
    public List<User1> getAllUsers() {
        List<User1> users = new ArrayList<>();
        String query = "SELECT user_id, full_name, username, email, role FROM users";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("user_id");
                String name = rs.getString("full_name");
                String username = rs.getString("username");
                String email = rs.getString("email");
                String role = rs.getString("role");

                users.add(new User1(id, name, username, email, role));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
    
    public boolean tambahUser(String fullName, String username, String email, String password, String role) {
        String query = "INSERT INTO users (full_name, username, email, password, role) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, fullName);
            stmt.setString(2, username);
            stmt.setString(3, email);
            stmt.setString(4, HashUtil.sha256(password));
            stmt.setString(5, role);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Tambah user gagal: " + e.getMessage());
            return false;
        }
    }
    
    public boolean updateUser(int userId, String fullName, String email, String role) {
        String query = "UPDATE users SET full_name = ?, email = ?, role = ? WHERE user_id = ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, fullName);
            stmt.setString(2, email);
            stmt.setString(3, role);
            stmt.setInt(4, userId);

            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Update user gagal: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteUser(int userId) {
        String query = "DELETE FROM users WHERE user_id = ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, userId);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Hapus user gagal: " + e.getMessage());
            return false;
        }
    }

    public boolean editUser(int userId, String fullName, String username, String email, String password, String role) {
        String query;

        if (password == null || password.trim().isEmpty()) {
            query = "UPDATE users SET full_name = ?, username = ?, email = ?, role = ? WHERE user_id = ?";
        } else {
            query = "UPDATE users SET full_name = ?, username = ?, email = ?, password = ?, role = ? WHERE user_id = ?";
        }

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, fullName);
            stmt.setString(2, username);
            stmt.setString(3, email);

            if (password == null || password.trim().isEmpty()) {
                stmt.setString(4, role);
                stmt.setInt(5, userId);
            } else {
                stmt.setString(4, HashUtil.sha256(password));
                stmt.setString(5, role);
                stmt.setInt(6, userId);
            }

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Edit user gagal: " + e.getMessage());
            return false;
        }
    }

    public List<User1> cariUser(String keyword) {
        List<User1> hasil = new ArrayList<>();
        String query = "SELECT user_id, full_name, username, email, role FROM users " +
                       "WHERE full_name LIKE ? OR username LIKE ? OR email LIKE ? OR role LIKE ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            String wildcard = "%" + keyword + "%";
            stmt.setString(1, wildcard);
            stmt.setString(2, wildcard);
            stmt.setString(3, wildcard);
            stmt.setString(4, wildcard);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("user_id");
                String name = rs.getString("full_name");
                String username = rs.getString("username");
                String email = rs.getString("email");
                String role = rs.getString("role");

                hasil.add(new User1(id, name, username, email, role));
            }

        } catch (SQLException e) {
            System.out.println("Cari user gagal: " + e.getMessage());
        }

        return hasil;
    }
    
    public int getTotalUser() {
        int total = 0;
        String query = "SELECT COUNT(*) FROM users WHERE role = 'customer'";
        try (Connection conn = koneksiDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Gagal hitung total user: " + e.getMessage());
        }
        return total;
    }
    

}




