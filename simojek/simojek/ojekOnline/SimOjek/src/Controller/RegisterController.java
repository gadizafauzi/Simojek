/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.UserModel;
import View.formRegister;
import View.formPendaftaranBerhasil;
import View.formPendaftaranGagal;
import View.formLogin;

import java.awt.event.*;
/**
 *
 * @author Lenovo
 */
public class RegisterController {
      private formRegister view;
    private UserModel model;

    public RegisterController(formRegister view, UserModel model) {
        this.view = view;
        this.model = model;

        // Action untuk tombol daftar
        this.view.setOnDaftarListener(e -> daftar());

        // Action untuk tombol login (klik link login)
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

    private void daftar() {
        String namaLengkap = view.getNamaLengkap();
        String username = view.getUsername();
        String email = view.getEmail();
        String password = view.getPassword();
        String confirmPassword = view.getConfirmPassword();

        // Validasi password
        if (!password.equals(confirmPassword)) {
            formPendaftaranGagal gagal = new formPendaftaranGagal();
            gagal.setOnCobaLagiListener(e -> {
                formRegister fr = new formRegister();
                new RegisterController(fr, model);  // buat controller baru
                fr.setVisible(true);
                gagal.dispose();
            });
            gagal.setVisible(true);
            view.dispose();
            return;
        }

        boolean success = model.register(namaLengkap, username, email, password);

        if (success) {
            formPendaftaranBerhasil berhasil = new formPendaftaranBerhasil();
            berhasil.setOnLoginBerhasilListener(e -> {
                formLogin fl = new formLogin();
                new LoginController(fl, model); // controller login
                fl.setVisible(true);
                berhasil.dispose();
            });
            berhasil.setVisible(true);
            view.dispose();
        } else {
            formPendaftaranGagal gagal = new formPendaftaranGagal();
            gagal.setOnCobaLagiListener(e -> {
                formRegister fr = new formRegister();
                new RegisterController(fr, model); // controller baru
                fr.setVisible(true);
                gagal.dispose();
            });
            gagal.setVisible(true);
            view.dispose();
        }
    }

}









