package gudang;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataStore {

    // ── Barang ────────────────────────────────────────────────────────────────

    public static List<Barang> getBarang() {
        List<Barang> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM barang")) {
            while (rs.next()) {
                list.add(new Barang(
                    rs.getString("kode_barang"),
                    rs.getString("nama_barang"),
                    rs.getInt("stok"),
                    rs.getDouble("harga_beli"),
                    rs.getString("kode_supplier")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error getBarang: " + e.getMessage());
        }
        return list;
    }

    public static Barang cariBarang(String kode) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM barang WHERE kode_barang=?")) {
            ps.setString(1, kode);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Barang(
                    rs.getString("kode_barang"),
                    rs.getString("nama_barang"),
                    rs.getInt("stok"),
                    rs.getDouble("harga_beli"),
                    rs.getString("kode_supplier")
                );
            }
        } catch (Exception e) {
            System.out.println("Error cariBarang: " + e.getMessage());
        }
        return null;
    }

    // ── Supplier ──────────────────────────────────────────────────────────────

    public static List<Supplier> getSupplier() {
        List<Supplier> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM supplier")) {
            while (rs.next()) {
                list.add(new Supplier(
                    rs.getString("kode_supplier"),
                    rs.getString("nama_supplier"),
                    rs.getString("telepon"),
                    rs.getString("alamat")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error getSupplier: " + e.getMessage());
        }
        return list;
    }

    public static Supplier cariSupplier(String kode) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM supplier WHERE kode_supplier=?")) {
            ps.setString(1, kode);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Supplier(
                    rs.getString("kode_supplier"),
                    rs.getString("nama_supplier"),
                    rs.getString("telepon"),
                    rs.getString("alamat")
                );
            }
        } catch (Exception e) {
            System.out.println("Error cariSupplier: " + e.getMessage());
        }
        return null;
    }

    // ── ID Return ─────────────────────────────────────────────────────────────

    public static String generateIdReturn() {
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) AS total FROM return_pembelian")) {
            if (rs.next()) {
                int no = rs.getInt("total") + 1;
                return String.format("RET%04d", no);
            }
        } catch (Exception e) {
            System.out.println("Error generateIdReturn: " + e.getMessage());
        }
        return "RET0001";
    }
}
