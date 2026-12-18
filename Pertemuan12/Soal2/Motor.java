package Pertemuan12.Soal2;

public class Motor extends Kendaraan {

    @Override
    public String jenisKendaraan() {
        return "Motor";
    }

    @Override
    public int getTarif() {
        return 2000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return getTarif() * jam;
    }
}
