package fai;

// Class Gorila merupakan turunan dari Animal
public class Gorila extends Animal {

    // Constructor
    public Gorila(String nama) {
        super(nama);
    }

    // Override method suaraHewan
    @Override
    public void suaraHewan() {
        System.out.println(getNama() + " bersuara: huu huu");
    }

    // Override method bergerak
    @Override
    public void bergerak() {
        System.out.println(getNama() + " sedang berjalan");
    }
}