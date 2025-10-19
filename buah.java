

import java.io.*;

public class buah {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Masukkan jumlah mangga dibeli: ");
        int mangga = Integer.parseInt(input.readLine());
        
        System.out.print("Masukkan jumlah jambu per tetangga: ");
        int jambuPerTetangga = Integer.parseInt(input.readLine());
        
        System.out.print("Masukkan jumlah tetangga: ");
        int tetangga = Integer.parseInt(input.readLine());
        
        System.out.print("Masukkan jumlah mangga busuk: ");
        int manggaBusuk = Integer.parseInt(input.readLine());
        
        int totalJambu = jambuPerTetangga * tetangga;
        int totalBuah = (mangga - manggaBusuk) + totalJambu;
        
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Mangga dibeli     : " + mangga);
        System.out.println("Mangga busuk      : " + manggaBusuk);
        System.out.println("Jambu total       : " + totalJambu);
        System.out.println("Total buah bersih : " + totalBuah);
    }
}