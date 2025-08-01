/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


import View.formDataUser;
import View.formDataDriver;
import View.formDataTransaksi;
import View.formDashboardAdmin;

import Model.UserModel;
import Model.DriverModel;
import Model.TransaksiModel;


/**
 *
 * @author Lenovo
 */
public class DashboardAdminController {
    private formDashboardAdmin view;
           
    private UserModel userModel;
    private DriverModel driverModel;
    private TransaksiModel transaksiModel; // atau TransaksiModel

    public DashboardAdminController(formDashboardAdmin view) {
        this.view = view;
        this.view = view;
        this.userModel = new UserModel();
        this.driverModel = new DriverModel();
        this.transaksiModel = new TransaksiModel();

        // Listener untuk klik Data User
        this.view.setDataUserClickListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                formDataUser dataUser = new formDataUser();
                new DataUserController(dataUser); // aktifkan controllernya
                dataUser.setVisible(true);
                view.dispose(); // tutup dashboard sekarang
            }
        });

        // Listener untuk klik Data Driver
        this.view.setDataDriverClickListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                formDataDriver dataDriver = new formDataDriver();
                new DataDriverController(dataDriver);
                dataDriver.setVisible(true);
                view.dispose();
            }
        });

        // Listener untuk klik Transaksi
        this.view.setTransaksiClickListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                formDataTransaksi transaksi = new formDataTransaksi();
                new TransaksiController(transaksi);
                transaksi.setVisible(true);
                view.dispose();
            }
        });
        


        tampilkanStatistik();
    }
    
    


 

    private void tampilkanStatistik() {
        int totalUser = userModel.getTotalUser();
        int totalDriver = driverModel.getTotalDriver();
        int totalTransaksi = transaksiModel.getTotalTransaksi();

        view.setTotalUser(totalUser);
        view.setTotalDriver(totalDriver);
        view.setTotalTransaksi(totalTransaksi);
    }
}




