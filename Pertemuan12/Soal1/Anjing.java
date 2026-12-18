package Pertemuan12.Soal1;

public class Anjing extends Hewan {
    @Override
    public String getNama() {
        return "Anjing";
    }

    @Override
    public void suara() {
        System.out.println("Guk guk");
    }
}