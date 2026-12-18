package classturunan; 

import java.util.Scanner;

public class LiveFunctionParameter {

    // FUNCTION: menghitung tunjangan 10% dari gaji pokok
    // parameter: gajiPokok (double), mengembalikan nilai double
    static double hitungTunjangan(double gajiPokok) {
        return gajiPokok * 0.10; 
    }

    // FUNCTION: menghitung upah lembur (tarif Rp25.000 per jam)
    // parameter: jamLembur (int), karena jam lembur berupa angka bulat
    static double hitungLembur(int jamLembur) {
        if (jamLembur > 0) {
            return jamLembur * 25000;
        }
        return 0; 
    }

    // FUNCTION: menghitung pajak 5% jika gaji kotor di atas Rp5.000.000
    // parameter: gajiKotor (double)
    static double hitungPajak(double gajiKotor) {
        if (gajiKotor > 5000000) {  
            return gajiKotor * 0.05; 
        }
        return 0;   
    }

    // FUNCTION VOID: menampilkan struk gaji, tidak mengembalikan nilai
    // menerima 7 parameter, semua dicetak supaya perhitungan terlihat jelas
    static void tampilkanStruk(String nama, double gajiPokok, double tunjangan,
                               double lembur, double gajiKotor, double pajak, double bersih) {
        System.out.println();
        System.out.println("===== STRUK GAJI =====");
        System.out.println("Nama         : " + nama);
        System.out.println("Gaji pokok   : " + gajiPokok);
        System.out.println("Tunjangan    : " + tunjangan);
        System.out.println("Upah lembur  : " + lembur);
        System.out.println("Gaji kotor   : " + gajiKotor);
        System.out.println("Pajak        : " + pajak);
        System.out.println("----------------------");
        System.out.println("Gaji bersih  : " + bersih);
    }

    // METHOD MAIN: titik awal program jalan
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 

        // INPUT DATA (tipe data: String, double, int)
        System.out.print("Nama: ");
        String nama = input.nextLine(); 
        System.out.print("Gaji pokok: ");
        double gajiPokok = input.nextDouble(); 
        System.out.print("Jam lembur: ");
        int jamLembur = input.nextInt(); 

        // PERHITUNGAN (memanggil function, hasilnya disimpan ke variabel)
        double tunjangan = hitungTunjangan(gajiPokok); 
        double lembur = hitungLembur(jamLembur); 
        double gajiKotor = gajiPokok + tunjangan + lembur; 
        double pajak = hitungPajak(gajiKotor); 
        double bersih = gajiKotor - pajak; 

        // OUTPUT: memanggil function void sebagai satu statement sendiri
        tampilkanStruk(nama, gajiPokok, tunjangan, lembur, gajiKotor, pajak, bersih);

        input.close(); 
    }
}