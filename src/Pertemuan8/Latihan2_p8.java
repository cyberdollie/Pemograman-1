package Pertemuan8;
import java.util.Scanner;

public class Latihan2_P8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char ulangi;
        
        do {
            System.out.print("Masukan Nama: ");
            String nama = input.nextLine();
            
            System.out.print("Masukan Nim:");
            String nim = input.nextLine();
            
            System.out.println("Data: " + nama + " / " + nim);
            
            System.out.print("Ulangi? (y/t): ");
            ulangi = input.next().charAt(0);
            input.nextLine();
        } while (ulangi == 'y' || ulangi == 'Y');
    }
}