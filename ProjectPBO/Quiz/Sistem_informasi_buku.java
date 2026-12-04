class buku {
    String judul;
    String penulis;
    int tahunTerbit;

    buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
    void tampilkaninfo() {
        System.out.println(" Data Buku ");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
    }
}
public class Sistem_informasi_buku {
    public static void main(String[] args) {
        buku buku1 = new buku("Dasar Pemrograman", "Elevyn Shebynn", 2005);
        buku1.tampilkaninfo();
        
        buku buku2 = new buku( "Pemrograman Java", "Kevin angga",  2007);
        buku2.tampilkaninfo();

    }
}