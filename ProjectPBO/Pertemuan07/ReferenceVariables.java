package Pertemuan07;

public class ReferenceVariables {

    static class Mahasiswa {
        String nama;
        int umur;

        Mahasiswa(String nama, int umur) {
            this.nama = nama;
            this.umur = umur;
        }
    }

    public static void main(String[] args) {

        Mahasiswa mhs = new Mahasiswa("Kevin", 20);

        tampilkanData(mhs);
    }

    public static void tampilkanData(Mahasiswa data) {

        System.out.println("Nama: " + data.nama);
        System.out.println("Umur: " + data.umur);
    }
}
