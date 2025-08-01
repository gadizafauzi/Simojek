/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.GraphModel;
import View.formDashboardUsers;
import View.formPaymentUserMotor;
import View.formPaymentUserMobil;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import Controller.RouteController;
import Model.OrderSession;


/**
 *
 * @author Lenovo
 */
public class HitungTarifController {
    private formDashboardUsers view;
    private RouteController routeController;
    private OrderSession session;
 
    public HitungTarifController(formDashboardUsers view, GraphModel graph, OrderSession session) {
        this.view = view;
        this.routeController = new RouteController(graph);
        this.session = session; 

        this.view.setOnHitungListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesPerhitungan();
            }
        });
        
        this.view.setOnCommitListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bukaFormPembayaran();
            }
        });
        
        isiDataSebelumnya(); 

    }

    private void prosesPerhitungan() {
        String asal = view.getAsal(); 
        String tujuan = view.getTujuan();
        String jenis = view.getJenisDriver();

        List<String> rute = routeController.cariRuteTerpendek(asal, tujuan);
        double jarak = routeController.hitungTotalJarak(rute);
        double hrg_awal = hitungTarif(jarak, jenis);

        double pajak = hrg_awal * 0.02;
        double diskon ;
         if (jarak > 7) {
             diskon = hrg_awal * 0.05;
         }
         else{
             diskon = 0;
         }
        double hrg_akhir = hrg_awal + pajak - diskon;

        // Set ke view
        view.setJarak(jarak + " km");
        view.setHargaAwal("Rp " + String.format("%.2f", hrg_awal));
        view.setPajak("Rp " + String.format("%.2f", pajak));
        view.setDiskon("Rp " + String.format("%.2f", diskon));
        view.setHarga("Rp " + String.format("%.2f", hrg_akhir));
        view.setRute(rute);

        // Set ke session
        session.setLokasiJemput(asal);
        session.setLokasiTujuan(tujuan);
        session.setJarakKm(jarak);
        session.setHarga(hrg_akhir);
        session.setJenisDriver(jenis);
        session.setPajak(pajak);
        session.setDiskon(diskon);
        session.setHargaAwal(hrg_awal);
    }

    private double hitungTarif(double jarak, String jenisKendaraan) {
        if (jenisKendaraan.equalsIgnoreCase("Motor")) {
            if (jarak <= 1.0) {
                return 5000;
            } else {
                return 5000 + Math.ceil(jarak - 1) * 3000;
            }
        } else if (jenisKendaraan.equalsIgnoreCase("Mobil")) {
            if (jarak <= 1.0) {
                return 7000;
            } else {
                return 7000 + Math.ceil(jarak - 1) * 4000;
            }
        } else {
            return 0.0;
        }
        
        
    } 
    
    private void bukaFormPembayaran() {
            String jenis = session.getJenisDriver();
            if (jenis.equalsIgnoreCase("Motor")) {
                formPaymentUserMotor paymentView = new formPaymentUserMotor();
                new PilihDriverMotorController(paymentView, session);
                paymentView.setVisible(true);
            } else if (jenis.equalsIgnoreCase("Mobil")) {
                formPaymentUserMobil paymentView = new formPaymentUserMobil();
                new PilihDriverMobilController(paymentView, session);
                paymentView.setVisible(true);
            }
            view.dispose();
    }
    
    private void isiDataSebelumnya() {
        if (session.getLokasiJemput() != null && session.getLokasiTujuan() != null) {
            view.setAsal(session.getLokasiJemput());
            view.setTujuan(session.getLokasiTujuan());
            view.setJenisDriver(session.getJenisDriver());
            view.setJarak(session.getJarakKm() + " km");
            view.setHargaAwal("Rp " + String.format("%.2f", session.getHargaAwal()));
            view.setPajak("Rp " + String.format("%.2f", session.getPajak()));
            view.setDiskon("Rp " + String.format("%.2f", session.getDiskon()));
            view.setHarga("Rp " + String.format("%.2f", session.getHarga()));

            List<String> rute = routeController.cariRuteTerpendek(
                session.getLokasiJemput(), session.getLokasiTujuan()
            );
            view.setRute(rute);
        }
    }


}



   

