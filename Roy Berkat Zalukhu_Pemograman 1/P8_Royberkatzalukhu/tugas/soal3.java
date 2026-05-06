import java.util.Scanner;
public class soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String lanjut;
        double totalNilai = 0;
        int jumlahData = 0;
        System.out.println("=== PROGRAM MENGHITUNG RATA-RATA NILAI ===\n");
        do {
            System.out.print("Masukkan nilai mahasiswa: ");
            double nilai = input.nextDouble();
            input.nextLine(); 
            totalNilai += nilai;
            jumlahData++;
            System.out.println("Nilai " + nilai + " berhasil disimpan!");
            System.out.print("\nApakah ingin menginput lagi? (y/t): ");
            lanjut = input.nextLine();
            System.out.println(); 
        } while (lanjut.equalsIgnoreCase("y"));
        System.out.println("=====================================");
        System.out.println("Jumlah data yang diinput: " + jumlahData);
        System.out.println("Total keseluruhan nilai: " + totalNilai);
        if (jumlahData > 0) {
            double rataRata = totalNilai / jumlahData;
            System.out.printf("RATA-RATA NILAI: %.2f\n", rataRata);
        } else {
            System.out.println("Tidak ada data yang dimasukkan!");
        }
        System.out.println("=====================================");
        System.out.println("\nTerima kasih! Program selesai.");
        input.close();
    }
}

