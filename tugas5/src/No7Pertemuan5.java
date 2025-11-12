
public class No7Pertemuan5 {

    public static void main(String[] args) {
       System.out.println("--- Perbedaan i++ dan ++i dalam Perulangan while ---");
        
       
        int i_pre = 0;
        System.out.println("\nKasus 1: Menggunakan while (++i_pre < 5)");
        System.out.print("Output: ");
        
        
        while (++i_pre < 5) { 
            System.out.print(i_pre + " ");
        } 
     
        System.out.println("\nNilai akhir i_pre: " + i_pre); 
        System.out.println("Penjelasan: i_pre ditambah 1 dulu, baru diperiksa. Perulangan mencetak 1 sampai 4.");
     
        int i_post = 0;
        System.out.println("\nKasus 2: Menggunakan while (i_post++ < 5)");
        System.out.print("Output: ");
     
        while (i_post++ < 5) { 
            System.out.print(i_post + " "); 
        } 
        System.out.println("\nNilai akhir i_post: " + i_post); 
        System.out.println("Penjelasan: i_post diperiksa dulu, baru ditambah 1. Perulangan mencetak 1 sampai 5.");
   
    }
    
}