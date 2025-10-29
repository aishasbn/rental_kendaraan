public class TransaksiSewa implements HitungBiaya {
    private String idTransaksi;
    private Pelanggan pelanggan;
    private Kendaraan kendaraan;
    private TarifSewa tarif;
    private Tanggal tanggalSewa;
    private boolean aktif;

    public TransaksiSewa(String idTransaksi, Pelanggan pelanggan, Kendaraan kendaraan, TarifSewa tarif, Tanggal tanggalSewa) {
        this.idTransaksi = idTransaksi;
        this.pelanggan = pelanggan;
        this.kendaraan = kendaraan;
        this.tarif = tarif;
        this.tanggalSewa = tanggalSewa;
        this.aktif = true;
    }

    @Override
    public double hitungTotalBiaya(int durasi, double tarif) {
        return durasi * tarif;
    }

    public void tampilkaTransaksi() {
        System.out.println("ID Transaksi: " + idTransaksi);
        System.out.println("Pelanggan: " + pelanggan.getNama());
        System.out.println("Kendaraan: " + kendaraan.getId());
        System.out.println("Total Biaya: " + tarif.getTotalBiaya());
    }

    public Kendaraan getKendaraan() {
        return kendaraan;
    }

    public void setAktif(boolean aktif) {
        this.aktif = aktif;
    }

}