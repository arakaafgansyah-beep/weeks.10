import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] angka = new int[5];
        int jumlah = 0;

        System.out.println("=== Input 5 Bilangan ===");
        for (int i = 0; i < angka.length; i++) {
            System.out.print("Masukkan bilangan ke-" + (i + 1) + " (indeks " + i + "): ");
            angka[i] = input.nextInt();
            jumlah += angka[i];
        }

        double rataRata = (double) jumlah / angka.length;

        System.out.println("\n=== 1. Jumlah dan Rata-rata ===");
        System.out.println("Jumlah    : " + jumlah);
        System.out.printf("Rata-rata : %.2f%n", rataRata);

        System.out.println("\n=== 2. Elemen Genap & Indeksnya ===");
        boolean adaGenap = false;
        for (int i = 0; i < angka.length; i++) {
            if (angka[i] % 2 == 0) {
                System.out.println("Indeks " + i + ": " + angka[i]);
                adaGenap = true;
            }
        }
        if (!adaGenap) {
            System.out.println("Tidak ada bilangan genap dalam array.");
        }

        int terbesar = angka[0];
        int indeksTerbesar = 0;
        int terkecil = angka[0];
        int indeksTerkecil = 0;

        for (int i = 1; i < angka.length; i++) {
            if (angka[i] > terbesar) {
                terbesar = angka[i];
                indeksTerbesar = i;
            }
            if (angka[i] < terkecil) {
                terkecil = angka[i];
                indeksTerkecil = i;
            }
        }

        System.out.println("\n=== 3. Nilai Terbesar dan Terkecil ===");
        System.out.println("Terbesar : " + terbesar + " (pada indeks " + indeksTerbesar + ")");
        System.out.println("Terkecil : " + terkecil + " (pada indeks " + indeksTerkecil + ")");

        System.out.println("\n=== 4. Pencarian Linear ===");
        System.out.print("Masukkan angka yang ingin dicari: ");
        int cari = input.nextInt();
        boolean ditemukan = false;

        for (int i = 0; i < angka.length; i++) {
            if (angka[i] == cari) {
                System.out.println("Angka " + cari + " ditemukan pada indeks " + i + ".");
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Angka " + cari + " tidak ditemukan dalam array.");
        }

        input.close();
    }
}

