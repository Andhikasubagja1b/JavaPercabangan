// Ganti 'mahasisway' jika nama package Anda berbeda
package indeksmassatubuh;

import java.util.Scanner;

public class BmiApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ulangi; // Variabel untuk menyimpan pilihan mengulang

        // MODIFIKASI: Memulai loop do-while
        do {
            System.out.println("==========================================");
            System.out.println("   PROGRAM PENGHITUNG INDEKS MASSA TUBUH  ");
            System.out.println("==========================================");

            // Meminta input dari pengguna
            System.out.print("Masukkan Berat Badan Anda (kg) : ");
            double berat = input.nextDouble();

            System.out.print("Masukkan Tinggi Badan Anda (cm): ");
            double tinggiCm = input.nextDouble();

            // Konversi tinggi dari sentimeter (cm) ke meter (m)
            double tinggiM = tinggiCm / 100.0;

            // Membuat objek dari class IndeksMassaTubuh
            IndeksMassaTubuh pasien = new IndeksMassaTubuh(berat, tinggiM);

            // Menampilkan hasil
            pasien.tampilkanHasil();

            // MODIFIKASI: Menanyakan apakah pengguna ingin mengulang
            System.out.print("\nApakah Anda ingin menghitung lagi? (Y/N): ");
            ulangi = input.next();

        // MODIFIKASI: Kondisi untuk mengulang loop
        } while (ulangi.equalsIgnoreCase("Y"));

        System.out.println("\nTerima kasih telah menggunakan program ini!");
        input.close();
    }
}