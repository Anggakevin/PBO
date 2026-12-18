package Pertemuan07;

public class TypicalCallingSequence {

    public static void main(String[] args) {
        System.out.println("Method main dimulai");

        methodM2();

        System.out.println("Method main selesai");
    }

    public static void methodM2() {
        System.out.println("Method M2 dimulai");

        methodM3();
        methodM4();

        System.out.println("Method M2 selesai");
    }

    public static void methodM3() {
        System.out.println("Method M3 dijalankan");
    }

    public static void methodM4() {
        System.out.println("Method M4 dijalankan");
    }
}