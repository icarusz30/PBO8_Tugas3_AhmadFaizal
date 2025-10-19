import java.util.Scanner;

public class kembalian {

    public static void main(String[] args) {
        // Deklarasi Variabel
        try ( // Objek untuk membaca input dari user
                Scanner input = new Scanner(System.in)) {
            // Deklarasi Variabel
            String nama;
            double totalBelanja;
            double diskonPersen;
            double diskonNominal;
            double totalBayar;
            double bayar;
            double kembalian;
            
            System.out.println("=========================================");
            System.out.println("          PROGRAM HITUNG BELANJA         ");
            System.out.println("=========================================");
            
            // --- INPUT DATA ---
            System.out.print("Nama Pelanggan  : ");
            nama = input.nextLine(); // Membaca String
            
            System.out.print("Total Belanja   : ");
            totalBelanja = input.nextDouble(); // Membaca Angka (double)
            
            System.out.print("Diskon (%)      : ");
            diskonPersen = input.nextDouble();
            
            // --- PROSES PERHITUNGAN ---
            diskonNominal = totalBelanja * (diskonPersen / 100.0);
            totalBayar = totalBelanja - diskonNominal;
            
            System.out.println("-----------------------------------------");
            System.out.println("Total Bayar     : " + totalBayar);
            System.out.println("=========================================");
            
            // --- INPUT PEMBAYARAN & HITUNG KEMBALIAN ---
            System.out.print("Jumlah Bayar    : ");
            bayar = input.nextDouble();
            
            kembalian = bayar - totalBayar;
            
            // --- OUTPUT AKHIR ---
           
            System.out.println("Kembalian       : " + kembalian);
            System.out.println("=========================================");
        }
    }
}