// Ganti 'mahasisway' jika nama package Anda berbeda
package indeksmassatubuh;

public class IndeksMassaTubuh {
    // Atribut untuk menyimpan data pasien
    private double beratKg;
    private double tinggiM;

    // Constructor untuk membuat objek pasien
    public IndeksMassaTubuh(double beratKg, double tinggiM) {
        this.beratKg = beratKg;
        this.tinggiM = tinggiM;
    }

    // Method private untuk menghitung nilai IMT sesuai rumus
    private double hitungBmi() {
        // Rumus: Berat (kg) / (Tinggi (m) * Tinggi (m))
        return this.beratKg / (this.tinggiM * this.tinggiM);
    }

    // Method public untuk mendapatkan kriteria berdasarkan hasil IMT
    public String getKriteria() {
        double bmi = hitungBmi();
        String kriteria;

        if (bmi < 18.5) {
            kriteria = "Berat Badan Kurang";
        } else if (bmi <= 24.9) {
            kriteria = "Berat Badan Ideal";
        } else if (bmi <= 29.9) {
            kriteria = "Berat Badan Lebih";
        } else if (bmi <= 39.9) {
            kriteria = "Gemuk";
        } else {
            kriteria = "Sangat Gemuk";
        }
        return kriteria;
    }

    // Method untuk menampilkan hasil akhir
    public void tampilkanHasil() {
        double bmi = hitungBmi();
        String kriteria = getKriteria();

        System.out.println("\n---------------- HASIL ----------------");
        // Menampilkan nilai IMT dengan format 1 angka di belakang koma
        System.out.printf("Nilai IMT Anda adalah : %.1f\n", bmi);
        System.out.println("Kriteria              : " + kriteria);
        System.out.println("-------------------------------------");
    }
}