public class Pelanggan {
    private String id;
    private String nama;
    private String noHP;

    public Pelanggan(String id, String nama, String noHP) {
        this.id = id;
        this.nama = nama;
        this.noHP = noHP;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }
}