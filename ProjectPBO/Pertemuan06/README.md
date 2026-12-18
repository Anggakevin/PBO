# Pertemuan 6 — Encapsulation with Class

## Deskripsi
Pada pertemuan ini, proyek Sistem Penghitung Gaji Karyawan
menerapkan konsep Encapsulation dalam Pemrograman Berorientasi Objek.

Encapsulation digunakan untuk melindungi data atau atribut
di dalam sebuah class agar tidak dapat diakses secara langsung
dari luar class.

## Penerapan pada Proyek

Konsep encapsulation diterapkan pada class Karyawan.

### 1. Private Attribute
Atribut seperti id, nama, golongan, status karyawan,
gaji pokok, dan jam lembur menggunakan access modifier private.

### 2. Protected Attribute
Atribut departemen menggunakan access modifier protected
agar dapat diakses oleh class turunan.

### 3. Getter Method
Getter digunakan untuk mengambil nilai atribut private,
contohnya getNama(), getGajiPokok(), dan getGolongan().

### 4. Setter Method
Setter digunakan untuk mengubah nilai atribut private,
contohnya setNama(), setGajiPokok(), dan setJamLembur().

Setter juga menerapkan validasi agar nilai yang dimasukkan
sesuai dengan ketentuan program.

## Tujuan
- Memahami konsep Encapsulation.
- Memahami penggunaan access modifier private dan protected.
- Memahami penggunaan getter dan setter.
- Melindungi data pada class Karyawan.

## File Program
- GajiKaryawan.java

## Kesimpulan
Proyek Sistem Penghitung Gaji Karyawan telah menerapkan
konsep Encapsulation dengan menggunakan private attribute,
protected attribute, getter, dan setter.