/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Timestamp;

/**
 *
 * @author Lenovo
 */
public class Transaksi {
     private int paymentId;
    private String namaUser;
    private String namaDriver;
    private double jumlah;
    private String metodePembayaran;

    public Transaksi(int paymentId, String namaUser, String namaDriver, double jumlah, String metodePembayaran) {
        this.paymentId = paymentId;
        this.namaUser = namaUser;
        this.namaDriver = namaDriver;
        this.jumlah = jumlah;
        this.metodePembayaran = metodePembayaran;
    }

    public int getPaymentId() { return paymentId; }
    public String getNamaUser() { return namaUser; }
    public String getNamaDriver() { return namaDriver; }
    public double getJumlah() { return jumlah; }
    public String getMetodePembayaran() { return metodePembayaran; }
}

   