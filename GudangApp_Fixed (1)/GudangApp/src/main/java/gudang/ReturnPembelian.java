/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudang;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReturnPembelian {
    private String idReturn;
    private String kodeBarang;
    private String namaBarang;
    private String kodeSupplier;
    private String namaSupplier;
    private int jumlahReturn;
    private String alasanReturn;
    private String tanggal;
    private double totalNilai;

    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public ReturnPembelian(String idReturn, String kodeBarang, String namaBarang,
                           String kodeSupplier, String namaSupplier,
                           int jumlahReturn, String alasanReturn, double hargaSatuan) {
        this.idReturn = idReturn;
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.kodeSupplier = kodeSupplier;
        this.namaSupplier = namaSupplier;
        this.jumlahReturn = jumlahReturn;
        this.alasanReturn = alasanReturn;
        this.tanggal = LocalDateTime.now().format(fmt);
        this.totalNilai = jumlahReturn * hargaSatuan;
    }

    public String getIdReturn()      { return idReturn; }
    public String getKodeBarang()    { return kodeBarang; }
    public String getNamaBarang()    { return namaBarang; }
    public String getKodeSupplier()  { return kodeSupplier; }
    public String getNamaSupplier()  { return namaSupplier; }
    public int getJumlahReturn()     { return jumlahReturn; }
    public String getAlasanReturn()  { return alasanReturn; }
    public String getTanggal()       { return tanggal; }
    public double getTotalNilai()    { return totalNilai; }
}

