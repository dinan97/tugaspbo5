
import java.util.Scanner;
public class No2Pertemuan5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int jumlahBilangan;
        double totalJumlah = 0; 
        double bilangan;
        double rataRata;
        
        System.out.print("Masukan Angka : ");
        jumlahBilangan = input.nextInt();
        
        if (jumlahBilangan <= 0) {
            System.out.println("Jumlah bilangan harus lebih dari 0.");
            return;
        }
       
        for (int i = 1; i <= jumlahBilangan; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            bilangan = input.nextDouble();
            totalJumlah += bilangan;
        }
        rataRata = totalJumlah / jumlahBilangan;
        System.out.println("Total jumlah bilangan: " + totalJumlah);
        System.out.println("Rata-rata bilangan: " + rataRata);
        
    }
    
}