import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan angka a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan angka b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException | ArithmeticException e) {
                System.out.println(
                    "Input salah atau pembagian dengan nol!"
                );

                if (e instanceof InputMismatchException) {
                    sc.next();
                }

            } finally {
                System.out.println(
                    "--- Proses pengecekan selesai ---"
                );
            }
        }

        sc.close();
    }
}