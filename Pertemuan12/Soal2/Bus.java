package Pertemuan12.Soal2;

public class Bus extends Kendaraan {

    @Override
    public String jenisKendaraan() {
        return "Bus";
    }

    @Override
    public int getTarif() {
        return 10000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return getTarif() * jam;
    }
}