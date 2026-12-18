package Pertemuan10;

// Class Burung merupakan turunan dari Animal
public class Burung extends Animal {

    // Constructor
    public Burung(String nama) {
        super(nama);
    }

    // Override method suaraHewan
    @Override
    public void suaraHewan() {
        System.out.println(getNama() + " bersuara: berkicau");
    }

    // Override method bergerak
    @Override
    public void bergerak() {
        System.out.println(getNama() + " sedang terbang");
    }
}