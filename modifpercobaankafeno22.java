import java.util.Scanner;

public class modifpercobaankafeno22 {

    public static void menu(String namaPelanggan, boolean isMember, String kodePromo) {
        System.out.println("Halo " + namaPelanggan + ", selamat datang di resto kami!");

        if (isMember) {
            System.out.println("Anda adalah member kami, dapat diskon 10% untuk setiap pembelian!");
        }

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            System.out.println("Kode promo benar Anda mendapatkan diskon 50%.");
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            System.out.println("Kode promo benar Anda mendapatkan diskon 30%.");
        } else {
            System.out.println("Kode promo tidak benar.");
        }

       System.out.println("========== DAFTAR MENU KAFE ===========");
        System.out.println("1. Kopi Hitam            - Rp 15.000");
        System.out.println("2. Capuccino             - Rp 20.000");
        System.out.println("3. Latte                 - Rp 22.000");
        System.out.println("4. Teh Tarik             - Rp 12.000");
        System.out.println("5. Roti Bakar            - Rp 10.000");
        System.out.println("6. Mie Goreng            - Rp 18.000");
        System.out.println("=======================================");
        System.out.println("Pilih menu yang ada di atas");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        menu("Budi", true, "DISKON30");
    }
}
