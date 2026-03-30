package MODUL2BAB4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Contoh Objek Pelanggan (Jenis Gold)
        Pelanggan user = new Pelanggan("5612345678", "Andi Budiman", 1500000, "123456");
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM TRANSAKSI SWALAYAN TINY ===");
        
        // Loop Autentikasi (Maksimal 3x)
        boolean loginBerhasil = false;
        while (!user.isTerblokir() && !loginBerhasil) {
            System.out.print("Masukkan PIN Anda: ");
            String pinMasuk = input.nextLine();
            
            if (user.autentikasi(pinMasuk)) {
                loginBerhasil = true;
            }
        }

        // Menu Utama jika login sukses
        if (loginBerhasil) {
            System.out.println("\nSelamat Datang, " + user.getNama());
            System.out.println("1. Pembelian Barang");
            System.out.println("2. Top Up Saldo");
            System.out.print("Pilih Menu (1/2): ");
            int pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.print("Masukkan Total Belanja: ");
                double harga = input.nextDouble();
                user.beli(harga);
            } else if (pilihan == 2) {
                System.out.print("Masukkan Nominal Top Up: ");
                double tambah = input.nextDouble();
                user.topUp(tambah);
            } else {
                System.out.println("Menu tidak tersedia.");
            }
        }

        System.out.println("\nTerima kasih telah menggunakan layanan kami.");
        input.close();
    }
}