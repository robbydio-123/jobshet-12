 public class RekapPenjualanCafe22 {
    int[][] penjualan = {
        {20, 20, 25, 20, 10, 60, 10}, // Kopi
        {30, 80, 40, 10, 15, 20, 25}, // Teh
        {5, 9, 20, 25, 10, 5, 45}, // Es Kelapa Muda
        {50, 8, 17, 18, 10, 30, 6}, // Roti Bakar
        {15, 10, 16, 15, 10, 10, 55}  // Gorengan
    };

    String[] menu = {"Kopi", "Teh", "Es Kelapa Muda", "Roti Bakar", "Gorengan"};
    int jumlahMenu = 5;
    int jumlahHari = 7;

    public void tampilData() {
        System.out.println("=== DATA PENJUALAN 5 MENU SELAMA 7 HARI ===");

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

        System.out.println("\n=== MENU DENGAN PENJUALAN TERTINGGI ===");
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

        RekapPenjualanCafe22 cafe = new RekapPenjualanCafe22();

        cafe.tampilData();
        cafe.tampilTotalMenu();
        cafe.menuTertinggi();
        cafe.tampilRataMenu();
        cafe.tampilRataHari();
    }
}
 
