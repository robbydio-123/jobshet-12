import java.util.Scanner;

public class hitungbalok22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        int p, l, t, L, vol;

        System.out.print("Masukan Panjang :");
        p = sc.nextInt();

        System.out.print("Masukan Lebar :");
        l = sc.nextInt();

        System.out.print("Masukan Tinggi :");
        t = sc.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah : " + L);
        vol = p * l * t ;
        System.out.println("Volume balok adalah : " + vol);

        sc.close();
        }
    }
    
