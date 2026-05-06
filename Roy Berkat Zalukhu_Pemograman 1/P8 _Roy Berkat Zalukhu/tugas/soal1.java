package P8_RoyBerkatZalukhu.tugas;

import java.util.Scanner;

public class soal1 {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        String lanjut;

        System.out.println("=== PROGRAM INPUT NILAI MAHASISWA ===\n");

        do {
            System.out.print("masukan nilai mahasiswa: ");
            double nilai = input.nextDouble();
            input.nextLine(); // consume newline

            System.out.println("nilai dimasukan: " + nilai);

            System.out.print("apakah ingin mengimput lagi? (y/t): ");
            lanjut = input.nextLine();

            System.out.println();
        }while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\nTeimakasih! Program selesai.");
    }
}
