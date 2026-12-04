import java.util.Scanner;

public class quiz4per3 {
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);

        System.out.println("0=Minggu 1=Senin 2=Selasa 3=Rabu");
        System.out.println("4=Kamis 5=Jumat 6=Sabtu");
        System.out.print("Kode hari = ");
        int kodeHari = kbd.nextInt();

        String namaHari;

        // if bertingkat: cek kode hari satu per satu dari atas
        if (kodeHari == 0) {
            namaHari = "Minggu";
        } else if (kodeHari == 1) {
            namaHari = "Senin";
        } else if (kodeHari == 2) {
            namaHari = "Selasa";
        } else if (kodeHari == 3) {
            namaHari = "Rabu";
        } else if (kodeHari == 4) {
            namaHari = "Kamis";
        } else if (kodeHari == 5) {
            namaHari = "Jumat";
        } else if (kodeHari == 6) {
            namaHari = "Sabtu";
        } else {
            namaHari = "Kode salah";
        }

        System.out.println("Hari: " + namaHari);

        kbd.close();
    }
}