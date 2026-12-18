package Pertemuan07;

public class SimpleVariables {

    public static void main(String[] args) {

        int angka = 10;

        int hasil = kuadrat(angka);

        System.out.println("Angka: " + angka);
        System.out.println("Hasil kuadrat: " + hasil);
    }

    public static int kuadrat(int n) {

        int temp = n * n;

        return temp;
    }
}