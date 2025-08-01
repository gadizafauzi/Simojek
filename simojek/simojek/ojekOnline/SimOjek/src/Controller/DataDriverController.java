/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import View.formDataDriver;
import View.formDashboardAdmin;
import Model.DriverModel;
import Model.Driver;
import Model.UserModel;
import Model.User1;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class DataDriverController {
    private formDataDriver view;
    private DriverModel driverModel;
    private UserModel userModel;

    public DataDriverController(formDataDriver view) {
        this.view = view;
        this.driverModel = new DriverModel();
        this.userModel = new UserModel();

        // Listener tombol Tambah
        view.setTambahListener(e -> tambahDriver());

        // Listener tombol Edit
        view.setEditListener(e -> editDriver());

        // Listener tombol Hapus
        view.setHapusListener(e -> hapusDriver());

        // Listener klik tabel
        view.setTableClickListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isiFormDariTabel();
            }
        });

        // Listener search
        view.setSearchListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                cariDriver(view.getSearchText());
            }
        });
        
        view.setBackListener(e -> {
            formDashboardAdmin dashboard = new formDashboardAdmin();
            new DashboardAdminController(dashboard);
            dashboard.setVisible(true);
            view.dispose(); // tutup form sekarang
        });


        // Panggil isi ComboBox dan Tabel saat awal
        loadDriverNamesToComboBox();
        loadTableDriver();
    }

    private void loadDriverNamesToComboBox() {
        List<User1> drivers = driverModel.getListUserDriver(); // hanya yang role = 'driver'
        view.setComboBoxNamaDrivers(drivers); // implementasikan di formDataDriver
    }



    private void tambahDriver() {
        User1 selectedUser = view.getSelectedDriver();
        if (selectedUser == null) {
            JOptionPane.showMessageDialog(view, "Pilih driver dari ComboBox terlebih dahulu!");
            return;
        }

        int userId = selectedUser.getUserId();
        String kendaraan = view.getKendaraan();
        String plat = view.getPlat();
        boolean status = view.getStatus().equals("Tersedia");

        boolean sukses = driverModel.tambahDriver(userId, kendaraan, plat, status);
        if (sukses) {
            JOptionPane.showMessageDialog(view, "Driver berhasil ditambahkan!");
            loadTableDriver();
            view.clearForm();
        } else {
            JOptionPane.showMessageDialog(view, "Gagal menambahkan driver.");
        }
    }

    private void editDriver() {
        int driverId = view.getSelectedDriverId();
        User1 selectedUser = view.getSelectedDriver();
        if (selectedUser == null) {
            JOptionPane.showMessageDialog(view, "Pilih driver terlebih dahulu!");
            return;
        }

        int userId = selectedUser.getUserId();
        String kendaraan = view.getKendaraan();
        String plat = view.getPlat();
        boolean status = view.getStatus().equals("Tersedia");

        boolean sukses = driverModel.editDriver(driverId, kendaraan, plat, status);
        if (sukses) {
            JOptionPane.showMessageDialog(view, "Driver berhasil diedit!");
            loadTableDriver();
            view.clearForm();
        } else {
            JOptionPane.showMessageDialog(view, "Gagal mengedit driver.");
        }
    }

    private void hapusDriver() {
        int driverId = view.getSelectedDriverId();
        int confirm = JOptionPane.showConfirmDialog(view, "Yakin ingin menghapus driver?");
        if (confirm == JOptionPane.YES_OPTION) {
            boolean sukses = driverModel.deleteDriver(driverId);
            if (sukses) {
                JOptionPane.showMessageDialog(view, "Driver berhasil dihapus!");
                loadTableDriver();
                view.clearForm();
            } else {
                JOptionPane.showMessageDialog(view, "Gagal menghapus driver.");
            }
        }
    }

    private void isiFormDariTabel() {
        int selectedRow = view.getSelectedTableRow();
        if (selectedRow != -1) {
            view.setFormFromTable(selectedRow); // implementasi ini di formDataDriver
        }
    }

    private void cariDriver(String keyword) {
        List<Driver> hasil = driverModel.searchDriver(keyword); // opsional
        view.updateDriverTable(hasil);
    }
    
    private void loadTableDriver() {
        List<Driver> daftar = driverModel.getAllDrivers();
        view.updateDriverTable(daftar); // implementasikan di formDataDriver
    }
}


