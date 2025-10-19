import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Scanner;

public class perbedaan {

    public static void main(String[] args) throws IOException { 
        
        // 1. PENGGUNAAN SCANNER 
        System.out.println("--- MENGGUNAKAN SCANNER (java.util) ---");
        Scanner scanner = new Scanner(System.in);

        // Membaca Angka (otomatis konversi)
        System.out.print("Masukkan usia (Scanner - Angka): ");
        int usia = scanner.nextInt(); 
        
        // Perhatian: Setelah nextInt()/nextDouble(), perlu memanggil nextLine() 
        // untuk membersihkan karakter 'Enter'
        scanner.nextLine(); 

        // Membaca String
        System.out.print("Masukkan nama (Scanner - String): ");
        String namaScanner = scanner.nextLine(); 
        
        System.out.println("Halo " + namaScanner + ", Usia Anda: " + usia);
        System.out.println("\n");
        
        // --- 2. PENGGUNAAN BUFFEREDREADER (java.io) ---
        System.out.println("--- MENGGUNAKAN BUFFEREDREADER (java.io) ---");
        
        // Harus dibungkus (wrap) dengan InputStreamReader
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in)); 

        // Membaca String
        System.out.print("Masukkan nama (BufferedReader - String): ");
        String namaReader = reader.readLine();

        // Membaca Angka (harus konversi manual)
        System.out.print("Masukkan saldo (BufferedReader - Angka): ");
        String saldoString = reader.readLine();
        
        // Konversi manual dari String ke double
        double saldo = Double.parseDouble(saldoString);

        System.out.println("Selamat datang " + namaReader + ", Saldo Anda: " + saldo);
        
        // Tutup resource (opsional, tetapi baik)
        // scanner.close();
        // reader.close();
    }
}