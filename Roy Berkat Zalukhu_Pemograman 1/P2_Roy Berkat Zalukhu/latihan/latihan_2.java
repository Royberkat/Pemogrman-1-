package latihan;
import java.util.Scanner;
public class latihan_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama;
        int umur;

        System.out.print("Masukkan nama: ");
        nama = input.nextLine();

        System.out.print("Masukkan umur: ");
        umur = input.nextInt();

        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);

        input.close();
    }
}