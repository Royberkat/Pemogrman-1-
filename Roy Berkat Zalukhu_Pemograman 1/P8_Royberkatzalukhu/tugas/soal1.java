package P8_Royberkatzalukhu.tugas;

import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String lanjut;

        System.out.println("=== Program Input Nilai Mahasiswa ===\n");

        do{
            System.out.print("Masukan nilai mahasiswa: ");
            double nilai = Double.parseDouble(input.nextLine());

            System.out.println("Nilai yang dimasukan: " + nilai);

            System.out.print("Apakah ingin menginput lagi? (y/t): ");
            lanjut = input.nextLine();

            System.out.println();
        }while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\nTerima kasih! Program selesai.");
        input.close();
    }
}
