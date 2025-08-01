/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Lenovo
 */
public class DriverModel {
    // Ambil semua data driver (JOIN tabel users)
    public List<Driver> getAllDrivers() {
        List<Driver> list = new ArrayList<>();
        String query = "SELECT d.driver_id, u.full_name, d.jenis_kendaraan, d.plat_kendaraan, d.is_available " +
                       "FROM drivers d JOIN users u ON d.user_id = u.user_id";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("driver_id");
                String nama = rs.getString("full_name");
                String kendaraan = rs.getString("jenis_kendaraan");
                String plat = rs.getString("plat_kendaraan");
                String status = rs.getBoolean("is_available") ? "Tersedia" : "Tidak Tersedia";

                list.add(new Driver(id, nama, kendaraan, plat, status));
            }
        } catch (SQLException e) {
            System.out.println("Gagal ambil data driver: " + e.getMessage());
        }

        return list;
    }

    // Tambah driver baru
    public boolean tambahDriver(int userId, String kendaraan, String plat, boolean status) {
        String query = "INSERT INTO drivers (user_id, jenis_kendaraan, plat_kendaraan, is_available) VALUES (?, ?, ?, ?)";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, userId);
            stmt.setString(2, kendaraan);
            stmt.setString(3, plat);
            stmt.setBoolean(4, status);

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Gagal tambah driver: " + e.getMessage());
            return false;
        }
    }

    // Edit driver berdasarkan ID
    public boolean editDriver(int driverId, String kendaraan, String plat, boolean status) {
        String query = "UPDATE drivers SET jenis_kendaraan = ?, plat_kendaraan = ?, is_available = ? WHERE driver_id = ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, kendaraan);
            stmt.setString(2, plat);
            stmt.setBoolean(3, status);
            stmt.setInt(4, driverId);

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Gagal edit driver: " + e.getMessage());
            return false;
        }
    }

    // Hapus driver berdasarkan ID
    public boolean deleteDriver(int driverId) {
        String query = "DELETE FROM drivers WHERE driver_id = ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, driverId);
            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Gagal hapus driver: " + e.getMessage());
            return false;
        }
    }

    // Ambil list user yang ber-role "driver"
    public List<User1> getListUserDriver() {
        List<User1> list = new ArrayList<>();
        String query = "SELECT user_id, full_name, username, email, role FROM users WHERE role = 'driver'";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("user_id");
                String nama = rs.getString("full_name");
                String username = rs.getString("username");
                String email = rs.getString("email");
                String role = rs.getString("role");

                list.add(new User1(id, nama, username, email, role));
            }

        } catch (SQLException e) {
            System.out.println("Gagal ambil list user driver: " + e.getMessage());
        }

        return list;
    } 
    
//    public List<Driver> searchDriver(String keyword) {
//        List<Driver> list = new ArrayList<>();
//        String query = "SELECT d.driver_id, u.full_name, d.jenis_kendaraan, d.plat_kendaraan, d.is_available " +
//                       "FROM drivers d JOIN users u ON d.user_id = u.user_id " +
//                       "WHERE u.full_name LIKE ? OR d.plat_kendaraan LIKE ?";
//
//        try (Connection conn = koneksiDatabase.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(query)) {
//
//            String wildcard = "%" + keyword + "%";
//            stmt.setString(1, wildcard);
//            stmt.setString(2, wildcard);
//
//            ResultSet rs = stmt.executeQuery();
//            while (rs.next()) {
//                list.add(new Driver(
//                    rs.getInt("driver_id"),
//                    rs.getString("full_name"),
//                    rs.getString("jenis_kendaraan"),
//                    rs.getString("plat_kendaraan"),
//                    rs.getBoolean("is_available") ? "Tersedia" : "Tidak Tersedia"
//                ));
//            }
//
//        } catch (SQLException e) {
//            System.out.println("Gagal cari driver: " + e.getMessage());
//        }
//
//        return list;
//    }
    
    public List<Driver> searchDriver(String keyword) {
        List<Driver> list = new ArrayList<>();
        String query = "SELECT d.driver_id, u.full_name, d.jenis_kendaraan, d.plat_kendaraan, d.is_available " +
                       "FROM drivers d JOIN users u ON d.user_id = u.user_id " +
                       "WHERE u.full_name LIKE ? OR d.plat_kendaraan LIKE ?";

        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            String wildcard = "%" + keyword + "%";
            stmt.setString(1, wildcard);
            stmt.setString(2, wildcard);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("driver_id");
                String nama = rs.getString("full_name");
                String kendaraan = rs.getString("jenis_kendaraan");
                String plat = rs.getString("plat_kendaraan");
                String status = rs.getBoolean("is_available") ? "Tersedia" : "Tidak Tersedia";

                list.add(new Driver(id, nama, kendaraan, plat, status));
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari driver: " + e.getMessage());
        }

        return list;
    }
    
    public int getTotalDriver() {
        int total = 0;
        String query = "SELECT COUNT(*) FROM drivers";
        try (Connection conn = koneksiDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Gagal hitung total driver: " + e.getMessage());
        }
        return total;
    }
    
    
    public String getNamaDriverById(int driverId) {
        String namaDriver = "Tidak Diketahui";
        String sql = """
            SELECT u.full_name 
            FROM drivers d 
            JOIN users u ON d.user_id = u.user_id 
            WHERE d.driver_id = ?
        """;

        try (PreparedStatement stmt = koneksiDatabase.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, driverId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                namaDriver = rs.getString("full_name");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return namaDriver;
    }
    


}






