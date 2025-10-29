import java.util.ArrayList;
import java.util.Scanner;

public class RentalSystem {
    private ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
    private ArrayList<TransaksiSewa> daftarTransaksi = new ArrayList<>();

    public void tambahKendaraan(Scanner input) {
        System.out.print("Masukkan ID kendaraan: ");
        String id = input.nextLine();
        System.out.print("Masukkan nama kendaraan: ");
        String nama = input.nextLine();
        System.out.print("Masukkan tarif sewa per hari: ");
        double tarif = input.nextDouble();
        input.nextLine();
        daftarKendaraan.add(new Mobil(id, nama, tarif, 4));
        System.out.println("Kendaraan berhasil ditambahkan!");
    }

    public void tampilkanKendaraan() {
        for (Kendaraan k : daftarKendaraan) {
            k.tampilkanInfo();
        }
    }

    public void sewaKendaraan(Scanner input) throws InputException {
        System.out.print("Masukkan ID kendaraan: ");
        String id = input.nextLine();
        Kendaraan k = cariKendaraan(id);
        if (k == null || k.isDisewa()) {
            System.out.println("Kendaraan tidak tersedia!");
            return;
        }

        System.out.print("Masukkan nama pelanggan: ");
        String nama = input.nextLine();
        Pelanggan p = new Pelanggan("P1", nama, "0812xxxx");
        System.out.print("Durasi sewa (hari): ");
        int durasi = input.nextInt();
        if (durasi <= 0) throw new InputException("Durasi tidak boleh 0!");

        TarifSewa tarif = new TarifSewa(durasi, k.getTarifSewa());
        Tanggal tanggal = new Tanggal(29, 10, 2025);
        TransaksiSewa t = new TransaksiSewa("T1", p, k, tarif, tanggal);
        daftarTransaksi.add(t);
        k.setDisewa(true);
        System.out.println("Sewa berhasil!");
    }

    public void kembalikanKendaraan(Scanner input) {
        System.out.print("Masukkan ID kendaraan: ");
        String id = input.nextLine();
        Kendaraan k = cariKendaraan(id);
        if (k != null && k.isDisewa()) {
            k.setDisewa(false);
            System.out.println("Kendaraan berhasil dikembalikan.");
        } else {
            System.out.println("Kendaraan tidak ditemukan atau belum disewa.");
        }
    }

    private Kendaraan cariKendaraan(String id) {
        for (Kendaraan k : daftarKendaraan) {
            if (k.getId().equals(id)) return k;
        }
        return null;
    }

    public void tambahDataAwal(Kendaraan k) {
        daftarKendaraan.add(k);
    }
}
