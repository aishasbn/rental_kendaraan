public class Motor extends Kendaraan {
    private int kapasitasMesin;

    public Motor(String id, String nama, double tarifSewa, int kapasitasMesin) {
        super(id, nama, tarifSewa);
        this.kapasitasMesin = kapasitasMesin;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Motor ID: " + id);
        System.out.println("Nama: " + nama);
        System.out.println("Tarif Sewa: " + tarifSewa);
        System.out.println("Kapasitas Mesin: " + kapasitasMesin + " cc");
        System.out.println("Status: " + (disewa ? "Disewa" : "Tersedia"));
    }
}