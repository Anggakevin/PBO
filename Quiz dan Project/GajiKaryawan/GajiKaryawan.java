package GajiKaryawan;

import java.util.Scanner;

/**
 * Proyek: Sistem Penghitung Gaji Karyawan
 *
 * Gabungan Pertemuan 2 - 9:
 * P2 = tipe data, variabel, method, ekspresi
 * P3 = control statement
 * P4 = function dan parameter
 * P5 = encapsulation
 * P7 = memory management
 * P8-9 = inheritance (basic dan details)
 *
 * Struktur inheritance pada proyek ini:
 *
 *   Karyawan (superclass)
 *     |-- KaryawanTetap   (Single + Hierarchical)
 *     |     |-- Manajer   (Multilevel, + implements Approver = Multiple via interface)
 *     |-- KaryawanKontrak (Hierarchical)
 *
 * Kombinasi semuanya pada class Manajer menghasilkan Hybrid Inheritance.
 */
public class GajiKaryawan {

    // [P2 & P7] STATIC VARIABLE
    static final double BATAS_PAJAK = 5000000;

    // [P3] SWITCH
    static double hitungPersenTunjangan(char golongan) {
        switch (golongan) {
            case 'A':
                return 0.20;
            case 'B':
                return 0.15;
            case 'C':
                return 0.10;
            default:
                return -1;
        }
    }

    // [P3] SWITCH
    static double hitungTarifLembur(char golongan) {
        switch (golongan) {
            case 'A':
                return 30000;
            case 'B':
                return 25000;
            case 'C':
                return 20000;
            default:
                return 0;
        }
    }

    // [P4] Function dengan parameter
    static double hitungTunjangan(double gajiPokok, double persen) {
        return gajiPokok * persen;
    }

    // [P3] IF
    static double hitungLembur(int jamLembur, double tarif) {
        if (jamLembur > 0) {
            return jamLembur * tarif;
        }
        return 0;
    }

    // [P3] IF - ELSE IF - ELSE
    static double hitungPersenPajak(double gajiKotor) {
        if (gajiKotor <= BATAS_PAJAK) {
            return 0.0;
        } else if (gajiKotor <= 10000000) {
            return 0.05;
        } else {
            return 0.10;
        }
    }

    // [P2] Math.round
    static double bulatkan(double nilai) {
        return Math.round(nilai * 100) / 100.0;
    }

    // [P4] Fungsi rekursif
    static double totalGaji(double gajiBersih, int bulan) {
        if (bulan == 0) {
            return 0;
        }

        return gajiBersih + totalGaji(gajiBersih, bulan - 1);
    }

    // [P7] A TYPICAL CALLING SEQUENCE
    // main() -> prosesGaji() -> hitung... -> tampilkanSlip() -> kembali ke main()

    // [P7] REFERENCE VARIABLE
    // [P8-9] POLYMORPHISM
    // Parameter k bertipe Karyawan, tetapi objek aslinya bisa berupa
    // KaryawanTetap, KaryawanKontrak, atau Manajer. Method hitungBonus()
    // yang dipanggil mengikuti tipe objek yang sebenarnya.
    static double prosesGaji(Karyawan k) {

        double gajiPokok = k.getGajiPokok();
        char golongan = k.getGolongan();
        int jamLembur = k.getJamLembur();

        double persenTunjangan = hitungPersenTunjangan(golongan);
        double tunjangan = hitungTunjangan(gajiPokok, persenTunjangan);

        double tarifLembur = hitungTarifLembur(golongan);
        double lembur = hitungLembur(jamLembur, tarifLembur);

        // [P8-9] Method hasil override di subclass
        double bonus = k.hitungBonus();

        double gajiKotor = gajiPokok + tunjangan + lembur + bonus;

        double persenPajak = hitungPersenPajak(gajiKotor);
        double pajak = gajiKotor * persenPajak;
        double gajiBersih = bulatkan(gajiKotor - pajak);

        tampilkanSlip(
                k,
                tunjangan,
                lembur,
                bonus,
                gajiKotor,
                persenPajak,
                pajak,
                gajiBersih
        );

        return gajiBersih;
    }

    // [P4] VOID FUNCTION
    // [P7] Call Frames - Reference Variables
    static void tampilkanSlip(
            Karyawan k,
            double tunjangan,
            double lembur,
            double bonus,
            double gajiKotor,
            double persenPajak,
            double pajak,
            double gajiBersih) {

        System.out.println("===== SLIP GAJI KARYAWAN =====");
        System.out.println(
                "ID / Nama   : "
                + k.getId() + " / " + k.getNama()
        );

        // [P8-9] getJenis() dan getInfoKhusus() di-override oleh subclass
        System.out.println("Jenis       : " + k.getJenis());
        System.out.println("Info        : " + k.getInfoKhusus());

        System.out.println("Golongan    : " + k.getGolongan());
        System.out.println("Departemen  : " + k.getDepartemen());

        // [P3] IF - ELSE
        if (k.isTetap()) {
            System.out.println("Status      : Karyawan tetap");
        } else {
            System.out.println("Status      : Karyawan kontrak");
        }

        System.out.println("Gaji pokok  : " + k.getGajiPokok());
        System.out.println("Tunjangan   : " + tunjangan);
        System.out.println("Upah lembur : " + lembur);
        System.out.println("Bonus       : " + bonus);
        System.out.println("Gaji kotor  : " + gajiKotor);

        System.out.println(
                "Pajak (" + (int) (persenPajak * 100)
                + "%): " + pajak
        );

        System.out.println("------------------------------");
        System.out.println("Gaji bersih : " + gajiBersih);
    }

    // =========================================================
    // MAIN PROGRAM
    // =========================================================

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // [P2] INPUT DATA
        System.out.print("ID karyawan                 : ");
        int id = input.nextInt();

        input.nextLine();

        System.out.print("Nama karyawan               : ");
        String nama = input.nextLine();

        System.out.print("Golongan (A/B/C)            : ");
        char golongan = Character.toUpperCase(input.next().charAt(0));

        System.out.print("Gaji pokok                  : ");
        double gajiPokok = input.nextDouble();

        System.out.print("Jam lembur                  : ");
        int jamLembur = input.nextInt();

        // [P8-9] PILIH JENIS KARYAWAN
        System.out.println("Jenis karyawan:");
        System.out.println("  1. Karyawan tetap");
        System.out.println("  2. Karyawan kontrak");
        System.out.println("  3. Manajer");
        System.out.print("Pilih (1/2/3)               : ");
        int pilihan = input.nextInt();

        // [P8-9] Reference variable bertipe superclass (Karyawan)
        // dapat menampung objek dari subclass mana pun.
        Karyawan k;

        // [P3] SWITCH
        switch (pilihan) {
            case 1: {
                System.out.print("Masa kerja (tahun)          : ");
                int tahun = input.nextInt();
                k = new KaryawanTetap(
                        id, nama, golongan, gajiPokok, jamLembur, tahun);
                break;
            }
            case 2: {
                System.out.print("Durasi kontrak (bulan)      : ");
                int bulan = input.nextInt();
                k = new KaryawanKontrak(
                        id, nama, golongan, gajiPokok, jamLembur, bulan);
                break;
            }
            case 3: {
                System.out.print("Masa kerja (tahun)          : ");
                int tahun = input.nextInt();
                System.out.print("Jumlah bawahan              : ");
                int bawahan = input.nextInt();
                k = new Manajer(
                        id, nama, golongan, gajiPokok, jamLembur,
                        tahun, bawahan);
                break;
            }
            default:
                System.out.println("Pilihan jenis karyawan tidak valid.");
                input.close();
                return;
        }

        // [P5] SETTER
        k.setDepartemen("Keuangan");

        // [P3] VALIDASI
        if (k.getGajiPokok() <= 0) {
            System.out.println(
                    "Data tidak valid: gaji pokok harus lebih dari 0."
            );
            input.close();
            return;
        }

        if (hitungPersenTunjangan(k.getGolongan()) < 0) {
            System.out.println(
                    "Golongan " + k.getGolongan()
                    + " tidak dikenal (hanya A/B/C)."
            );
            input.close();
            return;
        }

        System.out.println();

        double gajiBersih = prosesGaji(k);

        // [P8-9] MULTIPLE INHERITANCE VIA INTERFACE
        // instanceof dipakai untuk memeriksa apakah objek
        // mengimplementasikan interface Approver.
        if (k instanceof Approver) {
            Approver a = (Approver) k;
            System.out.println();
            System.out.println(
                    "Persetujuan lembur " + k.getJamLembur() + " jam : "
                    + (a.setujuiLembur(k.getJamLembur())
                            ? "Disetujui" : "Ditolak (melebihi batas)")
            );
        }

        // [P5] DEMO SETTER
        System.out.println();
        System.out.println(
                "Gaji pokok sebelum naik : " + k.getGajiPokok()
        );

        k.setGajiPokok(k.getGajiPokok() * 1.10);

        System.out.println(
                "Gaji pokok setelah naik : " + k.getGajiPokok()
        );

        // [P4 & P7] FUNGSI REKURSIF
        System.out.printf(
                "Total gaji bersih 12 bulan (sebelum naik): %.2f%n",
                totalGaji(gajiBersih, 12)
        );

        input.close();
    }
}


/**
 * [P8-9] INTERFACE (Multiple Inheritance)
 *
 * Java tidak mendukung multiple inheritance antar class,
 * tetapi sebuah class boleh mengimplementasikan interface.
 * Interface ini hanya berisi method abstract.
 */
interface Approver {
    boolean setujuiLembur(int jam);
}


/**
 * [P5] ENKAPSULASI
 * [P8-9] SUPERCLASS (kelas induk)
 *
 * private   = hanya dapat diakses oleh class itu sendiri
 * protected = dapat diakses class ini dan turunannya
 * public    = dapat diakses oleh semua class
 */
class Karyawan {

    // [P5] PRIVATE ATTRIBUTE
    // Subclass tidak bisa mengakses langsung, harus lewat getter.
    private int id;
    private String nama;
    private char golongan;
    private boolean tetap;
    private double gajiPokok;
    private int jamLembur;

    // [P5] PROTECTED ATTRIBUTE
    // Dapat diakses langsung oleh subclass.
    protected String departemen = "Umum";

    // [P5] CONSTRUCTOR
    public Karyawan(
            int id,
            String nama,
            char golongan,
            boolean tetap,
            double gajiPokok,
            int jamLembur) {

        this.id = id;
        this.nama = nama;
        this.golongan = golongan;
        this.tetap = tetap;

        // Menggunakan setter agar validasi berjalan.
        setGajiPokok(gajiPokok);
        setJamLembur(jamLembur);
    }

    // [P8-9] Method yang akan di-override oleh subclass.
    // Untuk karyawan umum, bonus bernilai 0.
    public double hitungBonus() {
        return 0;
    }

    public String getJenis() {
        return "Karyawan";
    }

    public String getInfoKhusus() {
        return "-";
    }

    // [P5] GETTER
    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public char getGolongan() {
        return golongan;
    }

    public boolean isTetap() {
        return tetap;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    public int getJamLembur() {
        return jamLembur;
    }

    public String getDepartemen() {
        return departemen;
    }

    // [P5] SETTER
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setGolongan(char golongan) {
        this.golongan = golongan;
    }

    public void setTetap(boolean tetap) {
        this.tetap = tetap;
    }

    public void setGajiPokok(double gajiPokok) {
        if (gajiPokok > 0) {
            this.gajiPokok = gajiPokok;
        } else {
            this.gajiPokok = 0;
        }
    }

    public void setJamLembur(int jamLembur) {
        if (jamLembur >= 0) {
            this.jamLembur = jamLembur;
        } else {
            this.jamLembur = 0;
        }
    }

    public void setDepartemen(String departemen) {
        this.departemen = departemen;
    }
}


/**
 * [P8-9] SINGLE INHERITANCE
 * KaryawanTetap diturunkan dari satu superclass (Karyawan).
 *
 * [P8-9] HIERARCHICAL INHERITANCE
 * Karyawan juga menjadi induk dari KaryawanKontrak,
 * jadi satu superclass memiliki beberapa subclass.
 */
class KaryawanTetap extends Karyawan {

    // Atribut tambahan milik subclass.
    // protected agar bisa dipakai oleh Manajer (turunannya).
    protected int masaKerja;

    // [P8-9] Constructor subclass memanggil constructor superclass
    // dengan super(). Nilai tetap otomatis diisi true.
    public KaryawanTetap(
            int id,
            String nama,
            char golongan,
            double gajiPokok,
            int jamLembur,
            int masaKerja) {

        super(id, nama, golongan, true, gajiPokok, jamLembur);
        this.masaKerja = masaKerja;
    }

    // [P8-9] OVERRIDE: bonus loyalitas Rp100.000 per tahun masa kerja
    @Override
    public double hitungBonus() {
        return masaKerja * 100000;
    }

    @Override
    public String getJenis() {
        return "Karyawan Tetap";
    }

    @Override
    public String getInfoKhusus() {
        return "Masa kerja " + masaKerja + " tahun";
    }
}


/**
 * [P8-9] HIERARCHICAL INHERITANCE
 * KaryawanKontrak adalah subclass kedua dari Karyawan.
 */
class KaryawanKontrak extends Karyawan {

    private int durasiKontrak;

    public KaryawanKontrak(
            int id,
            String nama,
            char golongan,
            double gajiPokok,
            int jamLembur,
            int durasiKontrak) {

        // tetap = false karena karyawan kontrak
        super(id, nama, golongan, false, gajiPokok, jamLembur);
        this.durasiKontrak = durasiKontrak;
    }

    // [P8-9] OVERRIDE: kompensasi kontrak Rp50.000 per bulan kontrak
    @Override
    public double hitungBonus() {
        return durasiKontrak * 50000;
    }

    @Override
    public String getJenis() {
        return "Karyawan Kontrak";
    }

    @Override
    public String getInfoKhusus() {
        return "Durasi kontrak " + durasiKontrak + " bulan";
    }

    public int getDurasiKontrak() {
        return durasiKontrak;
    }
}


/**
 * [P8-9] MULTILEVEL INHERITANCE
 * Karyawan -> KaryawanTetap -> Manajer
 *
 * [P8-9] MULTIPLE INHERITANCE (via interface)
 * Manajer extends satu class dan implements interface Approver.
 *
 * [P8-9] HYBRID INHERITANCE
 * Gabungan multilevel, hierarchical, dan interface dalam satu struktur.
 */
class Manajer extends KaryawanTetap implements Approver {

    private int jumlahBawahan;

    public Manajer(
            int id,
            String nama,
            char golongan,
            double gajiPokok,
            int jamLembur,
            int masaKerja,
            int jumlahBawahan) {

        super(id, nama, golongan, gajiPokok, jamLembur, masaKerja);
        this.jumlahBawahan = jumlahBawahan;
    }

    // [P8-9] OVERRIDE + super.
    // super.hitungBonus() memanggil bonus milik KaryawanTetap,
    // lalu ditambah tunjangan Rp200.000 per bawahan.
    @Override
    public double hitungBonus() {
        return super.hitungBonus() + (jumlahBawahan * 200000);
    }

    @Override
    public String getJenis() {
        // departemen adalah protected di Karyawan, jadi
        // dapat diakses langsung oleh subclass.
        return "Manajer " + departemen;
    }

    @Override
    public String getInfoKhusus() {
        return super.getInfoKhusus() + ", " + jumlahBawahan + " bawahan";
    }

    // [P8-9] Implementasi method dari interface Approver
    @Override
    public boolean setujuiLembur(int jam) {
        return jam <= 40;
    }
}