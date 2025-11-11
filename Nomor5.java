package tugas5;

public class Nomor5{
    public static void main(String[] args) {
        int rows = 5; // jumlah baris untuk half-triangle dan tinggi diamond (harus ganjil untuk diamond yang simetris)

        // Half Triangle: baris i menampilkan (2*i - 1) bintang, tanpa spasi di kiri
        System.out.println("Half Triangle:");
        for (int i = 1; i <= rows; i++) {
            int stars = 2 * i - 1;
            for (int s = 0; s < stars; s++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println(); // pemisah

        // Full Triangle (diamond): membuat diamond simetris tinggi = rows (rows harus ganjil)
        if (rows % 2 == 0) {
            System.out.println("Untuk Full Triangle (diamond) gunakan nilai rows ganjil. Sekarang rows = " + rows);
            return;
        }

        System.out.println("Full Triangle (Diamond):");
        int mid = (rows / 2) + 1; // baris tengah (mis. rows=5 -> mid=3)

        // top half (termasuk middle)
        for (int i = 1; i <= mid; i++) {
            int stars = 2 * i - 1;
            int spaces = mid - i;
            for (int sp = 0; sp < spaces; sp++) System.out.print(" ");
            for (int s = 0; s < stars; s++) System.out.print("*");
            System.out.println();
        }

        // bottom half (di bawah middle)
        for (int i = mid - 1; i >= 1; i--) {
            int stars = 2 * i - 1;
            int spaces = mid - i;
            for (int sp = 0; sp < spaces; sp++) System.out.print(" ");
            for (int s = 0; s < stars; s++) System.out.print("*");
            System.out.println();
        }
    }
}
