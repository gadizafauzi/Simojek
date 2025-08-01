/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import Model.Transaksi;

/**
 *
 * @author Lenovo
 */
public class TransaksiModel {
      public int getTotalTransaksi() {
        int total = 0;
        String query = "SELECT COUNT(*) AS total FROM payments";
        try (Connection conn = koneksiDatabase.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Gagal hitung total transaksi: " + e.getMessage());
        }
        return total;
    }

public List<Transaksi> getAllTransaksi() {
    List<Transaksi> list = new ArrayList<>();
    String query = "SELECT p.payment_id, u.full_name AS nama_user, u2.full_name AS nama_driver, " +
                   "p.jumlah, p.payment_method " +
                   "FROM payments p " +
                   "JOIN orders o ON p.order_id = o.order_id " +
                   "JOIN users u ON o.user_id = u.user_id " +
                   "JOIN drivers d ON o.driver_id = d.driver_id " +
                   "JOIN users u2 ON d.user_id = u2.user_id";  // ambil nama driver dari tabel users

    try (Connection conn = koneksiDatabase.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            Transaksi t = new Transaksi(
                rs.getInt("payment_id"),
                rs.getString("nama_user"),
                rs.getString("nama_driver"),
                rs.getDouble("jumlah"),
                rs.getString("payment_method")
            );
            list.add(t);
        }

    } catch (SQLException e) {
        System.out.println("Gagal ambil data transaksi: " + e.getMessage());
    }

    return list;
}


    // Tambah transaksi
    public boolean tambahTransaksi(int userId, int driverId, double jarak, double tarif, String metodePembayaran) {
        String query = "INSERT INTO orders (user_id, driver_id, jarak, tarif, metode_pembayaran) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = koneksiDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, userId);
            stmt.setInt(2, driverId);
            stmt.setDouble(3, jarak);
            stmt.setDouble(4, tarif);
            stmt.setString(5, metodePembayaran);

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Gagal tambah transaksi: " + e.getMessage());
            return false;
        }
    }
}



