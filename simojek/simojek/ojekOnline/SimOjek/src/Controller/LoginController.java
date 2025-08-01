/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.UserModel;
import View.formLogin;
import View.formRegister;
import View.formResetPasswd;
import View.formDashboardUsers;
import View.formDashboardAdmin;
import Model.OrderSession;
import Model.GraphModel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 *
 * @author Lenovo
 */
public class LoginController {
     private formLogin view;
    private UserModel model;

    public LoginController(formLogin view, UserModel model) {
        this.view = view;
        this.model = model;

        this.view.setOnLoginListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });

        this.view.setOnSignUpListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                formRegister registerView = new formRegister();
                new RegisterController(registerView, model);
                registerView.setVisible(true);
                view.dispose();
            }
        });

        this.view.setOnResetListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                formResetPasswd resetView = new formResetPasswd();
                new ResetController(resetView, model);
                resetView.setVisible(true);
                view.dispose();
            }
        });
    }

    private void login() {
        String usernameOrEmail = view.getUsernameOrEmail();
        String password = view.getPassword();
        String role = model.login(usernameOrEmail, password);  // login model kembalikan role

        if (role != null) {
            int userId = model.getUserIdByUsernameOrEmail(usernameOrEmail);

            switch (role) {
                case "customer":
                    GraphModel graph = new GraphModel();
                    OrderSession session = new OrderSession();
                    session.setUserId(userId);
                    formDashboardUsers dashboardCustomer = new formDashboardUsers();
                    new HitungTarifController(dashboardCustomer, graph, session);
                    dashboardCustomer.setVisible(true);
                    break;

                case "admin":
                    formDashboardAdmin dashboardAdmin = new formDashboardAdmin();
                    new DashboardAdminController(dashboardAdmin); // ← penting untuk aktifkan klik menu
                    dashboardAdmin.setVisible(true);
                    break;

                case "driver":
//                    // Misalnya kamu nanti buatkan dashboard driver
//                    formDashboardDriver dashboardDriver = new formDashboardDriver();
//                    // Misalnya: new DriverController(dashboardDriver, model, userId);
//                    dashboardDriver.setVisible(true);
                    break;

                default:
                    System.out.println("Role tidak dikenali");
                    break;
            }

            // setelah login berhasil, tutup form login
            view.dispose();

        } else {
            System.out.println("Login gagal! Username/email atau password salah.");
        }
    }

}




