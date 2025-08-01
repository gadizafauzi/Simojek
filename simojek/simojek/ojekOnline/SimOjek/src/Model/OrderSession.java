/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lenovo
 */
public class OrderSession {
    private int userId;
    private String lokasiJemput;
    private String lokasiTujuan;
    private double jarakKm;
    private double harga;
    private String jenisDriver;
    private int driverId; 
    private String paymentMethod;
    private double hargaAwal;
    private double pajak;
    private double diskon;
    private String driverName;

    // Constructor kosong
    public OrderSession() {}

    // Getter & Setter
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getLokasiJemput() {
        return lokasiJemput;
    }
    public void setLokasiJemput(String lokasiJemput) {
        this.lokasiJemput = lokasiJemput;
    }

    public String getLokasiTujuan() {
        return lokasiTujuan;
    }
    public void setLokasiTujuan(String lokasiTujuan) {
        this.lokasiTujuan = lokasiTujuan;
    }

    public double getJarakKm() {
        return jarakKm;
    }
    public void setJarakKm(double jarakKm) {
        this.jarakKm = jarakKm;
    }

    public double getHarga() {
        return harga;
    }
    public void setHarga(double harga) {
        this.harga = harga;
    }

    public String getJenisDriver() {
        return jenisDriver;
    }
    public void setJenisDriver(String jenisDriver) {
        this.jenisDriver = jenisDriver;
    }

    public int getDriverId() {
        return driverId;
    }
    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public double getHargaAwal() { 
        return hargaAwal; 
    }
    
    public void setHargaAwal(double hargaAwal) { 
        this.hargaAwal = hargaAwal; 
    }

    public double getPajak() { 
        return pajak; 
    }
    
    public void setPajak(double pajak) { 
        this.pajak = pajak; 
    }

    public double getDiskon() { 
        return diskon; 
    }
    
    public void setDiskon(double diskon) { 
        this.diskon = diskon; 
    }
    


    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getDriverName() {
        return driverName;
    }
    
    

}
