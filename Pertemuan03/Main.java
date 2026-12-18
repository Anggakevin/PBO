package Pertemuan03;

import java.util.Scanner;

public class Main {

    // Method menghitung upah lembur
    public static double hitungLembur(int jamLembur, double tarifLembur) {
        return jamLembur * tarifLembur;
    }

    // Method menghitung total gaji
    public static double hitungTotalGaji(
            double gajiPokok, double tunjangan, double upahLembur) {

        return Math.round(gajiPokok + tunjangan + upahLembur);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi variabel
        String namaKaryawan;
        double gajiPokok, tunjangan;
        double tarifLembur = 20000;
        double upahLembur = 0;
        double totalGaji;
        int jamLembur;

        System.out.println("======================================");
        System.out.println("     SISTEM PENGHITUNG GAJI KARYAWAN");
        System.out.println("======================================");

        // Input data karyawan
        System.out.print("Nama Karyawan       : ");
        namaKaryawan = input.nextLine();

        System.out.print("Gaji Pokok          : Rp ");
        gajiPokok = input.nextDouble();

        System.out.print("Tunjangan           : Rp ");
        tunjangan = input.nextDouble();

        System.out.print("Jumlah Jam Lembur   : ");
        jamLembur = input.nextInt();

        // Control statement untuk memeriksa jam lembur
        if (jamLembur < 0) {
            System.out.println("Jumlah jam lembur tidak valid!");
            input.close();
            return;
        } else if (jamLembur == 0) {
            System.out.println("Karyawan tidak memiliki jam lembur.");
            upahLembur = 0;
        } else {
            System.out.println("Karyawan memiliki jam lembur.");
            upahLembur = hitungLembur(jamLembur, tarifLembur);
        }

        // Menghitung total gaji
        totalGaji = hitungTotalGaji(gajiPokok, tunjangan, upahLembur);

        // Menampilkan hasil
        System.out.println("\n========== HASIL PERHITUNGAN ==========");
        System.out.println("Nama Karyawan : " + namaKaryawan);
        System.out.printf("Gaji Pokok    : Rp %,.0f%n", gajiPokok);
        System.out.printf("Tunjangan     : Rp %,.0f%n", tunjangan);
        System.out.printf("Upah Lembur   : Rp %,.0f%n", upahLembur);
        System.out.println("--------------------------------------");
        System.out.printf("Total Gaji    : Rp %,.0f%n", totalGaji);
        System.out.println("======================================");

        input.close();
    }
}
