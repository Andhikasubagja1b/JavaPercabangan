
package diskonbelanja;

import java.util.Scanner;

public class KasirApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===========================================");
        System.out.println("       PROGRAM KASIR HITUNG DISKON         ");
        System.out.println("===========================================");

        // Meminta input total pembelian dari pengguna
        System.out.print("Masukkan Total Pembelian: Rp. ");
        double totalBeli = input.nextDouble();

        // Membuat objek transaksi dari class DiskonBelanja
        DiskonBelanja transaksi = new DiskonBelanja(totalBeli);

        // Menampilkan struk hasil perhitungan
        transaksi.tampilkanStruk();
        
        input.close();
    }
}