/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lenovo
 */
public class Driver {
    private int driverId;
    private String namaDriver;
    private String jenisKendaraan;
    private String platKendaraan;
    private String status;

    public Driver(int driverId, String namaDriver, String jenisKendaraan, String platKendaraan, String status) {
        this.driverId = driverId;
        this.namaDriver = namaDriver;
        this.jenisKendaraan = jenisKendaraan;
        this.platKendaraan = platKendaraan;
        this.status = status;
    }

    public int getDriverId() {
        return driverId;
    }

    public String getNamaDriver() {
        return namaDriver;
    }

    public String getJenisKendaraan() {
        return jenisKendaraan;
    }

    public String getPlatKendaraan() {
        return platKendaraan;
    }

    public String getStatus() {
        return status;
    }
}


