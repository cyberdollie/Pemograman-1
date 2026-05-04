package Pertemuan4;
import java.util.Scanner;

public class Tugas_p4 {
   public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        
        // Konstanta tarif per kWh (misal Rp 1500)
        final double TARIF_PER_KWH = 1500.0;
        double kwhAwal, kwhAkhir, totalPemakaian, totalTagihan;

        System.out.println("=== Perhitungan Tagihan Listrik Mandiri ===");
        
        // Input posisi meteran
        System.out.print("Masukkan angka meteran awal (kWh): ");
        kwhAwal = keyboard.nextDouble();
        
        System.out.print("Masukkan angka meteran akhir (kWh): ");
        kwhAkhir = keyboard.nextDouble();

        // Proses hitung selisih dan biaya
        totalPemakaian = kwhAkhir - kwhAwal;
        totalTagihan = totalPemakaian * TARIF_PER_KWH;

        // Cetak struk sederhana
        System.out.println("\n--- Hasil Perhitungan ---");
        System.out.println("Total pemakaian listrik : " + totalPemakaian + " kWh");
        System.out.println("Total biaya tagihan    : Rp " + totalTagihan);
        System.out.println("-------------------------");
    }
} 

