package fai;

// Class Babi merupakan turunan dari Animal
public class Babi extends Animal {

    // Constructor
    public Babi(String nama) {
        super(nama);
    }

    // Override method suaraHewan
    @Override
    public void suaraHewan() {
        System.out.println(getNama() + " bersuara: ngok ngok");
    }

    // Override method bergerak
    @Override
    public void bergerak() {
        System.out.println(getNama() + " sedang berlari");
    }
}