
package mahasiswafasilkom;

public class Mahasiswafasilkom {
    // Atribut untuk menyimpan data
    private String nama;
    private String npm;
    private double nilaiKehadiran;
    private double nilaiTugas;
    private double nilaiUts;
    private double nilaiUas;

    // Constructor untuk membuat objek
    public Mahasiswafasilkom(String nama, String npm) {
        this.nama = nama;
        this.npm = npm;
    }

    // Method untuk mengisi nilai
    public void setNilai(double kehadiran, double tugas, double uts, double uas) {
        this.nilaiKehadiran = kehadiran;
        this.nilaiTugas = tugas;
        this.nilaiUts = uts;
        this.nilaiUas = uas;
    }

    // Method untuk menghitung dan menampilkan semua hasil
    public void hitungDanTampilkanHasil() {
        double nilaiAkhir = (0.10 * this.nilaiKehadiran) + (0.20 * this.nilaiTugas) 
                          + (0.30 * this.nilaiUts) + (0.40 * this.nilaiUas);

        String grade;
        String keterangan;

        if (nilaiAkhir >= 76) {
            grade = "A";
            keterangan = "ISTIMEWA";
        } else if (nilaiAkhir >= 66) {
            grade = "B";
            keterangan = "BAIK";
        } else if (nilaiAkhir >= 56) {
            grade = "C";
            keterangan = "CUKUP";
        } else if (nilaiAkhir >= 46) {
            grade = "D";
            keterangan = "KURANG";
        } else {
            grade = "E";
            keterangan = "KURANG SEKALI";
        }
        
        System.out.println("\n==============================================");
        System.out.println("           HASIL AKHIR MAHASISWA FASILKOM");
        System.out.println("==============================================");
        System.out.println("NPM Mahasiswa     : " + this.npm);
        System.out.println("Nama Mahasiswa    : " + this.nama);
        System.out.printf("Nilai Rata-rata   : %.2f\n", nilaiAkhir);
        System.out.println("Grade             : " + grade);
        System.out.println("Keterangan        : " + keterangan);
        System.out.println("==============================================");
    }
}