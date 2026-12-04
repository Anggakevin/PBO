import java.util.Scanner;

class Mahasiswa {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    Mahasiswa(String nim, String nama, double tugas,
              double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        setNilai(tugas, uts, uas);
    }

    public void setNilai(double tugas, double uts, double uas) {
        if (tugas >= 0 && tugas <= 100 &&
            uts >= 0 && uts <= 100 &&
            uas >= 0 && uas <= 100) {

            nilaiTugas = tugas;
            nilaiUTS = uts;
            nilaiUAS = uas;

        } else {
            throw new IllegalArgumentException("Nilai harus 0-100!");
        }
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public double hitungNilaiAkhir() {
        return nilaiTugas * 0.3 +
               nilaiUTS * 0.3 +
               nilaiUAS * 0.4;
    }

    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    void tampilkanData() {
        System.out.println("\n HASIL PENILAIAN MAHASISWA ");
        System.out.println("NIM         : " + nim);
        System.out.println("Nama        : " + nama);
        System.out.println("Nilai Tugas : " + nilaiTugas);
        System.out.println("Nilai UTS   : " + nilaiUTS);
        System.out.println("Nilai UAS   : " + nilaiUAS);
        System.out.printf("Nilai Akhir  : %.2f%n", hitungNilaiAkhir());
        System.out.println("Status      : " + tentukanStatus());
    }
}

public class Pengelolaan_Nilai_Mahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        double tugas, uts, uas;

        while (true) {
            System.out.print("Nilai Tugas: ");
            tugas = input.nextDouble();

            System.out.print("Nilai UTS: ");
            uts = input.nextDouble();

            System.out.print("Nilai UAS: ");
            uas = input.nextDouble();

            if (tugas >= 0 && tugas <= 100 &&
                uts >= 0 && uts <= 100 &&
                uas >= 0 && uas <= 100) {
                break;
            }

            System.out.println("Nilai harus 0-100. Input ulang.\n");
        }

        Mahasiswa mhs = new Mahasiswa(nim, nama, tugas, uts, uas);

        mhs.tampilkanData();

        input.close();
    }
}