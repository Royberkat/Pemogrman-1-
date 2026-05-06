public class tugas_1{
  public static void main(String[]args){
    double makan = 20000;
    double transport = 10000;
    double belanja = 50000;
    
    double total = makan + transport + belanja;
  
    double persenMakan = (makan / total) * 100;
    double persenTransport = (transport / total) * 100;
    double persenBelanja = (belanja / total) * 100;

    System.out.println("Persentase pengeluaran untuk makan: " + persenMakan + "%");
    System.out.println("Persentase pengeluaran untuk transport: " + persenTransport + "%");
    System.out.println("Persentase pengeluaran untuk belanja: " + persenBelanja + "%");
  }
  
}