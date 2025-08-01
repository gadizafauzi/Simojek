/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;


import View.formDataUser;
import View.formDashboardAdmin;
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
public class DataUserController {
      private formDataUser view;
    private UserModel userModel;

    public DataUserController(formDataUser view) {
        this.view = view;
        this.userModel = new UserModel();

        loadUserTable();

        this.view.setTambahListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tambahUser();
            }
        });

        this.view.setEditListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editUser();
            }
        });

        this.view.setHapusListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteUser();
            }
        });

        this.view.setSearchListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                cariUser(view.getSearchText());
            }
        });

        this.view.setTableClickListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                isiFormDariTabel();
            }
        });
        
        view.setBackListener(e -> {
            formDashboardAdmin dashboard = new formDashboardAdmin();
            new DashboardAdminController(dashboard);
            dashboard.setVisible(true);
            view.dispose(); // tutup form sekarang
        });

    }

    private void loadUserTable() {
        List<User1> userList = userModel.getAllUsers();
        DefaultTableModel model = (DefaultTableModel) view.getTableModel();
        model.setRowCount(0); // reset table

        for (User1 u : userList) {
            model.addRow(new Object[]{
                u.getUserId(),
                u.getFullName(),
                u.getUsername(),
                u.getEmail(),
                u.getRole()
            });
        }
    }

    private void tambahUser() {
        String nama = view.getNamaLengkap();
        String username = view.getUsername();
        String email = view.getEmail();
        String password = view.getPassword();
        String role = view.getRole();

        boolean sukses = userModel.tambahUser(nama, username, email, password, role);
        if (sukses) {
            JOptionPane.showMessageDialog(view, "User berhasil ditambahkan!");
            loadUserTable();
            view.clearForm();
        } else {
            JOptionPane.showMessageDialog(view, "Gagal menambahkan user.");
        }
    }

    private void editUser() {
        int id = view.getSelectedUserId();
        String nama = view.getNamaLengkap();
        String username = view.getUsername();
        String email = view.getEmail();
        String password = view.getPassword(); // boleh dikosongkan jika tidak diubah
        String role = view.getRole();

        boolean sukses = userModel.editUser(id, nama, username, email, password, role);
        if (sukses) {
            JOptionPane.showMessageDialog(view, "User berhasil diedit!");
            loadUserTable();
            view.clearForm();
        } else {
            JOptionPane.showMessageDialog(view, "Gagal mengedit user.");
        }
    }

    private void deleteUser() {
        int id = view.getSelectedUserId();
        int confirm = JOptionPane.showConfirmDialog(view, "Yakin ingin menghapus ?");
        if (confirm == JOptionPane.YES_OPTION) {
            boolean sukses = userModel.deleteUser(id);
            if (sukses) {
                JOptionPane.showMessageDialog(view, "User berhasil dihapus.");
                loadUserTable();
                view.clearForm();
            } else {
                JOptionPane.showMessageDialog(view, "Gagal menghapus user.");
            }
        }
    }

    private void cariUser(String keyword) {
        List<User1> userList = userModel.cariUser(keyword);
        DefaultTableModel model = (DefaultTableModel) view.getTableModel();
        model.setRowCount(0);
        for (User1 u : userList) {
            model.addRow(new Object[]{
                u.getUserId(),
                u.getFullName(),
                u.getUsername(),
                u.getEmail(),
                u.getRole()
            });
        }
    }

    private void isiFormDariTabel() {
        int row = view.getSelectedTableRow();
        if (row != -1) {
            view.setFormFromTable(row);
        }
    }
}


