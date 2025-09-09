package Task2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        // Hitung dan tampilkan hasil operasi matematika
        // TODO: Implementasikan operasi berikut:

        // - Penjumlahan
        double penjumlahan = angka1 + angka2;
        // - Pengurangan
        double pengurangan = angka1 - angka2;
        // - Perkalian
        double perkalian = angka1 * angka2;
        // - Pembagian (perhatikan pembagian dengan nol)
        String pembagian;
        if (angka2 != 0){
            pembagian = String.valueOf(angka1 / angka2);
        } else {
            pembagian = "Tidak bisa dibagi dengan nol!";
        }
        // - Modulus/sisa bagi
        String modulus;
        if (angka2 != 0){
            modulus = String.valueOf(angka1 % angka2);
        } else {
            modulus = "Tidak ada hasil modulus dengan nol!";
        }

        // Tampilkan hasil dengan format yang rapi
        System.out.println("\\n=== HASIL PERHITUNGAN ===");
        System.out.println("Penjumlahan : " + penjumlahan);
        System.out.println("Pengurangan : " + pengurangan);
        System.out.println("Perkalian : " + perkalian);
        System.out.println("Pembagian : " + pembagian);
        System.out.println("Modulus : " + modulus);
        // Implementasi di sini...

        scanner.close();
    }
}

