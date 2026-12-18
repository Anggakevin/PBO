# PBO – Pertemuan 11: Exception Handling

## Pendahuluan
Pada praktikum pertemuan 11 ini, materi yang dipelajari adalah *Exception Handling* pada Java. Exception Handling merupakan mekanisme untuk menangani kesalahan yang terjadi saat program dijalankan agar program dapat memberikan pesan kesalahan dan tetap berjalan sesuai alur yang ditentukan.

Beberapa konsep yang digunakan dalam praktikum ini adalah `try`, `catch`, `finally`, dan `throws`.

## Penjelasan Soal

### Soal 1 – Penanganan Array Index
Soal ini membahas penanganan kesalahan ketika program mengakses indeks array yang tidak tersedia. Kesalahan tersebut termasuk `ArrayIndexOutOfBoundsException`.

Program menggunakan blok `try` untuk menjalankan proses akses array. Jika terjadi kesalahan, blok `catch` akan menangkap exception tersebut dan menampilkan pesan. Sementara itu, blok `finally` tetap dijalankan meskipun terjadi kesalahan.

### Soal 2 – Identifikasi Jenis Exception

Pada soal ini, terdapat beberapa kondisi kesalahan pada program Java yang perlu diidentifikasi jenis exception-nya.

1. **ArithmeticException**  
   Terjadi ketika program melakukan operasi pembagian dengan angka nol.

2. **NullPointerException**  
   Terjadi ketika program memanggil method `length()` pada variabel yang bernilai `null`.

3. **NumberFormatException**  
   Terjadi ketika program mencoba mengubah teks `"sepuluh"` menjadi tipe data integer, padahal teks tersebut bukan angka yang valid.

4. **ArrayIndexOutOfBoundsException**  
   Terjadi ketika program mencoba mengakses indeks ke-5 pada array yang hanya memiliki indeks 0 sampai 1.

Dari soal ini, dapat dipahami bahwa setiap exception memiliki penyebab yang berbeda. Dengan mengenali jenis exception, programmer dapat menentukan penanganan kesalahan yang sesuai.

### Soal 3 – Penanganan Kesalahan Input
Soal ini membahas cara menangani input yang tidak sesuai dengan tipe data yang dibutuhkan program.

Exception `InputMismatchException` digunakan untuk menangani kesalahan ketika pengguna memasukkan data dengan tipe yang tidak sesuai. Program akan menampilkan pesan kesalahan, kemudian membaca ulang input agar pengguna dapat memasukkan data yang benar.

### Soal 4 – Penggunaan Throws
Soal ini menjelaskan penggunaan `throws` untuk menyatakan bahwa sebuah method dapat menghasilkan exception yang perlu ditangani oleh pemanggilnya.

Pada program ini, proses penarikan saldo memiliki beberapa kondisi, seperti jumlah penarikan yang tidak valid atau saldo yang tidak mencukupi. Jika kondisi tersebut terjadi, exception akan dilempar dan ditangani menggunakan blok `catch` pada method utama.

### Soal 5 – Multiple Catch dan Finally
Soal ini membahas penanganan lebih dari satu jenis exception dalam satu program.

Program menangani `InputMismatchException` ketika pengguna memasukkan data yang bukan angka, serta `ArithmeticException` ketika terjadi pembagian dengan nol. Program juga menggunakan perulangan agar pengguna dapat mencoba memasukkan data kembali setelah terjadi kesalahan.

Blok `finally` digunakan untuk menampilkan pesan bahwa proses pengecekan telah selesai. Blok ini tetap dijalankan baik ketika proses berhasil maupun ketika terjadi exception.

## Kesimpulan
Berdasarkan praktikum ini, dapat disimpulkan bahwa Exception Handling sangat berguna untuk mengantisipasi kesalahan saat program dijalankan. Penggunaan `try` dan `catch` membantu menangani kesalahan, `finally` memastikan proses tertentu tetap dijalankan, sedangkan `throws` digunakan untuk meneruskan penanganan exception kepada pemanggil method.

Dengan memahami konsep tersebut, program Java dapat dibuat lebih terstruktur dan mampu menangani berbagai kondisi kesalahan dengan lebih baik.