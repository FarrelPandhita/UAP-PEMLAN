import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        GoDriveRentalSystem system = new GoDriveRentalSystem();

        int pilihan;

        do {

            System.out.println("\n====== MENU GO DRIVE RENTAL SYSTEM ======");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
                    String jenis = input.nextLine();

                    System.out.print("Masukkan kode kendaraan: ");
                    String kode = input.nextLine();

                    System.out.print("Masukkan nama kendaraan: ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan harga sewa per hari: ");
                    double harga = input.nextDouble();
                    input.nextLine();

                    if (jenis.equalsIgnoreCase("mobil")) {

                        System.out.print("Masukkan jumlah kursi: ");
                        int kursi = input.nextInt();
                        input.nextLine();

                        system.tambahKendaraan(
                                new Mobil(kode, nama, harga, kursi)
                        );

                    } else if (jenis.equalsIgnoreCase("motor")) {

                        System.out.print("Masukkan jenis transmisi: ");
                        String transmisi = input.nextLine();

                        system.tambahKendaraan(
                                new Motor(kode, nama, harga, transmisi)
                        );

                    } else {
                        System.out.println("[ERROR] Jenis kendaraan tidak valid.");
                    }

                    break;

                case 2:

                    system.tampilkanDaftarArmada();
                    break;

                case 3:

                    try {

                        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
                        String kodeSewa = input.nextLine();

                        System.out.print("Masukkan durasi sewa (hari): ");
                        int lama = input.nextInt();
                        input.nextLine();

                        System.out.print("Apakah Anda Member VIP? (y/n): ");
                        boolean vip = input.nextLine().equalsIgnoreCase("y");

                        system.sewaKendaraan(kodeSewa, lama, vip);

                    } catch (KendaraanTidakTersediaException e) {

                        System.out.println("[EXCEPTION] " + e.getMessage());
                    }

                    break;

                case 4:

                    System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
                    String kodeKembali = input.nextLine();

                    system.kembalikanKendaraan(kodeKembali);

                    break;

                case 5:

                    System.out.println("Terima kasih telah menggunakan GoDrive Rental System.");
                    break;

                default:

                    System.out.println("[ERROR] Menu tidak valid.");
            }

        } while (pilihan != 5);

        input.close();
    }
}