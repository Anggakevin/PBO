package Pertemuan12.Soal1;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("=== PROGRAM SUARA HEWAN ===");
            System.out.println("1. Kucing");
            System.out.println("2. Anjing");
            System.out.print("Pilih hewan: ");

            int pilihan = input.nextInt();

            Hewan hewan;

            if (pilihan == 1) {
                hewan = new Kucing();
            } else if (pilihan == 2) {
                hewan = new Anjing();
            } else {
                System.out.println("Pilihan tidak tersedia!");
                return;
            }

            System.out.println("Hewan: " + hewan.getNama());
            System.out.print("Suara: ");
            hewan.suara();

        } catch (InputMismatchException e) {
            System.out.println("Input harus berupa angka!");
        } finally {
            input.close();
        }
    }
}