/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.sql.*;

import Model.koneksiDatabase;
/**
 *
 * @author awaa
 */
public class OrderService {

    public static void updateStatusOrder(int orderId, String status) {
        try {
            String sql = "UPDATE orders SET status = ? WHERE order_id = ?";
            PreparedStatement stmt = koneksiDatabase.getConnection().prepareStatement(sql);
            stmt.setString(1, status);
            stmt.setInt(2, orderId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
