package Pertemuan08;

// Multilevel, Multiple melalui interface, dan Hybrid Inheritance
class Manajer extends KaryawanTetap implements Approver {

    private int jumlahBawahan;

    public Manajer(int id, String nama, char golongan,
                   double gajiPokok, int jamLembur,
                   int masaKerja, int jumlahBawahan) {

        super(id, nama, golongan, gajiPokok, jamLembur, masaKerja);
        this.jumlahBawahan = jumlahBawahan;
    }

    @Override
    public double hitungBonus() {
        return super.hitungBonus() + (jumlahBawahan * 200000);
    }

    @Override
    public String getJenis() {
        return "Manajer " + departemen;
    }

    @Override
    public String getInfoKhusus() {
        return super.getInfoKhusus()
                + ", " + jumlahBawahan + " bawahan";
    }

    @Override
    public boolean setujuiLembur(int jam) {
        return jam <= 40;
    }
}