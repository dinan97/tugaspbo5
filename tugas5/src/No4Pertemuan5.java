
import java.util.Scanner;
public class No4Pertemuan5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan banyak angka : ");
        int n = input.nextInt(); 
        int totalPenjumlahan = 0; 
        int angkaSaatIni = 1; 
        
        System.out.print("Angka ganjil yang ditampilkan: ");

        for (int i = 0; i < n; i++) {
            System.out.print(angkaSaatIni + " ");
            totalPenjumlahan += angkaSaatIni;
            angkaSaatIni += 2;
        }
        System.out.println(); // Pindah baris
        System.out.println("Total penjumlahan : " + totalPenjumlahan);
    }
    
}