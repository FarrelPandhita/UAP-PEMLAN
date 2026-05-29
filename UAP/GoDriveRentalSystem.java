import java.util.ArrayList;

public class GoDriveRentalSystem {

    private ArrayList<Kendaraan> daftarKendaraan;

    public GoDriveRentalSystem() {
        daftarKendaraan = new ArrayList<>();
        initDummyData();
    }

    // DATA AWAL
    private void initDummyData() {

        daftarKendaraan.add(
                new Mobil(
                        "MBL01", "Toyota Avanza", 350000, 7
                )
        );

        daftarKendaraan.add(
                new Mobil(
                        "MBL02", "Daihatsu Sigra", 300000, 7
                )
        );

        daftarKendaraan.add(
                new Mobil(
                        "MBL03", "Honda Brio", 280000, 5
                )
        );

        daftarKendaraan.add(
                new Motor(
                        "MTR01", "Honda Vario", 80000, "Matik"
                )
        );

        daftarKendaraan.add(
                new Motor(
                        "MTR02", "Yamaha NMAX", 100000, "Matik"
                )
        );

        daftarKendaraan.add(
                new Motor(
                        "MTR03", "Kawasaki KLX", 90000, "Manual"
                )
        );
    }

    // TAMBAH
    public void tambahKendaraan(
            Kendaraan kendaraan) {

        daftarKendaraan.add(kendaraan);

        System.out.println(
                "[INFO] Kendaraan berhasil ditambahkan: " + kendaraan.getNamaKendaraan() + " (" + kendaraan.getKodeKendaraan() + ")"
        );
    }

    // TAMPILKAN
    public void tampilkanDaftarArmada() {

        System.out.println(
                "\n==== DAFTAR ARMADA GODRIVE ====");

        if (daftarKendaraan.isEmpty()) {
            System.out.println(
                    "Belum ada kendaraan.");
            return;
        }

        int no = 1;

        for (Kendaraan kendaraan :
                daftarKendaraan) {

            System.out.print(no + ". ");
            kendaraan.displayInfo();

            no++;
        }
    }

    // CARI KENDARAAN
    public Kendaraan cariKendaraan(String kode) {

        for (Kendaraan kendaraan : daftarKendaraan) {

            if (kendaraan.getKodeKendaraan().equalsIgnoreCase(kode)) {

                return kendaraan;
            }
        }

        return null;
    }

    // SEWA
    public void sewaKendaraan(
            String kode,
            int lamaSewa,
            boolean memberVIP)
            throws KendaraanTidakTersediaException {

        Kendaraan kendaraan =
                cariKendaraan(kode);

        if (kendaraan == null ||
                !kendaraan.isTersedia()) {

            throw new
                    KendaraanTidakTersediaException("Kendaraan dengan kode " + kode+ " gagal disewa. "+ "Alasan: Kendaraan sedang disewa "+ "atau tidak ditemukan!"
            );
        }

        double totalBiaya =
                kendaraan.hitungBiayaSewa(lamaSewa);

        double diskon = 0;

        // DISKON VIP
        if (memberVIP) {
            diskon += totalBiaya * 0.10;
        }

        // BONUS DISKON > 7 HARI
        if (lamaSewa > 7) {
            diskon += totalBiaya * 0.05;
        }

        double totalAkhir =totalBiaya - diskon;

        kendaraan.sewa();

        // DETAIL TRANSAKSI
        System.out.println(
                "\n=== TRANSAKSI SEWA GODRIVE ===");

        System.out.println("Kendaraan Berhasil Disewa!");

        System.out.println("Unit           : "+ kendaraan.getNamaKendaraan()+ " ("+ kendaraan.getKodeKendaraan()+ ")");

        System.out.println("Lama Sewa      : "+ lamaSewa+ " hari");

        System.out.printf("Biaya Dasar    : Rp%,.0f%n",totalBiaya);

        if (memberVIP) {
            System.out.printf("Diskon VIP (10%%): -Rp%,.0f%n",totalBiaya * 0.10);
        }

        if (lamaSewa > 7) {
            System.out.printf("Diskon >7 Hari (5%%): -Rp%,.0f%n", totalBiaya * 0.05 );
        }

        System.out.println("--------------------------------");

        System.out.printf("TOTAL BIAYA AKHIR: Rp%,.0f%n",totalAkhir
        );
    }

    // KEMBALIKAN
    public void kembalikanKendaraan(String kode) {

        Kendaraan kendaraan =cariKendaraan(kode);

        if (kendaraan == null) {

            System.out.println( "[ERROR] Kendaraan tidak ditemukan.");

            return;
        }

        kendaraan.kembalikan();

        System.out.println("[INFO] Kendaraan " + kendaraan.getNamaKendaraan()+ " ("+ kendaraan.getKodeKendaraan()+ ") berhasil dikembalikan."
        );
    }
}