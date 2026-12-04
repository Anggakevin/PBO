package Pertemuan04;
import java.util.Scanner;

public class Main {

    // Function dengan parameter untuk menghitung upah lembur
    public static double hitungLembur(int jamLembur, double tarifLembur) {
        return jamLembur * tarifLembur;
    }

    // Function dengan parameter untuk menghitung total gaji
    public static double hitungTotalGaji(
            double gajiPokok, double tunjangan, double upahLembur) {

        return gajiPokok + tunjangan + upahLembur;
    }

    // Function void untuk menampilkan hasil perhitungan
    public static void tampilkanSlipGaji(
            String nama, double gajiPokok,
            double tunjangan, double upahLembur, double totalGaji) {

        System.out.println("\n========== SLIP GAJI KARYAWAN ==========");
        System.out.println("Nama Karyawan : " + nama);
        System.out.printf("Gaji Pokok    : Rp %,.0f%n", gajiPokok);
        System.out.printf("Tunjangan     : Rp %,.0f%n", tunjangan);
        System.out.printf("Upah Lembur   : Rp %,.0f%n", upahLembur);
        System.out.println("----------------------------------------");
        System.out.printf("Total Gaji    : Rp %,.0f%n", totalGaji);
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi variabel
        String namaKaryawan;
        double gajiPokok, tunjangan;
        double tarifLembur = 20000;
        double upahLembur, totalGaji;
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

        // Memeriksa jumlah jam lembur
        if (jamLembur < 0) {
            System.out.println("Jumlah jam lembur tidak valid!");
        } else {
            // Memanggil function hitungLembur()
            upahLembur = hitungLembur(jamLembur, tarifLembur);

            // Memanggil function hitungTotalGaji()
            totalGaji = hitungTotalGaji(
                    gajiPokok, tunjangan, upahLembur
            );

            // Memanggil function void untuk menampilkan slip
            tampilkanSlipGaji(
                    namaKaryawan, gajiPokok,
                    tunjangan, upahLembur, totalGaji
            );
        }

        input.close();
    }
}
