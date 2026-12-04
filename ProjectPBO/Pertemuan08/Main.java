package Pertemuan08;

Karyawan k;

switch (pilihan) {
    case 1:
        k = new KaryawanTetap(
            id, nama, golongan, gajiPokok, jamLembur, tahun
        );
        break;

    case 2:
        k = new KaryawanKontrak(
            id, nama, golongan, gajiPokok, jamLembur, bulan
        );
        break;

    case 3:
        k = new Manajer(
            id, nama, golongan, gajiPokok,
            jamLembur, tahun, bawahan
        );
        break;

    default:
        System.out.println("Pilihan tidak valid.");
        return;
}