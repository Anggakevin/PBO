// P11: validasi menggunakan throw
    static void validasiData(
            double gajiPokok,
            int jamLembur,
            int pilihan) {

        if (gajiPokok <= 0) {
            throw new IllegalArgumentException(
                "Gaji pokok harus lebih dari 0."
            );
        }

        if (jamLembur < 0) {
            throw new IllegalArgumentException(
                "Jam lembur tidak boleh negatif."
            );
        }

        if (pilihan < 1 || pilihan > 3) {
            throw new IllegalArgumentException(
                "Pilihan jenis karyawan harus 1, 2, atau 3."
            );
        }
    }

     // P11: input dibaca melalui method try-catch
            int id = bacaInt(
                input, "ID karyawan                 : "
            );

             // P11: validasi menggunakan throw
            validasiData(gajiPokok, jamLembur, pilihan);

            } catch (IllegalArgumentException e) {

            // P11: menangani kesalahan validasi
            System.out.println("\nTerjadi kesalahan: " + e.getMessage());

        } catch (Exception e) {

            // P11: menangani exception lainnya
            System.out.println(
                "\nTerjadi exception: " + e.getMessage()
            );

        } finally {

            // P11: finally tetap dijalankan
            System.out.println("\nProses input selesai.");
            input.close();
        }
    }
}
