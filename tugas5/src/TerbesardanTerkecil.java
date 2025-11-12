
import java.util.Scanner;
public class TerbesardanTerkecil {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int jumlahInput = 10;

        int bilanganTerbesar = 0;
        int bilanganTerkecil = 0;
        int bilanganSaatIni;

        System.out.println("Jumlah bilangan Yang Dimasukan" + jumlahInput);

        
        for (int i = 1; i <= jumlahInput; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            bilanganSaatIni = input.nextInt();

            if (i == 1) {
                bilanganTerbesar = bilanganSaatIni;
                bilanganTerkecil = bilanganSaatIni;
            } else {
               
                if (bilanganSaatIni > bilanganTerbesar) {
                    bilanganTerbesar = bilanganSaatIni;
                }

                if (bilanganSaatIni < bilanganTerkecil) {
                    bilanganTerkecil = bilanganSaatIni;
                }
            }
        }
        System.out.println("Dari " + jumlahInput + " bilangan yang dimasukkan:");
        System.out.println("Bilangan TERBESAR adalah: " + bilanganTerbesar);
        System.out.println("Bilangan TERKECIL adalah: " + bilanganTerkecil);

    }
    
}