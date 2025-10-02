
package diskonbelanja;

import java.text.NumberFormat;
import java.util.Locale;

public class DiskonBelanja {
    // Atribut untuk menyimpan total pembelian awal
    private double totalPembelian;

    // Constructor untuk membuat objek dengan data total pembelian
    public DiskonBelanja(double totalPembelian) {
        this.totalPembelian = totalPembelian;
    }

    // Method untuk menghitung besar potongan berdasarkan kriteria
    private double hitungPotongan() {
        double potongan;
        if (this.totalPembelian < 50000) {
            // Potongan 5% jika pembelian kurang dari 50.000
            potongan = 0.05 * this.totalPembelian;
        } else {
            // Potongan 20% jika pembelian 50.000 atau lebih
            potongan = 0.20 * this.totalPembelian;
        }
        return potongan;
    }

    // Method untuk menghitung jumlah yang harus dibayarkan
    private double hitungTotalBayar() {
        return this.totalPembelian - hitungPotongan();
    }

    // Method untuk menampilkan seluruh hasil dengan format Rupiah
    public void tampilkanStruk() {
        // Membuat formatter untuk format mata uang Rupiah (Rp)
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        double besarPotongan = hitungPotongan();
        double totalBayar = hitungTotalBayar();

        System.out.println("-------------------------------------------");
        // Mencetak output sesuai format yang diminta di soal
        System.out.println("Total pembelian          : " + formatter.format(this.totalPembelian));
        System.out.println("Besarnya potongan        : " + formatter.format(besarPotongan));
        System.out.println("Jumlah yang harus dibayarkan : " + formatter.format(totalBayar));
        System.out.println("-------------------------------------------");
    }
}