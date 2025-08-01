/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.UserModel;
import View.formResetPasswd;
import View.formLogin;

import java.awt.event.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Lenovo
 */
public class ResetController {
    private formResetPasswd view;
    private UserModel model;

    public ResetController(formResetPasswd view, UserModel model) {
        this.view = view;
        this.model = model;

        // tombol Reset
        this.view.setOnResetListener(e -> resetPassword());

        // link ke Login
        this.view.setOnLoginLinkListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                formLogin login = new formLogin();
                new LoginController(login, model);
                login.setVisible(true);
                view.dispose();
            }
        });
    }

    private void resetPassword() {
        String email = view.getEmail();
        String newPass = view.getNewPassword();
        String confirmPass = view.getConfirmPassword();

        // Validasi konfirmasi password di controller
        if (!newPass.equals(confirmPass)) {
            JOptionPane.showMessageDialog(view, "Konfirmasi password tidak cocok!");
            return;
        }

        boolean result = model.resetPassword(email, newPass);

        if (result) {
            JOptionPane.showMessageDialog(view, "Password berhasil direset!");
            view.dispose();
        } else {
            JOptionPane.showMessageDialog(view, "Reset password gagal! Cek kembali email.");
        }
    }
}







