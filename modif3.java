import java.util.Scanner;

public class modif3 {

    public static void Menu() {
        System.out.println("========== DAFTAR MENU KAFE ===========");
        System.out.println("1. Kopi Hitam            - Rp 15.000");
        System.out.println("2. Capuccino             - Rp 20.000");
        System.out.println("3. Latte                 - Rp 22.000");
        System.out.println("4. Teh Tarik             - Rp 12.000");
        System.out.println("5. Roti Bakar            - Rp 10.000");
        System.out.println("6. Mie Goreng            - Rp 18.000");
        System.out.println("=======================================");
    }


    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Menu();

        int totalSemua = 0;
        String pilihanLagi;

       
        do {
            System.out.print("Masukkan nomor menu yang ingin anda pesan: ");
            int pilihanMenu = sc.nextInt();

            System.out.print("Masukkan banyak item yang ingin anda pesan: ");
            int banyakItem = sc.nextInt();

            int totalHarga = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
            totalSemua += totalHarga;

            System.out.println("Subtotal pesanan ini: Rp " + totalHarga);

            System.out.print("Apakah ingin pesan menu lain? (y/n): ");
            pilihanLagi = sc.next();   // ← perbaikan utama

        } while (pilihanLagi.equalsIgnoreCase("y"));

        System.out.print("Masukkan kode promo (jika ada): ");
        String kodePromo = sc.next();

        int diskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            diskon = totalSemua * 50 / 100;
            System.out.println("Anda mendapat diskon 50%: Rp " + diskon);
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            diskon = totalSemua * 30 / 100;
            System.out.println("Anda mendapat diskon 30%: Rp " + diskon);
        } else {
            System.out.println("Kode promo benar. jadi tidak ada diskon.");
        }

        int totalAkhir = totalSemua - diskon;

        System.out.println("===========================");
        System.out.println("Total sebelum diskon : Rp " + totalSemua);
        System.out.println("Total setelah diskon : Rp " + totalAkhir);
        System.out.println("===========================");

        sc.close();
    }
}
