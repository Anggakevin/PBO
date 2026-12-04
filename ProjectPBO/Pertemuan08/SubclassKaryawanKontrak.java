package Pertemuan08;

// Hierarchical Inheritance
class KaryawanKontrak extends Karyawan {

    private int durasiKontrak;

    public KaryawanKontrak(int id, String nama, char golongan,
                           double gajiPokok, int jamLembur,
                           int durasiKontrak) {

        super(id, nama, golongan, false, gajiPokok, jamLembur);
        this.durasiKontrak = durasiKontrak;
    }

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