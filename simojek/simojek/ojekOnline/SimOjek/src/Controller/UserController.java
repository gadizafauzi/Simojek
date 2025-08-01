/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Model.UserModel;
import View.formDashboardUsers;
import View.formDataUser;
import Model.OrderSession;
import Model.GraphModel;
/**
 *
 * @author Lenovo
 */
public class UserController {
     private UserModel userModel;

    public UserController() {
        userModel = new UserModel();
    }

    public boolean registerUser(String fullName, String username, String email, String password, String confirmPassword) {
        if (!password.equals(confirmPassword)) {
            System.out.println("Password tidak cocok.");
            return false;
        }

        // Tambahkan validasi lain jika perlu

        return userModel.register(fullName, username, email, password);
    }
    
public void loginUser(String usernameOrEmail, String password) {
    String role = userModel.login(usernameOrEmail, password);
    
    if (role != null) {
        System.out.println("Login berhasil sebagai: " + role);
        int userId = userModel.getUserIdByUsernameOrEmail(usernameOrEmail);
        
        switch (role) {
            case "customer":
                GraphModel graph = new GraphModel();  // otomatis isi dari initGraph
                OrderSession session = new OrderSession();
                session.setUserId(userId); 
                formDashboardUsers view = new formDashboardUsers();
                new HitungTarifController(view, graph, session);  // <-- INI WAJIB
                view.setVisible(true);
                break;
            case "admin":
                new formDataUser().setVisible(true);
                break;
            case "driver":
//                new DriverDashboard().setVisible(true);
                break;
            default:
                System.out.println("Role tidak dikenali.");
                break;
        }
    } else {
        System.out.println("Login gagal! Username atau password salah.");
    }
}


    
    public boolean resetPassword(String email, String newPassword, String confirmPassword) {
        if (!newPassword.equals(confirmPassword)) {
            System.out.println("Password baru tidak cocok.");
            return false;
        }

        if (!userModel.isEmailExist(email)) {
            System.out.println("Email tidak ditemukan.");
            return false;
        }

        return userModel.resetPassword(email, newPassword);
    }

}




