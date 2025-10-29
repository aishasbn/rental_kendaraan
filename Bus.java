public class Bus extends Kendaraan { 
    private int kapasitasPenumpang;

    public Bus(String id, String nama, double tarifSewa, int kapasitasPenumpang) {
        super(id, nama, tarifSewa);
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Bus ID: " + id);
        System.out.println("Nama: " + nama);
        System.out.println("Tarif Sewa: " + tarifSewa);
        System.out.println("Kapasitas Penumpang: " + kapasitasPenumpang);
        System.out.println("Status: " + (disewa ? "Disewa" : "Tersedia"));
    }
}