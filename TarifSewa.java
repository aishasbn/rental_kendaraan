public class TarifSewa { 
    private int durasi;
    private double tarifHarian;

    public TarifSewa(int durasi, double tarifHarian) {
        this.durasi = durasi;
        this.tarifHarian = tarifHarian;
    }

    public double getTotalBiaya() {
        return durasi * tarifHarian;
    }
}