import java.util.Scanner;

public class Kafeno22 {

    public static void menu() {
        System.out.println("=======MENU RESTO========");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Capuccino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("=================================");
        System.out.println("Pilih menu yang ada di atas");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        menu();
    }
}
