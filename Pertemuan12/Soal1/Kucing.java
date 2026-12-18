package Pertemuan12.Soal1;

public class Kucing extends Hewan {
    @Override
    public String getNama() {
        return "Kucing";
    }

    @Override
    public void suara() {
        System.out.println("Meong meong");
    }
}