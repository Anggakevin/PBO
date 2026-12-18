package GajiKaryawan;

/*
 * P1: Persiapan lingkungan Java
 * P1 merupakan tahap instalasi
 */

import java.util.*;

public class GajiKaryawan {

    // P2 dan P7: static variable
    static final double BATAS_PAJAK = 5000000;

    // P12: Java Collection menggunakan ArrayList
    static ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    // P3: switch untuk menentukan persentase tunjangan
    static double hitungPersenTunjangan(char golongan) {
        switch (golongan) {
            case 'A': return 0.20;
            case 'B': return 0.15;
            case 'C': return 0.10;
            default: return -1;
        }
    }

    // P3: switch untuk menentukan tarif lembur
    static double hitungTarifLembur(char golongan) {
        switch (golongan) {
            case 'A': return 30000;
            case 'B': return 25000;
            case 'C': return 20000;
            default: return 0;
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

    // P3: if-else untuk menentukan pajak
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

    // P11: membaca input integer dengan try-catch
    static int bacaInt(Scanner input, String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine();

            try {
                return Integer.parseInt(teks.trim());
            } catch (NumberFormatException e) {
                System.out.println(
                    "Input harus berupa angka bulat. Coba lagi."
                );
            }
        }
    }

    // P11: membaca input double dengan try-catch
    static double bacaDouble(Scanner input, String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine();

            try {
                return Double.parseDouble(teks.trim());
            } catch (NumberFormatException e) {
                System.out.println(
                    "Input harus berupa angka. Coba lagi."
                );
            }
        }
    }

    // P11: membaca golongan dengan multi-catch
    static char bacaGolongan(Scanner input) {
        while (true) {
            System.out.print("Golongan (A/B/C)            : ");
            String teks = input.nextLine().trim();

            try {
                char golongan = Character.toUpperCase(
                    teks.charAt(0)
                );

                if (teks.length() != 1 ||
                    (golongan != 'A' &&
                     golongan != 'B' &&
                     golongan != 'C')) {

                    throw new IllegalArgumentException(
                        "Golongan hanya boleh A, B, atau C."
                    );
                }

                return golongan;

            } catch (IndexOutOfBoundsException |
                     IllegalArgumentException e) {

                System.out.println(
                    "Golongan tidak valid. Masukkan A, B, atau C."
                );
            }
        }
    }

    // P11: validasi menggunakan throw
    static void validasiData(
            double gajiPokok,
            int jamLembur,
            int pilihan) {

        if (gajiPokok <= 0) {
            throw new IllegalArgumentException(
                "Gaji pokok harus lebih dari 0."
            );
        }

        if (jamLembur < 0) {
            throw new IllegalArgumentException(
                "Jam lembur tidak boleh negatif."
            );
        }

        if (pilihan < 1 || pilihan > 3) {
            throw new IllegalArgumentException(
                "Pilihan jenis karyawan harus 1, 2, atau 3."
            );
        }
    }

    /*
     * P10: POLYMORPHISM
     * Parameter menggunakan superclass Karyawan.
     */
    static double prosesGaji(Karyawan k) {

        double gajiPokok = k.getGajiPokok();
        char golongan = k.getGolongan();
        int jamLembur = k.getJamLembur();

        double persenTunjangan =
            hitungPersenTunjangan(golongan);

        double tunjangan =
            hitungTunjangan(gajiPokok, persenTunjangan);

        double tarifLembur =
            hitungTarifLembur(golongan);

        double lembur =
            hitungLembur(jamLembur, tarifLembur);

        // P10: method overriding sesuai jenis objek
        double bonus = k.hitungBonus();

        double gajiKotor =
            gajiPokok + tunjangan + lembur + bonus;

        double persenPajak =
            hitungPersenPajak(gajiKotor);

        double pajak = gajiKotor * persenPajak;

        double gajiBersih =
            bulatkan(gajiKotor - pajak);

        tampilkanSlip(
            k, tunjangan, lembur, bonus,
            gajiKotor, persenPajak, pajak, gajiBersih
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
            "ID / Nama   : " + k.getId() + " / " + k.getNama()
        );

        System.out.println("Jenis       : " + k.getJenis());
        System.out.println("Info        : " + k.getInfoKhusus());
        System.out.println("Golongan    : " + k.getGolongan());
        System.out.println("Departemen  : " + k.getDepartemen());

        if (k.isTetap()) {
            System.out.println("Status      : Karyawan tetap");
        } else {
            System.out.println("Status      : Karyawan kontrak");
        }

        System.out.println(
            "Gaji pokok  : " + gajiPokokFormat(k.getGajiPokok())
        );

        System.out.println("Tunjangan   : " + tunjangan);
        System.out.println("Upah lembur : " + lembur);
        System.out.println("Bonus       : " + bonus);
        System.out.println("Gaji kotor  : " + gajiKotor);

        System.out.println(
            "Pajak (" + (int)(persenPajak * 100) + "%): " + pajak
        );

        System.out.println("------------------------------");
        System.out.println("Gaji bersih : " + gajiBersih);
    }

    static String gajiPokokFormat(double nilai) {
        return String.format("%.2f", nilai);
    }

    // ==========================================
    // P12: JAVA COLLECTION
    // ==========================================

    // P12: Menampilkan seluruh data karyawan
    static void tampilkanSemuaKaryawan() {
        System.out.println("\n===== DAFTAR KARYAWAN =====");

        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
            return;
        }

        // P12: Perulangan for-each pada Collection
        for (Karyawan k : daftarKaryawan) {
            System.out.println(
                "ID: " + k.getId()
                + " | Nama: " + k.getNama()
                + " | Jenis: " + k.getJenis()
                + " | Gaji Pokok: " + k.getGajiPokok()
            );
        }
    }

    // P12: Mencari data menggunakan contains()
    static void cariKaryawan(int id) {
        Karyawan pencarian = new Karyawan(
            id, "", 'A', false, 1, 0
        );

        if (daftarKaryawan.contains(pencarian)) {
            for (Karyawan k : daftarKaryawan) {
                if (k.getId() == id) {
                    System.out.println("Data karyawan ditemukan.");
                    System.out.println("ID: " + k.getId());
                    System.out.println("Nama: " + k.getNama());
                    System.out.println("Jenis: " + k.getJenis());
                    System.out.println("Gaji pokok: " + k.getGajiPokok());
                    return;
                }
            }
        } else {
            System.out.println("Data karyawan tidak ditemukan.");
        }
    }

    // P12: Menghapus data menggunakan remove()
    static void hapusKaryawan(int id) {
        Karyawan dataHapus = new Karyawan(
            id, "", 'A', false, 1, 0
        );

        if (daftarKaryawan.remove(dataHapus)) {
            System.out.println("Data karyawan berhasil dihapus.");
        } else {
            System.out.println("Data karyawan tidak ditemukan.");
        }
    }

    // P12: Menu pengelolaan Collection
    static void menuCollection(Scanner input) {
        int pilihan;

        do {
            System.out.println("\n===== MENU DATA KARYAWAN (P12) =====");
            System.out.println("1. Tampilkan semua karyawan");
            System.out.println("2. Cari karyawan berdasarkan ID");
            System.out.println("3. Hapus data karyawan berdasarkan ID");
            System.out.println("4. Hapus semua data karyawan");
            System.out.println("5. Tampilkan jumlah data karyawan");
            System.out.println("0. Kembali / Keluar");
            System.out.print("Pilih menu: ");

            try {
                pilihan = Integer.parseInt(input.nextLine().trim());

                switch (pilihan) {
                    case 1:
                        tampilkanSemuaKaryawan();
                        break;

                    case 2:
                        int idCari = bacaInt(
                            input, "Masukkan ID yang dicari: "
                        );
                        cariKaryawan(idCari);
                        break;

                    case 3:
                        int idHapus = bacaInt(
                            input, "Masukkan ID yang dihapus: "
                        );
                        hapusKaryawan(idHapus);
                        break;

                    case 4:
                        daftarKaryawan.clear();
                        System.out.println(
                            "Semua data karyawan berhasil dihapus."
                        );
                        break;

                    case 5:
                        System.out.println(
                            "Jumlah data karyawan: "
                            + daftarKaryawan.size()
                        );
                        break;

                    case 0:
                        System.out.println(
                            "Keluar dari menu Collection."
                        );
                        break;

                    default:
                        System.out.println(
                            "Pilihan menu tidak tersedia."
                        );
                }

            } catch (NumberFormatException e) {
                System.out.println("Input menu harus berupa angka.");
                pilihan = -1;
            }

        } while (pilihan != 0);
    }

    // ==========================================
    // MAIN PROGRAM
    // ==========================================

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.println("==================================");
            System.out.println(" SISTEM PENGHITUNG GAJI KARYAWAN");
            System.out.println("==================================");

            // P11: input dibaca melalui method try-catch
            int id = bacaInt(
                input, "ID karyawan                 : "
            );

            System.out.print("Nama karyawan               : ");
            String nama = input.nextLine();

            char golongan = bacaGolongan(input);

            double gajiPokok = bacaDouble(
                input, "Gaji pokok                  : "
            );

            int jamLembur = bacaInt(
                input, "Jam lembur                  : "
            );

            System.out.println("\nJenis karyawan:");
            System.out.println("1. Karyawan tetap");
            System.out.println("2. Karyawan kontrak");
            System.out.println("3. Manajer");

            int pilihan = bacaInt(
                input, "Pilih (1/2/3)               : "
            );

            // P11: validasi menggunakan throw
            validasiData(gajiPokok, jamLembur, pilihan);

            /*
             * P10: POLYMORPHISM
             * Variabel superclass dapat menyimpan objek subclass.
             */
            Karyawan k;

            // P3: switch untuk membuat objek
            switch (pilihan) {

                case 1: {
                    int tahun = bacaInt(
                        input, "Masa kerja (tahun)          : "
                    );

                    if (tahun < 0) {
                        throw new IllegalArgumentException(
                            "Masa kerja tidak boleh negatif."
                        );
                    }

                    k = new KaryawanTetap(
                        id, nama, golongan,
                        gajiPokok, jamLembur, tahun
                    );
                    break;
                }

                case 2: {
                    int bulan = bacaInt(
                        input, "Durasi kontrak (bulan)      : "
                    );

                    if (bulan <= 0) {
                        throw new IllegalArgumentException(
                            "Durasi kontrak harus lebih dari 0."
                        );
                    }

                    k = new KaryawanKontrak(
                        id, nama, golongan,
                        gajiPokok, jamLembur, bulan
                    );
                    break;
                }

                case 3: {
                    int tahun = bacaInt(
                        input, "Masa kerja (tahun)          : "
                    );

                    int bawahan = bacaInt(
                        input, "Jumlah bawahan              : "
                    );

                    if (tahun < 0 || bawahan < 0) {
                        throw new IllegalArgumentException(
                            "Masa kerja dan bawahan tidak boleh negatif."
                        );
                    }

                    k = new Manajer(
                        id, nama, golongan,
                        gajiPokok, jamLembur,
                        tahun, bawahan
                    );
                    break;
                }

                default:
                    throw new IllegalArgumentException(
                        "Jenis karyawan tidak valid."
                    );
            }

            // P12: Mengecek ID agar tidak terjadi data ganda
            Karyawan dataPencarian = new Karyawan(
                id, "", 'A', false, 1, 0
            );

            if (daftarKaryawan.contains(dataPencarian)) {
                throw new IllegalArgumentException(
                    "ID karyawan sudah terdaftar. Gunakan ID lain."
                );
            }

            // P12: Menambahkan objek karyawan ke ArrayList
            daftarKaryawan.add(k);
            System.out.println(
                "Data karyawan berhasil disimpan ke Collection."
            );

            // P5: menggunakan setter
            k.setDepartemen("Keuangan");

            // P10: menjalankan proses gaji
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

            // P4 dan P7: total gaji selama 12 bulan
            System.out.printf(
                "Total gaji bersih 12 bulan (sebelum naik): %.2f%n",
                totalGaji(gajiBersih, 12)
            );

            // P12: Menjalankan menu pengelolaan data karyawan
            menuCollection(input);

        } catch (IllegalArgumentException e) {

            // P11: menangani kesalahan validasi
            System.out.println(
                "\nTerjadi kesalahan: " + e.getMessage()
            );

        } catch (Exception e) {

            // P11: menangani exception lainnya
            System.out.println(
                "\nTerjadi exception: " + e.getMessage()
            );

        } finally {

            // P11: finally tetap dijalankan
            System.out.println("\nProses input selesai.");
            input.close();
        }
    }
}

/*
 * P8-9: INTERFACE
 */
interface Approver {
    boolean setujuiLembur(int jam);
}

/*
 * P5: ENCAPSULATION
 * P8-9: SUPERCLASS
 */
class Karyawan {

    private int id;
    private String nama;
    private char golongan;
    private boolean tetap;
    private double gajiPokok;
    private int jamLembur;

    protected String departemen = "Umum";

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

    // P10: method yang dapat di-override
    public double hitungBonus() {
        return 0;
    }

    public String getJenis() {
        return "Karyawan";
    }

    public String getInfoKhusus() {
        return "-";
    }

    // Getter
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

    // Setter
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

    // P12: equals() membandingkan karyawan berdasarkan ID
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Karyawan)) {
            return false;
        }

        Karyawan karyawan = (Karyawan) obj;
        return id == karyawan.id;
    }

    // P12: hashCode() konsisten dengan equals()
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}

/*
 * P8-9: SINGLE DAN HIERARCHICAL INHERITANCE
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

    // P10: method overriding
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

    // P10: method overriding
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
 * P8-9: MULTILEVEL INHERITANCE DAN INTERFACE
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

    // P10: method overriding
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

    @Override
    public boolean setujuiLembur(int jam) {
        return jam <= 40;
    }
}
