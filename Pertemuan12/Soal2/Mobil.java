package Pertemuan12.Soal2;

public class Mobil extends Kendaraan {

    @Override
    public String jenisKendaraan() {
        return "Mobil";
    }

    @Override
    public int getTarif() {
        return 5000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return getTarif() * jam;
    }
}