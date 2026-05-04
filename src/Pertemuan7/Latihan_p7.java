package Pertemuan7;
import java.util.Scanner;

public class Latihan_p7 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int nilaiAkhir, Realisasi, kehadiran;
        String grade;
        float presensi;
        
        System.out.print("Input jumlah kehadiran:");
        kehadiran = input.nextInt();
        System.out.print("Input realisasi: ");
        Realisasi = input.nextInt();
        System.out.print("Masukkan nilai akhir: ");
        nilaiAkhir = input.nextInt();
       
        presensi = kehadiran * 75.0f / 100.0f;
        
        if ( Realisasi >= presensi){
            if (nilaiAkhir >= 85){ 
                grade ="A";     
            } else if (nilaiAkhir >= 70) {
                grade ="B";
            } else if (nilaiAkhir >= 60) {
                grade ="C";
            } else if (nilaiAkhir >= 55) {
                grade ="D";
            } else {
                grade = "E";
            }
        } else {
            if (nilaiAkhir >= 55) {
                nilaiAkhir = 55;
                grade ="D";
            } else {
                grade ="E";    
            }
        }

        System.out.println("Jumlah kehadiran: " + Realisasi);
        System.out.println("Nilai akhir: " + nilaiAkhir);
        System.out.println("Grade: " + grade);
    
        input.close();
    }
}