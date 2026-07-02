/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectakhirpab;

/**
 *
 * @author user
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {
    private static Connection mysqlconfig;
    
    public static Connection configDB() {
        try {
            // Jika XAMPP Anda menggunakan port default 3306, ganti 3307 menjadi 3306
            String url = "jdbc:mysql://localhost:3306/db_isekai_hotel"; 
            String user = "root";
            String pass = ""; // Kosongkan jika menggunakan XAMPP bawaan
            
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            mysqlconfig = DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Koneksi ke Database Gagal: " + e.getMessage());
        }
        return mysqlconfig;
    }
}
