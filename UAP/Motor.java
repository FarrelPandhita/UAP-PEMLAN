public class Motor extends Kendaraan {

    private String jenisTransmisi;

    public Motor(String kodeKendaraan,
                 String namaKendaraan,
                 double hargaSewaPerHari,
                 String jenisTransmisi) {

        super(kodeKendaraan,
                namaKendaraan,
                hargaSewaPerHari);

        this.jenisTransmisi = jenisTransmisi;
    }

    @Override
    public double hitungBiayaSewa(int lamaSewa) {

        double total =
                lamaSewa * getHargaSewaPerHari();

        // tambahan asuransi motor matik
        if (jenisTransmisi.equalsIgnoreCase("matik")) {
            total += (10000 * lamaSewa);
        }

        return total;
    }

    @Override
    public void displayInfo() {

        String status =
                isTersedia() ? "Tersedia" : "Tidak Tersedia";

        System.out.printf(
                "[MOTOR] Kode: %s | Nama: %s | Transmisi: %s | Tarif: Rp%,.0f/hari | Status: %s%n",
                getKodeKendaraan(),
                getNamaKendaraan(),
                jenisTransmisi,
                getHargaSewaPerHari(),
                status
        );
    }

    public String getJenisTransmisi() {
        return jenisTransmisi;
    }
}