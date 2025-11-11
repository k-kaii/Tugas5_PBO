package tugas5;

import java.util.Scanner;

public class Nomor4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan banyak angka: ");
        int n = input.nextInt();
        int total = 0;
        int bil = 1;

        System.out.print("Bilangan ganjil: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(bil + " ");
            total += bil;
            bil += 2;
        }

        System.out.println("\nTotal penjumlahan : " + total);
    }
}
