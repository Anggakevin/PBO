# PERTEMUAN 11 – EXCEPTION HANDLING
## Proyek: Sistem Penghitung Gaji Karyawan

### 1. Deskripsi
Pada pertemuan 11, materi yang dipelajari adalah Exception Handling.
Exception Handling digunakan untuk menangani kesalahan yang terjadi ketika
program dijalankan agar program dapat memberikan penanganan yang sesuai.

Pada proyek Sistem Penghitung Gaji Karyawan, Exception Handling diterapkan
untuk menangani kesalahan input dan validasi data karyawan.

### 2. Materi yang Diterapkan

- **Try-Catch**  
  Digunakan untuk menangani kesalahan ketika pengguna memasukkan data yang
  tidak sesuai dengan tipe data yang dibutuhkan.

- **NumberFormatException**  
  Digunakan untuk menangani input angka yang tidak dapat dikonversi menjadi
  tipe data numerik.

- **Multi-Catch**  
  Digunakan untuk menangani lebih dari satu jenis exception dalam satu blok
  `catch`.

- **Throw**  
  Digunakan untuk melempar exception ketika data yang dimasukkan tidak
  memenuhi ketentuan.

- **Finally**  
  Digunakan untuk menjalankan bagian kode yang tetap perlu dieksekusi,
  termasuk ketika terjadi exception.

### 3. Penerapan pada Program

Exception Handling diterapkan pada proses input dan pengolahan data gaji
karyawan, seperti:

1. Menangani input gaji pokok yang bukan angka.
2. Menangani input jam lembur yang tidak sesuai.
3. Memvalidasi data sebelum proses perhitungan gaji.
4. Menampilkan pesan kesalahan ketika input tidak valid.
5. Menjalankan proses penutupan Scanner menggunakan `finally`.

### 4. Tujuan
- Mencegah program berhenti secara tiba-tiba akibat kesalahan input.
- Membantu pengguna mengetahui kesalahan yang terjadi.
- Memastikan data karyawan sesuai sebelum diproses.
- Membuat program lebih terstruktur dalam menangani kesalahan.

### 5. Kesimpulan
Dengan menerapkan Exception Handling, Sistem Penghitung Gaji Karyawan dapat
menangani kesalahan input dan validasi data dengan lebih baik. Materi ini
membantu meningkatkan keandalan program sehingga proses penghitungan gaji
dapat berjalan dengan lebih terkontrol.
