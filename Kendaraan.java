public abstract class Kendaraan {
    protected String id;
    protected  String nama;
    protected double tarifSewa;
    protected boolean disewa;

    public Kendaraan(String id, String nama, double tarifSewa) {
        this.id = id;
        this.nama = nama;
        this.tarifSewa = tarifSewa;
        this.disewa = false;
    }

    public abstract void tampilkanInfo();

    public boolean isDisewa() {
        return disewa;
    }

    public void setDisewa(boolean disewa) {
        this.disewa = disewa;
    }    

    public String getId() {
        return id;
    }

    public double getTarifSewa() {
        return tarifSewa;
    }
}