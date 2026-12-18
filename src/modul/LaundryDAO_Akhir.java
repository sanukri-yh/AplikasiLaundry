package modul;

import java.sql.*;
import java.util.ArrayList;

public class LaundryDAO_Akhir implements CRUDLaundry_Akhir {
    Connection conn = Koneksi_Akhir.getConnection();

    public void simpan(Laundry_Akhir laundry) {
        String sql = "INSERT INTO laundry "
                + "(nama_pelanggan,no_hp,jenis_laundry,"
                + "berat,harga_perkg,total) " + "VALUES(?,?,?,?,?,?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, laundry.getNamaPelanggan());
            ps.setString(2, laundry.getNoHP());
            ps.setString(3, laundry.getJenisLaundry());
            ps.setDouble(4, laundry.getBerat());
            ps.setDouble(5, laundry.getHargaPerKg());
            ps.setDouble(6, laundry.hitungTotal());
            ps.executeUpdate();
            System.out.println("Data berhasil disimpan.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void ubah(Laundry_Akhir laundry) {
        String sql = "UPDATE laundry SET " + "nama_pelanggan=?, "
                + "no_hp=?, " + "jenis_laundry=?, " + "berat=?, "
                + "harga_perkg=?, " + "total=? " + "WHERE id_transaksi=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, laundry.getNamaPelanggan());
            ps.setString(2, laundry.getNoHP());
            ps.setString(3, laundry.getJenisLaundry());
            ps.setDouble(4, laundry.getBerat());
            ps.setDouble(5, laundry.getHargaPerKg());
            ps.setDouble(6, laundry.hitungTotal());
            ps.setInt(7, laundry.getIdTransaksi());
            ps.executeUpdate();
            System.out.println("Data berhasil diubah.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void hapus(int idTransaksi) {
        String sql = "DELETE FROM laundry " + "WHERE id_transaksi=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTransaksi);
            ps.executeUpdate();
            System.out.println("Data berhasil dihapus.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public Laundry_Akhir cari(int idTransaksi) {
        Laundry_Akhir laundry = null;
        String sql = "SELECT * FROM laundry " + "WHERE id_transaksi=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTransaksi);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                laundry = new Laundry_Akhir();
                laundry.setIdTransaksi(rs.getInt("id_transaksi"));
                laundry.setNamaPelanggan(rs.getString("nama_pelanggan"));
                laundry.setNoHP(rs.getString("no_hp"));
                laundry.setJenisLaundry(rs.getString("jenis_laundry"));
                laundry.setBerat(rs.getDouble("berat"));
                laundry.setHargaPerKg(rs.getDouble("harga_perkg"));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return laundry;
    }

    public ArrayList<Laundry_Akhir> tampilSemua() {
        ArrayList<Laundry_Akhir> daftar = new ArrayList<>();
        String sql = "SELECT * FROM laundry";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Laundry_Akhir laundry = new Laundry_Akhir();
                laundry.setIdTransaksi(rs.getInt("id_transaksi"));
                laundry.setNamaPelanggan(rs.getString("nama_pelanggan"));
                laundry.setNoHP(rs.getString("no_hp"));
                laundry.setJenisLaundry(rs.getString("jenis_laundry"));
                laundry.setBerat(rs.getDouble("berat"));
                laundry.setHargaPerKg(rs.getDouble("harga_perkg"));
                daftar.add(laundry);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return daftar;
    }
}