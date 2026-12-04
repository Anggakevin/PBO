package classturunan;
import java.util.Scanner;

/**
 * Proyek: Sistem Penghitung Gaji Karyawan
 * Pertemuan 2 - Tipe Data, Variabel, Method dan Ekspresi
 */
public class TipeData {

    // konstanta (tipe data double) untuk persentase
    static final double PERSEN_TUNJANGAN = 0.10; // 10% dari gaji pokok
    static final double PERSEN_PAJAK = 0.05;     // 5% dari gaji kotor
    static final double TARIF_LEMBUR = 25000;    // per jam

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // deklarasi variabel dengan berbagai tipe data
        String nama;
        int idKaryawan, jamLembur;
        char golongan;
        double gajiPokok;
        boolean karyawanTetap;

        // input data
        System.out.print("ID karyawan        : ");
        idKaryawan = input.nextInt();
        input.nextLine(); // buang sisa enter
        System.out.print("Nama karyawan      : ");
        nama = input.nextLine();
        System.out.print("Golongan (A/B/C)   : ");
        golongan = Character.toUpperCase(input.next().charAt(0));
        System.out.print("Karyawan tetap (true/false): ");
        karyawanTetap = input.nextBoolean();
        System.out.print("Gaji pokok         : ");
        gajiPokok = input.nextDouble();
        System.out.print("Jam lembur         : ");
        jamLembur = input.nextInt();

        // ekspresi perhitungan
        double tunjangan = gajiPokok * PERSEN_TUNJANGAN;
        double upahLembur = jamLembur * TARIF_LEMBUR;
        double gajiKotor = gajiPokok + tunjangan + upahLembur;
        double pajak = gajiKotor * PERSEN_PAJAK;

        // salah satu method Math: Math.round (pembulatan 2 desimal)
        double gajiBersih = Math.round((gajiKotor - pajak) * 100) / 100.0;

        // output
        System.out.println();
        System.out.println("SLIP GAJI KARYAWAN");
        System.out.println("ID / Nama   : " + idKaryawan + " / " + nama);
        System.out.println("Golongan    : " + golongan);
        System.out.println("Tetap       : " + karyawanTetap);
        System.out.println("Gaji pokok  : " + gajiPokok);
        System.out.println("Tunjangan   : " + tunjangan);
        System.out.println("Upah lembur : " + upahLembur);
        System.out.println("Gaji kotor  : " + gajiKotor);
        System.out.println("Pajak       : " + pajak);
        System.out.println("Gaji bersih : " + gajiBersih);

        input.close(); // menutup scanner
    }
}
