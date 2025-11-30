import java.util.Scanner;

public class modiftugas{

    String[] menu;
    int[][] penjualan;
    int jumlahMenu;
    int jumlahHari;

    
    public void inputData() {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah menu: ");
        jumlahMenu = input.nextInt();

        System.out.print("Masukkan jumlah hari penjualan: ");
        jumlahHari = input.nextInt();

        menu = new String[jumlahMenu];
        penjualan = new int[jumlahMenu][jumlahHari];

        System.out.println("\n=== Input Nama Menu ===");
        for (int i = 0; i < jumlahMenu; i++) {
            System.out.print("Nama menu ke-" + (i + 1) + ": ");
            menu[i] = input.next();
        }
        System.out.println("\n=== Input Data Penjualan ===");
        for (int i = 0; i < jumlahMenu; i++) {
            System.out.println("Menu: " + menu[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("  Hari ke-" + (j + 1) + ": ");
                penjualan[i][j] = input.nextInt();
            }
        }
    }


    public void tampilData() {
        System.out.println("\n=== DATA PENJUALAN ===");
        for (int i = 0; i < jumlahMenu; i++) {
            System.out.print(menu[i] + " : ");
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print(penjualan[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int totalMenu(int indexMenu) {
        int total = 0;
        for (int j = 0; j < jumlahHari; j++) {
            total += penjualan[indexMenu][j];
        }
        return total;
    }

    public void tampilTotalMenu() {
        System.out.println("\n=== TOTAL PENJUALAN PER MENU ===");
        for (int i = 0; i < jumlahMenu; i++) {
            System.out.println(menu[i] + " : " + totalMenu(i));
        }
    }

    public void menuTertinggi() {
        int max = totalMenu(0);
        int index = 0;

        for (int i = 1; i < jumlahMenu; i++) {
            int total = totalMenu(i);
            if (total > max) {
                max = total;
                index = i;
            }
        }

        System.out.println("\n=== MENU PENJUALAN TERTINGGI ===");
        System.out.println(menu[index] + " dengan total: " + max);
    }

    public double rataMenu(int indexMenu) {
        return (double) totalMenu(indexMenu) / jumlahHari;
    }

    public void tampilRataMenu() {
        System.out.println("\n=== RATA-RATA PENJUALAN PER MENU ===");
        for (int i = 0; i < jumlahMenu; i++) {
            System.out.println(menu[i] + " : " + rataMenu(i));
        }
    }
    public double rataHari(int hariKe) {
        int total = 0;
        for (int i = 0; i < jumlahMenu; i++) {
            total += penjualan[i][hariKe];
        }
        return (double) total / jumlahMenu;
    }

    public void tampilRataHari() {
        System.out.println("\n=== RATA-RATA PENJUALAN PER HARI ===");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.println("Hari ke-" + (j+1) + ": " + rataHari(j));
        }
    }

   
    public static void main(String[] args) {

        modiftugas cafe = new modiftugas();

        cafe.inputData();          // input semua data
        cafe.tampilData();         // tampilkan tabel
        cafe.tampilTotalMenu();    // total per menu
        cafe.menuTertinggi();      // menu tertinggi
        cafe.tampilRataMenu();     // rata-rata menu
        cafe.tampilRataHari();     // rata-rata hari
    }
}
