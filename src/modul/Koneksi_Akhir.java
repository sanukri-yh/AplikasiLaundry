package modul;

import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi_Akhir {
    private static Connection koneksi;

    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_laundry";
            String user = "root";
            String password = "";
            koneksi = DriverManager.getConnection(url, user, password);
            System.out.println("Koneksi Berhasil");
        } catch (Exception e) {
            System.out.println("Koneksi Gagal");
            System.out.println(e.getMessage());
        }
        return koneksi;
    }
}