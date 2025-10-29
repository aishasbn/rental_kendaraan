import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RentalSystem system = new RentalSystem();
        DataSeeder.seedData(system); 
        Menu menu = new Menu();

        int pilihan = 0;
        do {
            menu.tampilkanMenuUtama();
            try {
                System.out.print("Pilih menu: ");
                pilihan = input.nextInt();
                input.nextLine();

                switch (pilihan) {
                    case 1:
                        system.tambahKendaraan(input);
                        break;
                    case 2:
                        system.tampilkanKendaraan();
                        break;
                    case 3:
                        system.sewaKendaraan(input);
                        break;
                    case 4:
                        system.kembalikanKendaraan(input);
                        break;
                    case 5:
                        System.out.println("Terima kasih, program selesai.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } catch (Exception e) {
                System.out.println("Input tidak valid. Coba lagi!");
                input.nextLine();
            }
        } while (pilihan != 5);

        input.close();
    }
}