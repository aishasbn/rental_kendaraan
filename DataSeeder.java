public class DataSeeder {
    public static void seedData(RentalSystem system) {
        system.tambahDataAwal(new Mobil("TA1", "Toyota Avanza", 300000, 7));
        system.tambahDataAwal(new Motor("V125", "Vario", 100000, 125));
        system.tambahDataAwal(new Bus("BP30", "Bus Pariwisata", 800000, 30));
    }
}