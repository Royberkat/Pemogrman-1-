package tugas;

import java.util.Scanner;

public class tugas_P7 {
    public static void main(String[]args){
        Scanner input =  new Scanner(System.in);

        System.out.print("masukan nomor meja:");
        int nomorMeja = input.nextInt();
        input .nextLine(); 
        
        System.out.print("masukan pilihan (Makanan/Minuman): " );
        String pilihan = input.nextLine();
        if(pilihan .equalsIgnoreCase("Makanan")){
            System.out.print("Pilih Makanan (1 = nasi goreng dengan es teh manis, 2 = nasi goreng dengan es jeruk, 3 = nasi goreng dengan es kopi): " );
            int makanan = input.nextInt();
            input.nextLine(); 
            
            String jenisMakanan;
            
            switch (makanan) {
                case 1: 
                    jenisMakanan = "nasi goreng dengan es teh manis";
                    break;
                case 2:
                    jenisMakanan = "nasi goreng dengan es jeruk";
                    break;
                case 3:
                    jenisMakanan = "nasi goreng dengan kopi";
                    break;
                default :
                    jenisMakanan = "Pilihan tidak valid"; 
            }
            System.out.println("\n=== Detail Pesanan ===");
            System.out.println("nomor meja: " + nomorMeja);
            System.out.println("pesanan: " + jenisMakanan);
        }else if (pilihan.equalsIgnoreCase("Minuman")) {
            System.out.print("pilih Minuman(1 = es teh, 2 = es jeruk, 3 = kopi): ");
            int Minuman = input.nextInt();
            
            String jenisMinuman;

            switch (Minuman) {
                case 1:
                    jenisMinuman = "es teh";
                    break;
                case 2: 
                    jenisMinuman = "es jerukk";
                    break;
                case 3:
                    jenisMinuman = "kopi";
                    break;
                default:
                    jenisMinuman = "pilihan tidak valid";
            }
            System.out.println("\n=== Detail Pesanan ====");
            System.out.println("nomor Meja:" + nomorMeja);
            System.out.println("pesanan: " + jenisMinuman);
        }else{
            System.out.println("pilihan tidak valid");
        }
        input.close();
    }
  
}
