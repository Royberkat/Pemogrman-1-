package latihan;

import java.util.Scanner;

public class P7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukan pilihan (A/B): " );
        String pilihan = input.nextLine();
        if(pilihan.equalsIgnoreCase("A")){
            System.out.print("masukan nama: " );
            String name = input.nextLine();
            System.out.print("Jurusan : ");
            String jurusan = input.nextLine();

            System.out.print("Pilih REG(1 = REG A, 2 = REG B, 3 = REG CK, 4 = REG CS): " );
            int reg = input.nextInt();

            String jenisReg;
            switch (reg){
                case 1:
                    jenisReg = "REG A";
                    break;
                case 2:
                    jenisReg = "REG B";
                    break;
                case 3:
                    jenisReg = "REG CK";
                    break;
                case 4:
                    jenisReg = "REG CS";
                    break;
                default:
                    jenisReg = "Pilihan tidak valid";
            }
            
            System.out.println("Nama: " + name);
            System.out.println("Jurusan: " + jurusan);
            System.out.println("jenis REG: " + jenisReg);
        }else if(pilihan.equalsIgnoreCase("B")){
            System.out.println("belum ada lanjutan.");
            
        }
    input.close();
    }
}
