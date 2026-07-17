package kosthub2.classkos; // Sesuaikan dengan nama package kamu

import java.sql.*;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class KoneksiDB {
    private static Connection koneksi;

    public static Connection getConnection() {
    if (koneksi == null) {
        try {
            // --- TAMBAHKAN BARIS INI UNTUK MEMANGGIL DRIVER ---
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            String url = "jdbc:mysql://localhost:3306/kosthub"; 
            String user = "root"; 
            String password = ""; 

            koneksi = DriverManager.getConnection(url, user, password);
            System.out.println("Koneksi Berhasil");
            
        } catch (ClassNotFoundException e) {
            // Menangkap error jika JAR Connector benar-benar tidak terbaca
            JOptionPane.showMessageDialog(null, "Driver MySQL tidak ditemukan! Cek kembali folder Libraries.");
            System.out.println("Error Driver: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Koneksi Database Gagal: " + e.getMessage());
        }
    }
    return koneksi;
    }
}