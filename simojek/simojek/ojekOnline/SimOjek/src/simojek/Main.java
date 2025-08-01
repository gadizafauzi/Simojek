/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simojek;
//import Controller.HitungTarifController;
//import Model.GraphModel;
//import Model.OrderSession;
//import View.formDashboardUser;
import View.formLogin;
import Model.UserModel;
import Controller.LoginController;

/**
 *
 * @author Lenovo
 */
public class Main {  
    public static void main(String[] args) {
        formLogin loginView = new formLogin();
        UserModel userModel = new UserModel();
        LoginController loginController = new LoginController(loginView, userModel);
        loginView.setVisible(true);
        
        
//                // Inisialisasi data model
//        GraphModel graph = new GraphModel();
//        OrderSession session = new OrderSession();
//
//        // Panggil form Dashboard User
//        formDashboardUser view = new formDashboardUser();
//
//        // Pasang controllernya supaya tombol Hitung bisa bekerja
//        new HitungTarifController(view, graph, session);
//
//        // Tampilkan form
//        view.setVisible(true);
    }
}
