import java.util.Scanner;

public class NilaiMahasiswa22 {

    public void isianArray(int[] nilai) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilai[i] = sc.nextInt();
        }
    }

    public void tampilArray(int[] nilai) {
        System.out.println("\n=== Daftar Nilai Mahasiswa ===");
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Nilai mahasiswa ke-" + (i + 1) + ": " + nilai[i]);
        }
    }

    public int hitTot(int[] nilai) {
        int total = 0;
        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
        }
        return total;
    }

  
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        NilaiMahasiswa22 nm = new NilaiMahasiswa22 ();

        System.out.print("Masukkan jumlah mahasiswa (N): ");
        int N = sc.nextInt();

        int[] nilaiMahasiswa = new int[N];

        
        nm.isianArray(nilaiMahasiswa);      
        nm.tampilArray(nilaiMahasiswa);      

        int totalNilai = nm.hitTot(nilaiMahasiswa); 

        System.out.println("\nTotal Nilai Seluruh Mahasiswa = " + totalNilai);
    }
}
 
