
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;


import java.util.*;
import java.sql.*; 
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.util.Timer;
import java.util.TimerTask;

import Model.OrderSession;
import View.formPaymentUserMobil;
import View.formDashboardUsers;
import View.formOrderBerhasil;
import Model.koneksiDatabase;
import Model.UserModel;
import Model.User;
import Model.GraphModel;
import Model.DriverModel;
//import Controller.HitungTarifController;

/**
 *
 * @author Lenovo
 */
public class PilihDriverMobilController {
    private formPaymentUserMobil view;
    private OrderSession session;
     private DriverModel driverModel = new DriverModel(); 
//    private HitungTarifController hitungTarif;

    public PilihDriverMobilController(formPaymentUserMobil view, OrderSession session) {
        this.view = view;
        this.session = session;
        
        tampilkanUserInfo();

        this.view.setOnConfirmListener(e -> {
            session.setDriverId(view.getSelectedDriverId());
            session.setPaymentMethod(view.getSelectedPaymentMethod());
            simpanKeDatabase();
        });
        
        this.view.setOnBackListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kembaliKeDashboard();
            }
        });


    }
    
    private void tampilkanUserInfo() {
        UserModel userModel = new UserModel();
        User user = userModel.getUserById(session.getUserId());
        if (user != null) {
            view.setUserData(user.getUsername(), user.getEmail());
        }
    }


    private void simpanKeDatabase() {
        try {
            // 🆕 Tambahkan kolom status saat insert
            String sqlOrder = "INSERT INTO orders (user_id, driver_id, lokasi_jemput, lokasi_tujuan, jarak_km, harga, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmtOrder = koneksiDatabase.getConnection().prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS);
            stmtOrder.setInt(1, session.getUserId());
            stmtOrder.setInt(2, session.getDriverId());
            stmtOrder.setString(3, session.getLokasiJemput());
            stmtOrder.setString(4, session.getLokasiTujuan());
            stmtOrder.setDouble(5, session.getJarakKm());
            stmtOrder.setDouble(6, session.getHarga());
            stmtOrder.setString(7, "menunggu"); // status awal
            stmtOrder.executeUpdate();

            ResultSet generatedKeys = stmtOrder.getGeneratedKeys();
            if (generatedKeys.next()) {
                int orderId = generatedKeys.getInt(1);

                String sqlPayment = "INSERT INTO payments (order_id, payment_method, jumlah) VALUES (?, ?, ?)";
                PreparedStatement stmtPay = koneksiDatabase.getConnection().prepareStatement(sqlPayment);
                stmtPay.setInt(1, orderId);
                stmtPay.setString(2, session.getPaymentMethod());
                stmtPay.setDouble(3, session.getHarga());
                stmtPay.executeUpdate();

                String namaDriver = driverModel.getNamaDriverById(session.getDriverId());
                int estimasi = hitungEstimasiJemput(session.getJarakKm());

                tampilkanPopupOrderBerhasil(namaDriver, estimasi);

                // 🆕 Jalankan proses otomatis perubahan status
                prosesStatusOtomatis(orderId, estimasi);

                view.dispose();
            }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Gagal menyimpan ke database");
            }
        }
    
    
    private void tampilkanPopupOrderBerhasil(String namaDriver, int estimasi) {
        formOrderBerhasil popup = new formOrderBerhasil();
        popup.setNamaDriver(namaDriver);
        popup.setJenisKendaraan(session.getJenisDriver());
        popup.setMetodePembayaran(session.getPaymentMethod());
        popup.setHarga("Rp " + String.format("%.2f", session.getHarga()));
        popup.setEstimasi(estimasi + " menit");
        popup.setVisible(true);
    }
    
    private void kembaliKeDashboard() {
        // Kembali ke formDashboardUser dan kirim kembali session & graph
        formDashboardUsers dashboard = new formDashboardUsers();
        GraphModel graph = new GraphModel();
        new HitungTarifController(dashboard, graph, session);
        dashboard.setVisible(true);
        view.dispose();
    }
    
    private int hitungEstimasiJemput(double jarak) {
        return (int) Math.ceil(jarak * 2); // misal: 2 menit per km
    }
    
    // 🆕 Method untuk ubah status otomatis
    private void prosesStatusOtomatis(int orderId, int estimasiMenit) {
    // Setelah 5 detik → "diperjalanan"
    new Timer().schedule(new TimerTask() {
        public void run() {
            try {
                String update = "UPDATE orders SET status = 'diperjalanan' WHERE order_id = ?";
                PreparedStatement stmt = koneksiDatabase.getConnection().prepareStatement(update);
                stmt.setInt(1, orderId);
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }, 5000);

    // Setelah estimasi → "selesai"
    new Timer().schedule(new TimerTask() {
        public void run() {
            try {
                String update = "UPDATE orders SET status = 'selesai' WHERE order_id = ?";
                PreparedStatement stmt = koneksiDatabase.getConnection().prepareStatement(update);
                stmt.setInt(1, orderId);
                stmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }, estimasiMenit * 60 * 1000); // konversi ke milidetik
}

    
    private String getNamaDriverById(int driverId) {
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





