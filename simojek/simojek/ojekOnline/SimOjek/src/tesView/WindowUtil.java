/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tesView;

import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Lenovo
 */
public class WindowUtil {
   public static void aturUkuran(JFrame frame) {
        // Dapatkan ukuran layar
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        // Set frame agar ukurannya seperti layar
        frame.setSize(screenSize);
        frame.setLocationRelativeTo(null); // Tetap di tengah
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Maksimalkan
    }  
}



