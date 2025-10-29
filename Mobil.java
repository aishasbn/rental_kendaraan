public class Mobil extends Kendaraan {
    private int jumlahKursi;

    public Mobil(String id, String nama, double tarifSewa, int jumlahKursi) {
        super(id, nama, tarifSewa);
        this.jumlahKursi = jumlahKursi;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Mobil ID: " + id);
        System.out.println("Nama: " + nama);
        System.out.println("Tarif Sewa: " + tarifSewa);
        System.out.println("Jumlah Kursi: " + jumlahKursi);
        System.out.println("Status: " + (disewa ? "Disewa" : "Tersedia"));
    }
}