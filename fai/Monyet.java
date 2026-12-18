package fai;

// Class Monyet merupakan turunan dari Animal
public class Monyet extends Animal {

    // Constructor
    public Monyet(String nama) {
        super(nama);
    }

    // Override method suaraHewan
    @Override
    public void suaraHewan() {
        System.out.println(getNama() + " bersuara: uu aa uu aa");
    }

    // Override method bergerak
    @Override
    public void bergerak() {
        System.out.println(getNama() + " sedang memanjat pohon");
    }
}