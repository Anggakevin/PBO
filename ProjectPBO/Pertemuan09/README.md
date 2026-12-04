# Pertemuan 8 & 9 — Inheritance (Basic dan Details)

## Deskripsi
Pada pertemuan ini dipelajari konsep Inheritance atau pewarisan dalam Pemrograman Berorientasi Objek (OOP).

Inheritance merupakan fitur OOP yang memungkinkan sebuah class membuat class baru berdasarkan class yang sudah ada. Class yang mewariskan disebut Superclass, sedangkan class yang menerima pewarisan disebut Subclass.

## Penerapan pada Proyek
Judul proyek: **Sistem Penghitung Gaji Karyawan**

Inheritance diterapkan untuk membedakan jenis karyawan, yaitu karyawan tetap, karyawan kontrak, dan manajer.

Struktur class:

    Karyawan
    ├── KaryawanTetap
    │   └── Manajer
    └── KaryawanKontrak

## Jenis-Jenis Inheritance

### 1. Single Inheritance
KaryawanTetap mewarisi class Karyawan.

### 2. Hierarchical Inheritance
Class Karyawan menjadi superclass bagi KaryawanTetap dan KaryawanKontrak.

### 3. Multilevel Inheritance
Class Manajer mewarisi KaryawanTetap, sedangkan KaryawanTetap mewarisi Karyawan.

### 4. Multiple Inheritance
Java tidak mendukung pewarisan dari beberapa superclass sekaligus. Namun, konsep ini dapat diterapkan menggunakan interface.

Pada proyek ini, Manajer mengimplementasikan interface Approver.

### 5. Hybrid Inheritance
Merupakan gabungan dari dua atau lebih jenis inheritance.

Pada proyek ini, hybrid inheritance diterapkan melalui kombinasi hierarchical inheritance, multilevel inheritance, dan interface.

## Konsep yang Digunakan
- `extends` untuk mewarisi class.
- `implements` untuk menerapkan interface.
- `super()` untuk memanggil constructor superclass.
- `@Override` untuk menulis ulang method dari superclass.
- `super.method()` untuk memanggil method milik superclass.

## Kesimpulan
Inheritance diterapkan agar class turunan dapat menggunakan atribut dan method dari class induk. Dengan demikian, program Sistem Penghitung Gaji Karyawan menjadi lebih terstruktur dan mengurangi pengulangan kode.

## File Program
- `GajiKaryawan.java`

## Catatan Praktikum
Laporan praktikum dilengkapi dengan:
1. Screenshot source code.
2. Screenshot hasil output program.
3. Comment pada source code.
4. File laporan diberi nama dengan format NIM_Nama_Kelas.
5. Laporan dikonversi ke PDF dan dikumpulkan melalui Google Drive kelas.