/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Transaksi;
import Model.TransaksiModel;
import View.formDashboardAdmin;
import View.formDataTransaksi;
import java.util.List;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Lenovo
 */
public class TransaksiController {
       private formDataTransaksi view;
    private TransaksiModel model;
    

    public TransaksiController(formDataTransaksi view) {
        this.view = view;
        this.model = new TransaksiModel();
        tampilkanTransaksiKeTabel();
        
        view.setBackListener(e -> {
            formDashboardAdmin dashboard = new formDashboardAdmin();
            new DashboardAdminController(dashboard);
            dashboard.setVisible(true);
            view.dispose(); // tutup form sekarang
        });
    }
//
//    private void tampilkanTransaksiKeTabel() {
//        List<Transaksi> daftarTransaksi = model.getAllTransaksi();
//        DefaultTableModel tblModel = (DefaultTableModel) view.getTable().getModel();
//        tblModel.setRowCount(0); // Kosongkan tabel sebelum isi ulang
//
//        for (Transaksi t : daftarTransaksi) {
//            Object[] row = new Object[]{
//                t.getPaymentId(),
//                t.getNamaUser(),
//                t.getNamaDriver(),
//                t.getJumlah(),
//                t.getMetodePembayaran()
//            };
//            tblModel.addRow(row);
//        }
//    }
//    
    
    private void tampilkanTransaksiKeTabel() {
    String[] kolom = {"ID", "Nama User", "Nama Driver", "Jumlah", "Metode Bayar"};
    DefaultTableModel tblModel = new DefaultTableModel(null, kolom);
    view.getTable().setModel(tblModel);

    List<Transaksi> daftarTransaksi = model.getAllTransaksi();
    for (Transaksi t : daftarTransaksi) {
        Object[] row = new Object[]{
            t.getPaymentId(),
            t.getNamaUser(),
            t.getNamaDriver(),
            t.getJumlah(),
            t.getMetodePembayaran()
        };
        tblModel.addRow(row);
    }
}


}






