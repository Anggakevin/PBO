import java.util.Scanner;

public class quiz3per3 {
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);

        long pembelian, diskon, pembayaran;

        // Input total pembelian
        System.out.print("Nominal pembelian = ");
        pembelian = kbd.nextLong();

        // if-else bertingkat: diskon makin besar kalau pembelian makin besar
        if (pembelian >= 500000) {
            diskon = (long) (0.10 * pembelian);  // diskon 10%
        } else if (pembelian >= 200000) {
            diskon = (long) (0.05 * pembelian);  // diskon 5%
        } else {
            diskon = 0;                          // tanpa diskon
        }

        pembayaran = pembelian - diskon;

        // Tampilkan hasil
        System.out.println("Pembelian  = " + pembelian);
        System.out.println("Diskon     = " + diskon);
        System.out.println("Pembayaran = " + pembayaran);

        kbd.close();
    }
}