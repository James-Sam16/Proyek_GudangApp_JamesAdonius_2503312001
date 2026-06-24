/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudang;

public class Barang {
    private String kodeBarang;
    private String namaBarang;
    private int stok;
    private double hargaBeli;
    private String kodeSupplier;

    public Barang(String kodeBarang, String namaBarang, int stok, double hargaBeli, String kodeSupplier) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.stok = stok;
        this.hargaBeli = hargaBeli;
        this.kodeSupplier = kodeSupplier;
    }

    public String getKodeBarang()    { return kodeBarang; }
    public String getNamaBarang()    { return namaBarang; }
    public int getStok()             { return stok; }
    public double getHargaBeli()     { return hargaBeli; }
    public String getKodeSupplier()  { return kodeSupplier; }

    public void setNamaBarang(String namaBarang)   { this.namaBarang = namaBarang; }
    public void setStok(int stok)                  { this.stok = stok; }
    public void setHargaBeli(double hargaBeli)     { this.hargaBeli = hargaBeli; }
    public void setKodeSupplier(String kodeSupplier) { this.kodeSupplier = kodeSupplier; }

    @Override
    public String toString() {
        return kodeBarang + " | " + namaBarang + " | Stok: " + stok + " | Rp" + hargaBeli;
    }
}

