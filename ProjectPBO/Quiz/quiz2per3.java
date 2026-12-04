import java.util.Scanner;

public class quiz2per3 {
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);

        // Input bilangan
        System.out.print("Masukkan bilangan : ");
        int bilangan = kbd.nextInt();

        // if-else: sisa bagi 2 sama dengan 0 berarti genap
        if (bilangan % 2 == 0) {
            System.out.println(bilangan + " adalah bilangan genap");
        } else {
            System.out.println(bilangan + " adalah bilangan ganjil");

            kbd.close();
        }
    }
}