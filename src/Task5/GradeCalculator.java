package Task5;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEM PERHITUNGAN NILAI ===");

        // Input data mahasiswa
        System.out.print("Nama Mahasiswa: ");
        String nama = scanner.nextLine();

        System.out.print("Mata Kuliah: ");
        String mataKuliah = scanner.nextLine();

        // Input komponen nilai
        System.out.print("Nilai Tugas (0-100): ");
        double nilaiTugas = scanner.nextDouble();

        System.out.print("Nilai UTS (0-100): ");
        double nilaiUTS = scanner.nextDouble();

        System.out.print("Nilai UAS (0-100): ");
        double nilaiUAS = scanner.nextDouble();

        // Hitung nilai akhir (bobot: Tugas 30%, UTS 30%, UAS 40%)
        double nilaiAkhir = (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);

        // Tentukan grade huruf
        char gradeHuruf;
        double nilaiSkala4;
        String keterangan;

        if (nilaiAkhir >= 85) {
            gradeHuruf = 'A';
            nilaiSkala4 = 4.0;
            keterangan = "Sangat Baik";
        } else if (nilaiAkhir >= 70) {
            gradeHuruf = 'B';
            nilaiSkala4 = 3.0;
            keterangan = "Baik";
        } else if (nilaiAkhir >= 60) {
            gradeHuruf = 'C';
            nilaiSkala4 = 2.0;
            keterangan = "Cukup";
        } else if (nilaiAkhir >= 50) {
            gradeHuruf = 'D';
            nilaiSkala4 = 1.0;
            keterangan = "Kurang";
        } else {
            gradeHuruf = 'E';
            nilaiSkala4 = 0.0;
            keterangan = "Gagal";
        }

        // Status kelulusan
        String status = (nilaiAkhir >= 60) ? "Lulus" : "Tidak Lulus";

        // Output hasil
        System.out.println("\\n=== HASIL PERHITUNGAN NILAI ===");
        System.out.println("Mahasiswa     : " + nama);
        System.out.println("Mata Kuliah   : " + mataKuliah);
        System.out.println("Nilai Tugas   : " + nilaiTugas);
        System.out.println("Nilai UTS     : " + nilaiUTS);
        System.out.println("Nilai UAS     : " + nilaiUAS);
        System.out.println("Nilai Akhir   : " + String.format("%.2f", nilaiAkhir));
        System.out.println("Grade         : " + gradeHuruf);
        System.out.println("Skala 4.0     : " + nilaiSkala4);
        System.out.println("Keterangan    : " + keterangan);
        System.out.println("Status        : " + status);

        // TODO: Tambahkan fitur:
        // - Validasi input (nilai harus 0-100)
        // - Konversi nilai ke skala 4.0
        // - Status kelulusan (lulus jika >= 60)

        scanner.close();
    }
    // Method untuk validasi input nilai (0-100)
    public static double inputNilai(Scanner scanner, String pesan) {
        double nilai;
        while (true) {
            System.out.print(pesan);
            nilai = scanner.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                break;
            } else {
                System.out.println("⚠️ Nilai harus antara 0 - 100. Silakan coba lagi.");
            }
        }
        return nilai;
    }
}
