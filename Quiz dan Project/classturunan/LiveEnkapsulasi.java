package classturunan;

import java.util.Scanner;

public class LiveEnkapsulasi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // membuat objek dari class GajiKaryawan
        Enkapsulasi k = new Enkapsulasi();

        // mengisi data lewat setter 
        System.out.print("Nama: ");
        k.setNama(input.nextLine());
        System.out.print("Gaji pokok: ");
        k.setGajiPokok(input.nextDouble());
        System.out.print("Jam lembur: ");
        k.setJamLembur(input.nextInt());

        // membaca data lewat getter dan method perhitungan
        System.out.println();
        System.out.println("===== STRUK GAJI =====");
        System.out.println("Nama         : " + k.getNama());
        System.out.println("Gaji pokok   : " + k.getGajiPokok());
        System.out.println("Tunjangan    : " + k.hitungTunjangan());
        System.out.println("Upah lembur  : " + k.hitungLembur());
        System.out.println("Gaji kotor   : " + k.hitungGajiKotor());
        System.out.println("Pajak        : " + k.hitungPajak());
        System.out.println("----------------------");
        System.out.println("Gaji bersih  : " + k.hitungGajiBersih());

        input.close();
    }
}