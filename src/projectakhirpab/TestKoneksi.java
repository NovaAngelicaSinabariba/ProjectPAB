/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectakhirpab;

/**
 *
 * @author user
 */
public class TestKoneksi {
    public static void main(String[] args) {
        if (Koneksi.configDB() != null) {
            System.out.println("SELAMAT! Aplikasi Anda sudah berhasil terhubung ke database.");
        } else {
            System.out.println("YUK CEK LAGI! Koneksi masih gagal.");
        }
    }
}
