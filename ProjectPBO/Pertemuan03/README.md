
# Pertemuan 3 — Control Statement

## Deskripsi
Pertemuan ketiga membahas penggunaan Control Statement dalam Java untuk mengatur alur eksekusi program berdasarkan kondisi tertentu.

Materi diterapkan pada proyek Sistem Penghitung Gaji Karyawan.

## Materi Praktikum
1. If Statement (satu kondisi).
2. If Else Statement (dua kondisi).
3. If Else dengan tiga kondisi.
4. Switch Statement.
5. Penggunaan break.
6. Penerapan Control Statement pada program proyek.

## Deskripsi Program
Program menghitung total gaji karyawan berdasarkan gaji pokok, tunjangan, dan upah lembur.

Pada pertemuan ini, program dikembangkan dengan pemeriksaan jumlah jam lembur menggunakan Control Statement.

## Kondisi Program
- Jika jam lembur kurang dari 0, input dianggap tidak valid.
- Jika jam lembur sama dengan 0, upah lembur bernilai 0.
- Jika jam lembur lebih dari 0, upah lembur dihitung berdasarkan tarif per jam.

## Rumus Perhitungan
Upah Lembur = Jam Lembur × Tarif Lembur

Total Gaji = Gaji Pokok + Tunjangan + Upah Lembur

Tarif lembur yang digunakan adalah Rp20.000 per jam.

## Materi yang Diterapkan

| Materi | Implementasi |
|---|---|
| If | Memeriksa input jam lembur |
| If Else If | Memeriksa beberapa kondisi |
| Else | Menjalankan perhitungan lembur |
| Operator Perbandingan | < dan == |

## File Program
- `Main.java` — program utama penghitung gaji karyawan.

## Cara Menjalankan

Compile:
```bash
javac Main.java
```

Jalankan:
```bash
java Main
```

## Bahasa Pemrograman
Java
