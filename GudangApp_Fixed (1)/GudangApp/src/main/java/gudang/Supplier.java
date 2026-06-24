/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gudang;

public class Supplier {
    private String kodeSupplier;
    private String namaSupplier;
    private String telepon;
    private String alamat;

    public Supplier(String kodeSupplier, String namaSupplier, String telepon, String alamat) {
        this.kodeSupplier = kodeSupplier;
        this.namaSupplier = namaSupplier;
        this.telepon = telepon;
        this.alamat = alamat;
    }

    public String getKodeSupplier()  { return kodeSupplier; }
    public String getNamaSupplier()  { return namaSupplier; }
    public String getTelepon()       { return telepon; }
    public String getAlamat()        { return alamat; }

    public void setNamaSupplier(String namaSupplier) { this.namaSupplier = namaSupplier; }
    public void setTelepon(String telepon)           { this.telepon = telepon; }
    public void setAlamat(String alamat)             { this.alamat = alamat; }

    @Override
    public String toString() {
        return kodeSupplier + " | " + namaSupplier + " | " + telepon;
    }
}

