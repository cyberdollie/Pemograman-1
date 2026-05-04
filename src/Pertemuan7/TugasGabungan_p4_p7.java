package Pertemuan7;
import java.util.Scanner;

public class TugasGabungan_p4_p7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        float bobotPresensi, bobotTugas, bobotUTS, bobotUAS, nilaiAkhir, persentaseHadir;
        int kehadiran, realisasi, nTugas, nUTS, nUAS;
        String grade, status;
        
        System.out.print("Input jumlah kehadiran: ");
        kehadiran = input.nextInt();
        System.out.print("Input total pertemuan: ");
        realisasi = input.nextInt();
        System.out.print("Input nilai tugas: " );
        nTugas = input.nextInt();
        System.out.print("Input nilai UTS: ");
        nUTS = input.nextInt();
        System.out.print("Input nilai UAS: ");
        nUAS = input.nextInt();

        // 1. Hitung Persentase Kehadiran
        persentaseHadir = ((float) kehadiran / realisasi) * 100;
        
        // 2. Hitung Bobot Masing-masing (Total 100%)
        bobotPresensi = (persentaseHadir / 100) * 10; // Bobot 10%
        bobotTugas = nTugas * 0.20f;                 // Bobot 20%
        bobotUTS = nUTS * 0.30f;                     // Bobot 30%
        bobotUAS = nUAS * 0.40f;                     // Bobot 40%
        
        nilaiAkhir = bobotPresensi + bobotTugas + bobotUTS + bobotUAS;

        // 3. Logika Penentuan Lulus & Grade
        if (persentaseHadir < 75) {
            status = "TIDAK LULUS (Kehadiran kurang dari 75%)";
            // Aturan khusus: Di bawah 75% kehadiran tetap dapat grade
            if (nilaiAkhir > 55) {
                grade = "D";
            } else {
                grade = "E";
            }
        } else {
            // Jika kehadiran >= 75%, gunakan standar grade normal
            status = (nilaiAkhir >= 60) ? "LULUS" : "TIDAK LULUS";
            
            if (nilaiAkhir >= 85) grade = "A";
            else if (nilaiAkhir >= 75) grade = "B";
            else if (nilaiAkhir >= 65) grade = "C";
            else if (nilaiAkhir >= 55) grade = "D";
            else grade = "E";
        }

        // 4. Output Hasil
        System.out.println("\n========= HASIL AKHIR =========");
        System.out.printf("Persentase Kehadiran : %.2f%%\n", persentaseHadir);
        System.out.printf("Total Nilai Akhir    : %.2f\n", nilaiAkhir);
        System.out.println("Grade                : " + grade);
        System.out.println("Status               : " + status);
        System.out.println("===============================");

        input.close();
    }
}
