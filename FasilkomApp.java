
package mahasiswafasilkom;

import java.util.Scanner;

public class FasilkomApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("==============================================");
        System.out.println("   PROGRAM INPUT NILAI MAHASISWA FASILKOM     ");
        System.out.println("==============================================");

        // Meminta input dari pengguna
        System.out.print("Masukkan Nama Mahasiswa : ");
        String nama = input.nextLine();

        System.out.print("Masukkan NPM            : ");
        String npm = input.nextLine();

        System.out.print("Masukkan Nilai Kehadiran: ");
        double nilaiKehadiran = input.nextDouble();

        System.out.print("Masukkan Nilai Tugas    : ");
        double nilaiTugas = input.nextDouble();

        System.out.print("Masukkan Nilai UTS      : ");
        double nilaiUts = input.nextDouble();

        System.out.print("Masukkan Nilai UAS      : ");
        double nilaiUas = input.nextDouble();

        // Membuat objek dari input
        Mahasiswafasilkom mahasiswa = new Mahasiswafasilkom(nama, npm);

        // Mengatur nilai objek
        mahasiswa.setNilai(nilaiKehadiran, nilaiTugas, nilaiUts, nilaiUas);

        // Menampilkan hasil
        mahasiswa.hitungDanTampilkanHasil();
        
        input.close();
    }
}