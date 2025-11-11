package tugas5;

import java.util.Scanner;

public class Nomor1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] angka = new int[10];
        int max, min;

        System.out.println("Masukkan 10 bilangan:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Bilangan ke-" + (i + 1) + " : ");
            angka[i] = input.nextInt();
        }

        max = min = angka[0];
        for (int i = 1; i < angka.length; i++) {
            if (angka[i] > max)
                max = angka[i];
            if (angka[i] < min)
                min = angka[i];
        }

        System.out.println("\nBilangan terbesar : " + max);
        System.out.println("Bilangan terkecil : " + min);
    }
}
