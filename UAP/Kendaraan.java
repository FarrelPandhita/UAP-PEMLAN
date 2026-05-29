public abstract class Kendaraan {

    private String kodeKendaraan;
    private String namaKendaraan;
    private double hargaSewaPerHari;
    private boolean tersedia;

    public Kendaraan(String kodeKendaraan, String namaKendaraan,
                     double hargaSewaPerHari) {
        this.kodeKendaraan = kodeKendaraan;
        this.namaKendaraan = namaKendaraan;
        this.hargaSewaPerHari = hargaSewaPerHari;
        this.tersedia = true;
    }

    // ABSTRACT METHOD
    public abstract double hitungBiayaSewa(int lamaSewa);

    // METHOD UMUM
    public void sewa() {
        tersedia = false;
    }

    public void kembalikan() {
        tersedia = true;
    }

    public abstract void displayInfo();

    // GETTER & SETTER
    public String getKodeKendaraan() {
        return kodeKendaraan;
    }

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public double getHargaSewaPerHari() {
        return hargaSewaPerHari;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}