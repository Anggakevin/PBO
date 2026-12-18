# PERTEMUAN 12 – PEMROGRAMAN BERORIENTASI OBJEK (PBO)

## SOAL 1 – PROGRAM SUARA HEWAN

Program suara hewan merupakan program Java yang menerapkan konsep Object-Oriented Programming (OOP). Program ini dibuat untuk menampilkan suara berdasarkan jenis hewan yang dipilih oleh pengguna.

### Class yang Digunakan
- **Hewan.java:** Berfungsi sebagai superclass atau class induk yang memiliki method `getNama()` dan `suara()`.
- **Kucing.java:** Merupakan subclass dari Hewan yang menampilkan suara "Meong meong".
- **Anjing.java:** Merupakan subclass dari Hewan yang menampilkan suara "Guk guk".
- **Main.java:** Berfungsi untuk menjalankan program, menerima pilihan pengguna, dan menampilkan suara hewan.

### Konsep yang Diterapkan
1. **Inheritance:** Class Kucing dan Anjing mewarisi atribut dan method dari class Hewan.
2. **Overriding:** Method `suara()` diubah pada setiap subclass sesuai dengan suara masing-masing hewan.
3. **Polymorphism:** Menggunakan referensi bertipe Hewan untuk memanggil objek Kucing dan Anjing.
4. **Exception Handling:** Menggunakan try-catch untuk menangani kesalahan ketika pengguna memasukkan input yang bukan angka.

---

## SOAL 2 – PROGRAM BIAYA PARKIR KENDARAAN

Program biaya parkir kendaraan merupakan program Java yang digunakan untuk menghitung biaya parkir berdasarkan jenis kendaraan dan lama waktu parkir dalam satuan jam.

### Tarif Parkir
- Motor: Rp2.000 per jam.
- Mobil: Rp5.000 per jam.
- Bus: Rp10.000 per jam.

### Class yang Digunakan
- **Kendaraan.java:** Berfungsi sebagai superclass yang menjadi dasar bagi seluruh jenis kendaraan.
- **Motor.java:** Subclass yang menghitung biaya parkir motor.
- **Mobil.java:** Subclass yang menghitung biaya parkir mobil.
- **Bus.java:** Subclass yang menghitung biaya parkir bus.
- **Main.java:** Berfungsi untuk menerima input pengguna, memproses perhitungan, dan menampilkan struk parkir.

### Konsep yang Diterapkan
1. **Inheritance:** Class Motor, Mobil, dan Bus mewarisi class Kendaraan.
2. **Overriding:** Setiap subclass memiliki implementasi method `hitungBiaya(int jam)` untuk menghitung biaya parkir.
3. **Polymorphism:** Menggunakan referensi bertipe Kendaraan untuk menjalankan perhitungan sesuai jenis kendaraan.
4. **Exception Handling:** Menggunakan try-catch untuk menangani kesalahan input.
5. **Throw:** Digunakan untuk menghasilkan exception ketika pilihan kendaraan tidak tersedia atau lama parkir tidak valid.
6. **While:** Digunakan untuk mengulang proses input apabila terjadi kesalahan.
7. **Finally:** Digunakan untuk menampilkan pesan bahwa proses pengecekan parkir telah selesai pada setiap percobaan.

### Rumus Perhitungan

**Total Biaya = Tarif Parkir × Lama Parkir**

Program akan menampilkan struk parkir yang berisi jenis kendaraan, tarif per jam, lama parkir, dan total biaya yang harus dibayar.

---

## KESIMPULAN

Melalui kedua program tersebut, konsep dasar Pemrograman Berorientasi Objek dapat diterapkan menggunakan bahasa Java. Soal pertama berfokus pada inheritance, overriding, polymorphism, dan exception handling sederhana. Sementara itu, soal kedua menerapkan konsep yang sama dengan tambahan penggunaan throw, while, serta finally untuk menangani kesalahan input dan mengulang proses hingga transaksi berhasil.