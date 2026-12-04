 package classturunan;

import java.util.Scanner;

/**
 * Proyek: Sistem Penghitung Gaji Karyawan
 * Pertemuan 4 - Function dan Parameter
 */
public class FunctionParameter {

    //  FUNGSI YANG MENGEMBALIKAN NILAI (returning value) 

    // mengembalikan -1 jika golongan tidak valid
    static double hitungPersenTunjangan(char golongan) {
        switch (golongan) {
            case 'A': return 0.20;
            case 'B': return 0.15;
            case 'C': return 0.10;
            default:  return -1;
        }
    }

    static double hitungTarifLembur(char golongan) {
        switch (golongan) {
            case 'A': return 30000;
            case 'B': return 25000;
            case 'C': return 20000;
            default:  return 0;
        }
    }

    static double hitungTunjangan(double gajiPokok, double persen) {
        return gajiPokok * persen;
    }

    static double hitungLembur(int jamLembur, double tarif) {
        if (jamLembur > 0) {
            return jamLembur * tarif;
        }
        return 0;
    }

    static double hitungPersenPajak(double gajiKotor) {
        if (gajiKotor <= 5000000) {
            return 0.0;
        } else if (gajiKotor <= 10000000) {
            return 0.05;
        } else {
            return 0.10;
        }
    }

    static double bulatkan(double nilai) {
        return Math.round(nilai * 100) / 100.0;
    }

    // reference parameter: objek Karyawan
    static double hitungGajiKotor(Karyawan k) {
        double tunjangan = hitungTunjangan(k.gajiPokok, hitungPersenTunjangan(k.golongan));
        double lembur = hitungLembur(k.jamLembur, hitungTarifLembur(k.golongan));
        return k.gajiPokok + tunjangan + lembur;
    }

    static double hitungGajiBersih(Karyawan k) {
        double gajiKotor = hitungGajiKotor(k);
        double pajak = gajiKotor * hitungPersenPajak(gajiKotor);
        return bulatkan(gajiKotor - pajak);
    }

    //  FUNGSI REKURSIF 
    // total gaji bersih selama n bulan (diasumsikan gaji tiap bulan sama)
    static double totalGaji(double gajiBersih, int bulan) {
        if (bulan == 0) {
            return 0;
        }
        return gajiBersih + totalGaji(gajiBersih, bulan - 1);
    }

    //  FUNGSI VOID (tidak mengembalikan nilai)

    // reference parameter: objek asli ikut berubah
    static void naikkanGaji(Karyawan k, double persen) {
        k.gajiPokok = k.gajiPokok + (k.gajiPokok * persen / 100);
    }

    static void tampilkanSlip(Karyawan k) {
        double persenTunj = hitungPersenTunjangan(k.golongan);
        double tunjangan = hitungTunjangan(k.gajiPokok, persenTunj);
        double lembur = hitungLembur(k.jamLembur, hitungTarifLembur(k.golongan));
        double gajiKotor = hitungGajiKotor(k);
        double persenPajak = hitungPersenPajak(gajiKotor);
        double pajak = gajiKotor * persenPajak;

        System.out.println("SLIP GAJI KARYAWAN");
        System.out.println("ID / Nama   : " + k.id + " / " + k.nama);
        System.out.println("Golongan    : " + k.golongan);
        System.out.println("Gaji pokok  : " + k.gajiPokok);
        System.out.println("Tunjangan   : " + tunjangan);
        System.out.println("Upah lembur : " + lembur);
        System.out.println("Gaji kotor  : " + gajiKotor);
        System.out.println("Pajak (" + (int) (persenPajak * 100) + "%): " + pajak);
        System.out.println("Gaji bersih : " + hitungGajiBersih(k));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("ID karyawan        : ");
        int id = input.nextInt();
        input.nextLine();
        System.out.print("Nama karyawan      : ");
        String nama = input.nextLine();
        System.out.print("Golongan (A/B/C)   : ");
        char golongan = Character.toUpperCase(input.next().charAt(0));
        System.out.print("Gaji pokok         : ");
        double gajiPokok = input.nextDouble();
        System.out.print("Jam lembur         : ");
        int jamLembur = input.nextInt();

        if (gajiPokok <= 0 || jamLembur < 0) {
            System.out.println("Data tidak valid.");
            return;
        }
        if (hitungPersenTunjangan(golongan) < 0) {
            System.out.println("Golongan " + golongan + " tidak dikenal (hanya A/B/C).");
            return;
        }

        Karyawan k = new Karyawan(id, nama, golongan, gajiPokok, jamLembur);

        System.out.println();
        tampilkanSlip(k); // pemanggilan fungsi void = statement sendiri

        // demo reference parameter: gaji pokok objek asli ikut naik
        System.out.println();
        System.out.println("Gaji pokok sebelum kenaikan : " + k.gajiPokok);
        naikkanGaji(k, 10);
        System.out.println("Gaji pokok setelah naik 10% : " + k.gajiPokok);

        // demo fungsi rekursif
        double gajiBersihBaru = hitungGajiBersih(k);
        System.out.printf("Total gaji bersih 12 bulan  : %.2f%n", totalGaji(gajiBersihBaru, 12));

        input.close();
    }
}

/** Data karyawan. Dipakai sebagai contoh reference parameter. */
class Karyawan {
    int id;
    String nama;
    char golongan;
    double gajiPokok;
    int jamLembur;

    Karyawan(int id, String nama, char golongan, double gajiPokok, int jamLembur) {
        this.id = id;
        this.nama = nama;
        this.golongan = golongan;
        this.gajiPokok = gajiPokok;
        this.jamLembur = jamLembur;
    }
}