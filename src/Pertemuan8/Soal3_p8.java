package Pertemuan8;

import java.util.Scanner;

public class Soal3_p8 {
   public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0, jumlah = 0;
        int nilai;
        char pilihan;

        do {
            System.out.print("Masukkan nilai mahasiswa: ");
            nilai = input.nextInt();

            total += nilai;
            jumlah++;

            System.out.print("Tambah nilai lagi? (y/t): ");
            pilihan = input.next().charAt(0);

        } while (pilihan == 'y' || pilihan == 'Y');

        double rataRata = (double) total / jumlah;

        System.out.println("Total nilai: " + total);
        System.out.println("Rata-rata nilai: " + rataRata);
    }
} 
