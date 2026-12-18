package Pertemuan08;

// Superclass atau kelas induk
class Karyawan {

    private int id;
    private String nama;
    private char golongan;
    private boolean tetap;
    private double gajiPokok;
    private int jamLembur;

    protected String departemen = "Umum";

    public Karyawan(int id, String nama, char golongan,
                    boolean tetap, double gajiPokok, int jamLembur) {

        this.id = id;
        this.nama = nama;
        this.golongan = golongan;
        this.tetap = tetap;
        setGajiPokok(gajiPokok);
        setJamLembur(jamLembur);
    }

    public double hitungBonus() {
        return 0;
    }

    public String getJenis() {
        return "Karyawan";
    }

    public String getInfoKhusus() {
        return "-";
    }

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