public class Mobil extends Kendaraan {

    private int jumlahKursi;

    public Mobil(String kodeKendaraan,
                 String namaKendaraan,
                 double hargaSewaPerHari,
                 int jumlahKursi) {

        super(kodeKendaraan, namaKendaraan, hargaSewaPerHari);
        this.jumlahKursi = jumlahKursi;
    }

    @Override
    public double hitungBiayaSewa(int lamaSewa) {

        double total =
                lamaSewa * getHargaSewaPerHari();

        // tambahan biaya kursi > 5
        if (jumlahKursi > 5) {
            total += 50000;
        }

        return total;
    }

    @Override
    public void displayInfo() {

        String status =
                isTersedia() ? "Tersedia" : "Tidak Tersedia";

        System.out.printf(
                "[MOBIL] Kode: %s | Nama: %s | Kursi: %d | Tarif: Rp%,.0f/hari | Status: %s%n",
                getKodeKendaraan(),
                getNamaKendaraan(),
                jumlahKursi,
                getHargaSewaPerHari(),
                status
        );
    }

    public int getJumlahKursi() {
        return jumlahKursi;
    }
}