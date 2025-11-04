import java.util.Scanner;

public class SoalUKLSulit2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan jumlah baris: ");
        int baris = input.nextInt();
        System.out.println("Masukkan  jumlah kolom");
        int kolom = input.nextInt();

        int[][] A = new int[baris][kolom];
        int[][] B = new int[baris][kolom];
        int[][] C = new int[baris][kolom];

        System.out.println("Masukkan elemen matriks");
        for  (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.println("A[" + i + "][" + j + "] = ");
                B[i][j] = input.nextInt();
            }
        }

        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }

        System.out.println("Hasil penjumlahan matriks A + B:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.println(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}
