package P8_Royberkatzalukhu.tugas;

import java.util.Scanner;
public class soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String lanjut;
        double totalNilai = 0;
        int jumlahData = 0;
        System.out.println("=== Program Menghitung Jumlah Nilai ===\n");
        do { 
            System.out.print("masukan Nilai Mahasiswa: ");
            double nilai = input.nextDouble();
            input.nextLine();
            totalNilai += nilai;
            jumlahData++;
            System.out.println("nilai " + nilai + " ditambahkan!");
            System.out.println("Total sementara: " + totalNilai);
            System.out.print("\nApakah ingin menginput lagi? (y/t): ");
            lanjut = input.nextLine();
            System.out.println();
        } while (lanjut.equalsIgnoreCase("y"));
        System.out.println("===========================");
        System.out.println("jumlah data yang diinput: " + jumlahData);
        System.out.println("TOTAL NILAI KESELURUHAN: " + totalNilai);
        System.out.println("RATA-RATA NILAI: " + (totalNilai / jumlahData));
        System.out.println("==========================");
        System.out.println("\nTerima kasih! Program selesai.");
    }
}
