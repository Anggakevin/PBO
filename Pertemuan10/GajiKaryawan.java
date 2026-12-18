package GajiKaryawan;

import java.util.Scanner;

/*
 * PROYEK: SISTEM PENGHITUNG GAJI KARYAWAN
 *
 * Implementasi materi:
 * P2  : Tipe data, variabel, method, dan ekspresi
 * P3  : Control statement (if, else, switch)
 * P4  : Function dan parameter
 * P5  : Encapsulation
 * P7  : Memory management dan static variable
 * P8-9: Inheritance
 * P10 : Polymorphism
 */

public class GajiKaryawan {

    // P2 dan P7: static variable
    static final double BATAS_PAJAK = 5000000;

    // P3: switch untuk menentukan persentase tunjangan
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

    // P3: switch untuk menentukan tarif lembur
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

    // P4: function dengan parameter dan return value
    static double hitungTunjangan(double gajiPokok, double persen) {
        return gajiPokok * persen;
    }

    // P3: if untuk menghitung upah lembur
    static double hitungLembur(int jamLembur, double tarif) {
        if (jamLembur > 0) {
            return jamLembur * tarif;
        }

        return 0;
    }

    // P3: if-else if-else untuk menentukan pajak
    static double hitungPersenPajak(double gajiKotor) {
        if (gajiKotor <= BATAS_PAJAK) {
            return 0.0;
        } else if (gajiKotor <= 10000000) {
            return 0.05;
        } else {
            return 0.10;
        }
    }

    // P2: menggunakan Math.round()
    static double bulatkan(double nilai) {
        return Math.round(nilai * 100) / 100.0;
    }

    // P4: function rekursif
    static double totalGaji(double gajiBersih, int bulan) {
        if (bulan == 0) {
            return 0;
        }

        return gajiBersih + totalGaji(gajiBersih, bulan - 1);
    }

    /*
     * P10: POLYMORPHISM
     *
     * Parameter menggunakan tipe superclass Karyawan.
     * Objek yang diterima dapat berupa:
     * - KaryawanTetap
     * - KaryawanKontrak
     * - Manajer
     *
     * Pemanggilan method yang sama, yaitu hitungBonus(),
     * akan menjalankan implementasi sesuai jenis objek aslinya.
     */
    static double prosesGaji(Karyawan k) {

        double gajiPokok = k.getGajiPokok();
        char golongan = k.getGolongan();
        int jamLembur = k.getJamLembur();

        double persenTunjangan = hitungPersenTunjangan(golongan);
        double tunjangan = hitungTunjangan(
                gajiPokok, persenTunjangan
        );

        double tarifLembur = hitungTarifLembur(golongan);
        double lembur = hitungLembur(jamLembur, tarifLembur);

        /*
         * P10: POLYMORPHISM
         *
         * Method hitungBonus() memiliki implementasi berbeda
         * pada setiap subclass.
         */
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

    // P4: void function dan parameter
    static void tampilkanSlip(
            Karyawan k,
            double tunjangan,
            double lembur,
            double bonus,
            double gajiKotor,
            double persenPajak,
            double pajak,
            double gajiBersih) {

        System.out.println("\n===== SLIP GAJI KARYAWAN =====");

        System.out.println(
                "ID / Nama   : "
                + k.getId() + " / " + k.getNama()
        );

        // P10: pemanggilan method yang di-override
        System.out.println("Jenis       : " + k.getJenis());
        System.out.println("Info        : " + k.getInfoKhusus());

        System.out.println("Golongan    : " + k.getGolongan());
        System.out.println("Departemen  : " + k.getDepartemen());

        if (k.isTetap()) {
            System.out.println("Status      : Karyawan tetap");
        } else {
            System.out.println("Status      : Karyawan kontrak");
        }

        System.out.println("Gaji pokok  : " + gajiPokokFormat(k.getGajiPokok()));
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

    // Method bantuan untuk format gaji
    static String gajiPokokFormat(double nilai) {
        return String.format("%.2f", nilai);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println(" SISTEM PENGHITUNG GAJI KARYAWAN");
        System.out.println("==================================");

        // P2: input data karyawan
        System.out.print("ID karyawan                 : ");
        int id = input.nextInt();

        input.nextLine();

        System.out.print("Nama karyawan               : ");
        String nama = input.nextLine();

        System.out.print("Golongan (A/B/C)            : ");
        char golongan = Character.toUpperCase(
                input.next().charAt(0)
        );

        System.out.print("Gaji pokok                  : ");
        double gajiPokok = input.nextDouble();

        System.out.print("Jam lembur                  : ");
        int jamLembur = input.nextInt();

        // P8-9: memilih subclass yang akan dibuat
        System.out.println("\nJenis karyawan:");
        System.out.println("1. Karyawan tetap");
        System.out.println("2. Karyawan kontrak");
        System.out.println("3. Manajer");

        System.out.print("Pilih (1/2/3)               : ");
        int pilihan = input.nextInt();

        /*
         * P10: POLYMORPHISM
         *
         * Variabel k bertipe superclass Karyawan.
         * Variabel tersebut dapat menyimpan objek dari subclass.
         */
        Karyawan k;

        // P3: switch untuk membuat objek sesuai pilihan
        switch (pilihan) {

            case 1: {
                System.out.print("Masa kerja (tahun)          : ");
                int tahun = input.nextInt();

                k = new KaryawanTetap(
                        id, nama, golongan,
                        gajiPokok, jamLembur, tahun
                );

                break;
            }

            case 2: {
                System.out.print("Durasi kontrak (bulan)      : ");
                int bulan = input.nextInt();

                k = new KaryawanKontrak(
                        id, nama, golongan,
                        gajiPokok, jamLembur, bulan
                );

                break;
            }

            case 3: {
                System.out.print("Masa kerja (tahun)          : ");
                int tahun = input.nextInt();

                System.out.print("Jumlah bawahan              : ");
                int bawahan = input.nextInt();

                k = new Manajer(
                        id, nama, golongan,
                        gajiPokok, jamLembur,
                        tahun, bawahan
                );

                break;
            }

            default:
                System.out.println(
                        "Pilihan jenis karyawan tidak valid."
                );
                input.close();
                return;
        }

        // P5: menggunakan setter
        k.setDepartemen("Keuangan");

        // P3: validasi data
        if (k.getGajiPokok() <= 0) {
            System.out.println(
                    "Data tidak valid: gaji pokok harus lebih dari 0."
            );

            input.close();
            return;
        }

        if (hitungPersenTunjangan(k.getGolongan()) < 0) {
            System.out.println(
                    "Golongan tidak dikenal. Gunakan A, B, atau C."
            );

            input.close();
            return;
        }

        // P10: menjalankan proses gaji secara polymorphism
        double gajiBersih = prosesGaji(k);

        // P8-9: memeriksa implementasi interface
        if (k instanceof Approver) {

            Approver a = (Approver) k;

            System.out.println();

            System.out.println(
                    "Persetujuan lembur " + k.getJamLembur()
                    + " jam : "
                    + (a.setujuiLembur(k.getJamLembur())
                            ? "Disetujui"
                            : "Ditolak (melebihi batas)")
            );
        }

        // P5: demonstrasi setter
        System.out.println();

        System.out.println(
                "Gaji pokok sebelum naik : " + k.getGajiPokok()
        );

        k.setGajiPokok(k.getGajiPokok() * 1.10);

        System.out.println(
                "Gaji pokok setelah naik : " + k.getGajiPokok()
        );

        // P4 dan P7: menghitung total gaji selama 12 bulan
        System.out.printf(
                "Total gaji bersih 12 bulan (sebelum naik): %.2f%n",
                totalGaji(gajiBersih, 12)
        );

        input.close();
    }
}

/*
 * P8-9: INTERFACE
 *
 * Interface digunakan sebagai kontrak method
 * yang harus diimplementasikan oleh class Manajer.
 */
interface Approver {

    boolean setujuiLembur(int jam);
}

/*
 * P5: ENCAPSULATION
 * P8-9: SUPERCLASS
 *
 * Class Karyawan menjadi class induk
 * bagi KaryawanTetap dan KaryawanKontrak.
 */
class Karyawan {

    // P5: private attributes
    private int id;
    private String nama;
    private char golongan;
    private boolean tetap;
    private double gajiPokok;
    private int jamLembur;

    // P5: protected attribute
    protected String departemen = "Umum";

    // Constructor superclass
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

        setGajiPokok(gajiPokok);
        setJamLembur(jamLembur);
    }

    /*
     * P10: POLYMORPHISM
     *
     * Method dasar yang dapat di-override oleh subclass.
     */
    public double hitungBonus() {
        return 0;
    }

    public String getJenis() {
        return "Karyawan";
    }

    public String getInfoKhusus() {
        return "-";
    }

    // P5: GETTER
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

    // P5: SETTER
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

/*
 * P8-9: SINGLE INHERITANCE
 * KaryawanTetap mewarisi class Karyawan.
 *
 * P8-9: HIERARCHICAL INHERITANCE
 * Karyawan juga menjadi superclass KaryawanKontrak.
 */
class KaryawanTetap extends Karyawan {

    protected int masaKerja;

    public KaryawanTetap(
            int id,
            String nama,
            char golongan,
            double gajiPokok,
            int jamLembur,
            int masaKerja) {

        super(
                id, nama, golongan,
                true, gajiPokok, jamLembur
        );

        this.masaKerja = masaKerja;
    }

    /*
     * P10: METHOD OVERRIDING
     *
     * Bonus karyawan tetap dihitung berdasarkan masa kerja.
     */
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

/*
 * P8-9: HIERARCHICAL INHERITANCE
 * KaryawanKontrak merupakan subclass dari Karyawan.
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

        super(
                id, nama, golongan,
                false, gajiPokok, jamLembur
        );

        this.durasiKontrak = durasiKontrak;
    }

    /*
     * P10: METHOD OVERRIDING
     *
     * Bonus karyawan kontrak dihitung berdasarkan
     * durasi kontrak.
     */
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

/*
 * P8-9: MULTILEVEL INHERITANCE
 *
 * Karyawan -> KaryawanTetap -> Manajer
 *
 * P8-9: INTERFACE
 * Manajer mengimplementasikan interface Approver.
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

        super(
                id, nama, golongan,
                gajiPokok, jamLembur, masaKerja
        );

        this.jumlahBawahan = jumlahBawahan;
    }

    /*
     * P10: METHOD OVERRIDING
     *
     * Bonus manajer merupakan gabungan dari:
     * - Bonus masa kerja
     * - Tambahan bonus berdasarkan jumlah bawahan
     */
    @Override
    public double hitungBonus() {
        return super.hitungBonus()
                + (jumlahBawahan * 200000);
    }

    @Override
    public String getJenis() {
        return "Manajer " + departemen;
    }

    @Override
    public String getInfoKhusus() {
        return super.getInfoKhusus()
                + ", " + jumlahBawahan + " bawahan";
    }

    // Implementasi method dari interface Approver
    @Override
    public boolean setujuiLembur(int jam) {
        return jam <= 40;
    }
}