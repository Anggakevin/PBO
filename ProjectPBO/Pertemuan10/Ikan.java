package Pertemuan10;

// Class Ikan merupakan turunan dari Animal
public class Ikan extends Animal {

    // Constructor
    public Ikan(String nama) {
        super(nama);
    }

    // Override method suaraHewan
    @Override
    public void suaraHewan() {
        System.out.println(getNama() + " bersuara: blub blub");
    }

    // Override method bergerak
    @Override
    public void bergerak() {
        System.out.println(getNama() + " sedang berenang");
    }
}