package Pertemuan08;

// Single Inheritance
class KaryawanTetap extends Karyawan {

    protected int masaKerja;

    public KaryawanTetap(int id, String nama, char golongan,
                         double gajiPokok, int jamLembur,
                         int masaKerja) {

        super(id, nama, golongan, true, gajiPokok, jamLembur);
        this.masaKerja = masaKerja;
    }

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