package classturunan;

public class Enkapsulasi {

    // atribut: dibuat private 
    private String nama;
    private double gajiPokok;
    private int jamLembur;

    // getter: untuk membaca nilai atribut private
    public String getNama() {
        return nama;
    }

    public double getGajiPokok() {
        return gajiPokok;
    }

    public int getJamLembur() {
        return jamLembur;
    }

    // setter:  mengisi nilai atribut private
    public void setNama(String nama) {
        this.nama = nama; // this.nama = atribut milik objek, nama = parameter
    }

    public void setGajiPokok(double gajiPokok) {
        if (gajiPokok > 0) {          // validasi: gaji harus lebih dari 0
            this.gajiPokok = gajiPokok;
        } else {
            this.gajiPokok = 0;       // jika tidak valid, akan diisi 0
        }
    }

    public void setJamLembur(int jamLembur) {
        if (jamLembur >= 0) {         // validasi: jam lembur tidak boleh negatif
            this.jamLembur = jamLembur;
        } else {
            this.jamLembur = 0;
        }
    }

    // method perhitungan: ikut dibungkus di dalam class
    public double hitungTunjangan() {
        return gajiPokok * 0.10;
    }

    public double hitungLembur() {
        return jamLembur * 25000;      
    }

    public double hitungGajiKotor() {
        return gajiPokok + hitungTunjangan() + hitungLembur();
    }

    public double hitungPajak() {
        if (hitungGajiKotor() > 5000000) { // pajak 5% jika di atas 5 juta
            return hitungGajiKotor() * 0.05;
        }
        return 0;
    }

    public double hitungGajiBersih() {
        return hitungGajiKotor() - hitungPajak();
    }
}