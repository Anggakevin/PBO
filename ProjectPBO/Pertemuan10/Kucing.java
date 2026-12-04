package Pertemuan10;

// Class Kucing merupakan turunan dari Animal
public class Kucing extends Animal {

    // Constructor
    public Kucing(String nama) {
        super(nama);
    }

    // Override method suaraHewan
    @Override
    public void suaraHewan() {
        System.out.println(getNama() + " bersuara: meong meong");
    }

    // Override method bergerak
    @Override
    public void bergerak() {
        System.out.println(getNama() + " sedang berjalan");
    }
}