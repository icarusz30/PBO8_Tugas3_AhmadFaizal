import java.util.Scanner;

public class selisih {

    public static void main(String[] args) {
       
        Scanner input = new Scanner(System.in);

        int jam1, menit1, detik1;
        int jam2, menit2, detik2;
        int totalDetik1, totalDetik2, selisihTotalDetik;
        int selisihJam, selisihMenit, selisihDetik;

        System.out.println("=========================================");
        System.out.println("  PROGRAM MENGHITUNG SELISIH WAKTU (HH:MM:SS)  ");
        System.out.println("=========================================");

        System.out.println("Masukkan Waktu Pertama (Awal):");
        System.out.print("Jam (HH): ");
        jam1 = input.nextInt();
        System.out.print("Menit (MM): ");
        menit1 = input.nextInt();
        System.out.print("Detik (SS): ");
        detik1 = input.nextInt();
        
        System.out.println("\nMasukkan Waktu Kedua (Akhir):");
        System.out.print("Jam (HH): ");
        jam2 = input.nextInt();
        System.out.print("Menit (MM): ");
        detik2 = input.nextInt();
        System.out.print("Detik (SS): ");
        menit2 = input.nextInt();
        input.close();

        
        totalDetik1 = (jam1 * 3600) + (menit1 * 60) + detik1;
        totalDetik2 = (jam2 * 3600) + (menit2 * 60) + detik2;
        
        selisihTotalDetik = Math.abs(totalDetik2 - totalDetik1);

        
        selisihJam = selisihTotalDetik / 3600;
        
        int sisaDetikSetelahJam = selisihTotalDetik % 3600;
        
        selisihMenit = sisaDetikSetelahJam / 60;
       
        selisihDetik = sisaDetikSetelahJam % 60;

        System.out.println("\n=========================================");
        System.out.println("Selisih Waktu:");
        System.out.println("Waktu 1 (Awal) : " + jam1 + ":" + menit1 + ":" + detik1);
        System.out.println("Waktu 2 (Akhir): " + jam2 + ":" + menit2 + ":" + detik2);
        System.out.println("-----------------------------------------");
        System.out.println("Selisih total adalah:");
        System.out.println(selisihJam + " jam, " + selisihMenit + " menit, " + selisihDetik + " detik");
        System.out.println("=========================================");
    }
}