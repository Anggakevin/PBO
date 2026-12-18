import java.util.Scanner;

public class quiz1per3 {
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);

        // Deklarasi variabel
        int bilanganX, bilanganY, terbesar;

        // Input dua bilangan
        System.out.print("Masukkan bilangan pertama : ");
        bilanganX = kbd.nextInt();
        System.out.print("Masukkan bilangan kedua   : ");
        bilanganY = kbd.nextInt();

        // if-else: menentukan bilangan terbesar
        if (bilanganX > bilanganY) {
            terbesar = bilanganX;
        } else {
            terbesar = bilanganY;
        }

        // Tampilkan hasil
        System.out.println("Bilangan terbesar = " + terbesar);

        kbd.close();
    }
}