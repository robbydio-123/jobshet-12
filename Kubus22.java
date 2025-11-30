import java.util.Scanner;

public class Kubus22 {

    public double hitungVolume(double sisi) {
        return sisi * sisi * sisi;
    }

    public double hitungLuasPermukaan(double sisi) {
        return 6 * sisi * sisi;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi kubus: ");
        double sisi = sc.nextInt();   // Pengguna mengetik sisi

        Kubus22 kubus = new Kubus22 ();

        double volume = kubus.hitungVolume(sisi);
        double luasPermukaan = kubus.hitungLuasPermukaan(sisi);

        System.out.println("\n=== HASIL NILAI KUBUS ===");
        System.out.println("Sisi Kubus          : " + sisi);
        System.out.println("Volume Kubus        : " + volume);
        System.out.println("Luas Permukaan Kubus: " + luasPermukaan);
    }
}
