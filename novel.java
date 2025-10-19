import java.util.Scanner;

public class novel {

    public static void main(String[] args) {
        // Objek Scanner untuk menerima input
        Scanner input = new Scanner(System.in);

        // Deklarasi variabel
        int jumlahNovel;        // Banyaknya novel
        int tebalPerNovel;      // Tebal lembar per novel
        long totalLembar;       // Total lembar yang harus dicetak (gunakan long karena bisa besar)
        long totalWaktuDetik;   // Total waktu dalam detik
        
        // Variabel hasil konversi
        long hari, jam, menit, detik;
        
        // Konstanta waktu (meskipun sudah diketahui, mendefinisikannya membantu keterbacaan)
        final int DETIK_PER_MENIT = 60;
        final int DETIK_PER_JAM = 3600;
        final int DETIK_PER_HARI = 86400; // 24 * 3600

        System.out.println("=========================================");
        System.out.println("  PROGRAM MENGHITUNG WAKTU CETAK NOVEL   ");
        System.out.println("=========================================");

        // --- INPUT DATA ---
        System.out.print("Masukkan Banyaknya Novel yang akan dicetak: ");
        jumlahNovel = input.nextInt();

        System.out.print("Masukkan Tebal per Novel (dalam lembar)   : ");
        tebalPerNovel = input.nextInt();
        
        // Tutup Scanner
        input.close();

        // --- PROSES PERHITUNGAN ---
        
        // 1. Hitung Total Lembar (Juga Total Waktu dalam Detik)
        totalLembar = (long) jumlahNovel * tebalPerNovel;
        totalWaktuDetik = totalLembar; // Karena kecepatan 1 lembar/detik

        // 2. Konversi Total Detik ke Hari, Jam, Menit, Detik
        
        // Hitung Hari
        hari = totalWaktuDetik / DETIK_PER_HARI;
        long sisaDetik = totalWaktuDetik % DETIK_PER_HARI; // Sisa detik setelah hari dihitung
        
        // Hitung Jam
        jam = sisaDetik / DETIK_PER_JAM;
        sisaDetik = sisaDetik % DETIK_PER_JAM; // Sisa detik setelah jam dihitung
        
        // Hitung Menit
        menit = sisaDetik / DETIK_PER_MENIT;
        
        // Sisa Detik (sisanya adalah detik murni)
        detik = sisaDetik % DETIK_PER_MENIT;

        // --- OUTPUT HASIL ---
        System.out.println("\n=========================================");
        System.out.println("HASIL PERHITUNGAN");
        System.out.println("Total Lembar yang dicetak : " + totalLembar + " lembar");
        System.out.println("Total Waktu yang diperlukan: " + totalWaktuDetik + " detik");
        System.out.println("-----------------------------------------");
        System.out.println("Waktu Cetak dalam format HARI:JAM:MENIT:DETIK:");
        System.out.println(hari + " hari, " + jam + " jam, " + menit + " menit, " + detik + " detik");
        System.out.println("=========================================");
    }
}