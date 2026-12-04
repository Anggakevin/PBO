package fai









;

import java.util.Scanner;

// Class utama untuk menjalankan program
public class Main {

    public static void main(String[] args) {

        // Membuat Scanner untuk input manual
        Scanner input = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("     Program Polymorphism Hewan   ");
        System.out.println("==================================");

        // Input nama setiap hewan
        System.out.print("Masukkan nama gorila: ");
        String namaGorila = input.nextLine();

        System.out.print("Masukkan nama babi: ");
        String namaBabi = input.nextLine();

        System.out.print("Masukkan nama monyet: ");
        String namaMonyet = input.nextLine();

        // Membuat objek dengan referensi superclass Animal
        Animal[] daftarHewan = {
            new Gorila(namaGorila),
            new Babi(namaBabi),
            new Monyet(namaMonyet)
        };

        // Menampilkan suara dan gerakan setiap hewan
        System.out.println("\n INFORMASI HEWAN ");

        // Perulangan untuk memanggil method polymorphism
        for (Animal hewan : daftarHewan) {

            System.out.println("\nNama Hewan: " + hewan.getNama());

            // Memanggil method suara
            hewan.suaraHewan();

            // Memanggil method gerakan
            hewan.bergerak();
        }

        // Contoh penggunaan setter
        System.out.println("\n===== MENGUBAH NAMA HEWAN =====");

        System.out.print("Masukkan nama baru untuk monyet: ");
        String namaBaru = input.nextLine();

        daftarHewan[2].setNama(namaBaru);

        // Menampilkan nama setelah diubah menggunakan getter
        System.out.println(
            "Nama monyet setelah diubah: "
            + daftarHewan[2].getNama()
        );

        // Menutup Scanner
        input.close();

        System.out.println("\nProgram selesai.");
    }
}