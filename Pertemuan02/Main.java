
import java.util.Scanner;

public class Main {

    // Method untuk menghitung upah lembur
    public static double hitungLembur(int jamLembur, double tarifLembur) {
        return jamLembur * tarifLembur;
    }

    // Method untuk menghitung total gaji
    public static double hitungTotalGaji(
            double gajiPokok, double tunjangan, double upahLembur) {

        double total = gajiPokok + tunjangan + upahLembur;

        // Menggunakan method Math.round()
        return Math.round(total);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Deklarasi variabel dengan tipe data berbeda
        String namaKaryawan;
        double gajiPokok, tunjangan;
        double tarifLembur = 20000;
        double upahLembur, totalGaji;
        int jamLembur;

        System.out.println("======================================");
        System.out.println("     SISTEM PENGHITUNG GAJI KARYAWAN");
        System.out.println("======================================");

        // Memasukkan data dari pengguna
        System.out.print("Nama Karyawan       : ");
        namaKaryawan = input.nextLine();

        System.out.print("Gaji Pokok          : Rp ");
        gajiPokok = input.nextDouble();

        System.out.print("Tunjangan           : Rp ");
        tunjangan = input.nextDouble();

        System.out.print("Jumlah Jam Lembur   : ");
        jamLembur = input.nextInt();

        // Memanggil method untuk menghitung lembur
        upahLembur = hitungLembur(jamLembur, tarifLembur);

        // Memanggil method untuk menghitung total gaji
        totalGaji = hitungTotalGaji(gajiPokok, tunjangan, upahLembur);

        // Menampilkan hasil dengan format angka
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
