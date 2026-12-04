package Pertemuan10;

// Class induk atau superclass
public class Animal {

    // Enkapsulasi: atribut dibuat private
    private String nama;

    // Constructor
    public Animal(String nama) {
        this.nama = nama;
    }

    // Getter untuk mengambil nama
    public String getNama() {
        return nama;
    }

    // Setter untuk mengubah nama
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Method suara hewan
    public void suaraHewan() {
        System.out.println("Hewan mengeluarkan suara");
    }

    // Method gerakan hewan
    public void bergerak() {
        System.out.println("Hewan sedang bergerak");
    }
}