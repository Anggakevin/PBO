package Pertemuan10;

// Class Bebek merupakan turunan dari Animal
public class Bebek extends Animal {

    // Constructor
    public Bebek(String nama) {
        super(nama);
    }

    // Override method suaraHewan
    @Override
    public void suaraHewan() {
        System.out.println(getNama() + " bersuara: kwek kwek");
    }

    // Override method bergerak
    @Override
    public void bergerak() {
        System.out.println(getNama() + " sedang berenang dan berjalan");
    }
}