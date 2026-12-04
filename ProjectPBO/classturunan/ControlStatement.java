package classturunan;
import java.util.Scanner;

/**
 * Proyek: Sistem Penghitung Gaji Karyawan
 * Pertemuan 3 - Control Statement (if, if-else, if-else if, switch)
 */
public class ControlStatement {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("ID karyawan        : ");
        int idKaryawan = input.nextInt();
        input.nextLine();
        System.out.print("Nama karyawan      : ");
        String nama = input.nextLine();
        System.out.print("Golongan (A/B/C)   : ");
        char golongan = Character.toUpperCase(input.next().charAt(0));
        System.out.print("Gaji pokok         : ");
        double gajiPokok = input.nextDouble();
        System.out.print("Jam lembur         : ");
        int jamLembur = input.nextInt();

        // IF dua kondisi (if-else): validasi input
        if (gajiPokok <= 0 || jamLembur < 0) {
            System.out.println("tidak valid: gaji pokok harus > 0 dan jam lembur tidak boleh negatif.");
            return;
        } else {
            System.out.println("valid, memproses gaji...");
        }

        // SWITCH: persen tunjangan & tarif lembur berdasarkan golongan (char)
        double persenTunjangan;
        double tarifLembur;
        switch (golongan) {
            case 'A':
                persenTunjangan = 0.20;
                tarifLembur = 30000;
                break;
            case 'B':
                persenTunjangan = 0.15;
                tarifLembur = 25000;
                break;
            case 'C':
                persenTunjangan = 0.10;
                tarifLembur = 20000;
                break;
            default:
                System.out.println("Golongan " + golongan + " tidak dikenal (hanya A/B/C).");
                return;
        }

        double tunjangan = gajiPokok * persenTunjangan;

        // IF satu kondisi: lembur hanya dihitung jika ada jam lembur
        double upahLembur = 0;
        if (jamLembur > 0) {
            upahLembur = jamLembur * tarifLembur;
        }

        double gajiKotor = gajiPokok + tunjangan + upahLembur;

        // IF tiga kondisi (if - else if - else): tarif pajak progresif
        double persenPajak;
        if (gajiKotor <= 5000000) {
            persenPajak = 0.0;
        } else if (gajiKotor <= 10000000) {
            persenPajak = 0.05;
        } else {
            persenPajak = 0.10;
        }

        double pajak = gajiKotor * persenPajak;
        double gajiBersih = Math.round((gajiKotor - pajak) * 100) / 100.0;

        System.out.println();
        System.out.println("SLIP GAJI KARYAWAN");
        System.out.println("ID / Nama   : " + idKaryawan + " / " + nama);
        System.out.println("Golongan    : " + golongan);
        System.out.println("Gaji pokok  : " + gajiPokok);
        System.out.println("Tunjangan   : " + tunjangan);
        System.out.println("Upah lembur : " + upahLembur);
        System.out.println("Gaji kotor  : " + gajiKotor);
        System.out.println("Pajak (" + (int) (persenPajak * 100) + "%): " + pajak);
        System.out.println("Gaji bersih : " + gajiBersih);

        input.close();
    }
}
