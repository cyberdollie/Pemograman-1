package Pertemuan8;

import java.util.Scanner;

public class Soal2_p8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;
        int nilai;
        char pilihan;

        do {
            System.out.print("Masukkan nilai mahasiswa: ");
            nilai = input.nextInt();

            total += nilai;

            System.out.print("Tambah nilai lagi? (y/t): ");
            pilihan = input.next().charAt(0);

        } while (pilihan == 'y' || pilihan == 'Y');

        System.out.println("Total nilai: " + total);
    }
}
