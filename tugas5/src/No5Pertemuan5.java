
public class No5Pertemuan5 {
    public static void main(String[] args) {
 
        int A = 5; 
        System.out.println("Segitiga");
        for (int i = 1; i <= A; i++) {
            for (int j = 1; j <= A - i; j++) {
                System.out.print(" ");
            }
        
            for (int k = 1; k <= (2 * i) - 1; k++) {
                System.out.print("*");
            }
            
            
            System.out.println();
        }
        
        int B = 3;
        System.out.println("Belah Ketupat");
 
        int MAX_LEBAR = 2 * B - 1; 
        
        for (int i = 1; i <= B; i++) {
            int jmlBintang = 2 * i - 1;
            int jmlSpasi = (MAX_LEBAR - jmlBintang) / 2;

            for (int j = 1; j <= jmlSpasi; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= jmlBintang; j++) {
                System.out.print("*");
            }
            
            System.out.println(); 
        }
        
        for (int i = B - 1; i >= 1; i--) {
            int jmlBintang = 2 * i - 1;
            int jmlSpasi = (MAX_LEBAR - jmlBintang) / 2;

            for (int j = 1; j <= jmlSpasi; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= jmlBintang; j++) {
                System.out.print("*");
            }
            
            System.out.println(); 
        }
    }
    
}