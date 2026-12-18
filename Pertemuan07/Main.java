--A Typical Calling Sequence--
main()
  |
  v
prosesGaji(k)
  |
  +--> hitungPersenTunjangan()
  |
  +--> hitungTunjangan()
  |
  +--> hitungTarifLembur()
  |
  +--> hitungLembur()
  |
  +--> hitungBonus()
  |
  +--> hitungPersenPajak()
  |
  +--> bulatkan()
  |
  v
tampilkanSlip()
  |
  v
Kembali ke main()


B. --Call Frames – Simple Variables--

static double prosesGaji(Karyawan k) {

    double gajiPokok = k.getGajiPokok();
    char golongan = k.getGolongan();
    int jamLembur = k.getJamLembur();

    double persenTunjangan = hitungPersenTunjangan(golongan);
    double tunjangan = hitungTunjangan(gajiPokok, persenTunjangan);

    // Proses perhitungan gaji lainnya
}

C. --Call Frames – Reference Variables--

static double prosesGaji(Karyawan k) {
    double bonus = k.hitungBonus();

    // Proses perhitungan gaji
}