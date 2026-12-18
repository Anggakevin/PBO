
# Pertemuan 5 — Encapsulation with Class

## Deskripsi
Pertemuan kelima membahas konsep Encapsulation atau enkapsulasi dalam pemrograman berorientasi objek menggunakan Java.

Materi ini diterapkan pada proyek Sistem Penghitung Gaji Karyawan dengan membungkus atribut dan method ke dalam class serta membatasi akses terhadap data.

## Materi Praktikum
1. Konsep Encapsulation.
2. Private access modifier.
3. Protected access modifier.
4. Public access modifier.
5. Getter Method.
6. Setter Method.
7. Validasi data menggunakan Setter.

## Implementasi pada Proyek
Enkapsulasi diterapkan pada class Karyawan dengan menggunakan beberapa access modifier.

### 1. Private
Digunakan untuk melindungi atribut:
- id
- nama
- golongan
- tetap
- gajiPokok
- jamLembur

### 2. Protected
Digunakan pada atribut departemen agar dapat diakses oleh class turunan.

### 3. Public
Digunakan pada constructor, getter, dan setter agar dapat diakses dari bagian program lainnya.

### 4. Getter
Digunakan untuk mengambil nilai atribut private.

### 5. Setter
Digunakan untuk memperbarui nilai atribut private sekaligus melakukan validasi data.

## File Program
- `GajiKaryawan.java` — program utama dan class pendukung sistem penghitung gaji karyawan.

## Bahasa Pemrograman
Java
