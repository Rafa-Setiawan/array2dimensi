import java.util.Scanner;

public class array2dimensi {
       public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Matriks");
        System.out.print("Masukkan jumlah baris: ");
        int baris = input.nextInt();
        System.out.println("Masukkan jumlah kolom: ");
        int kolom = input.nextInt();
        int matriksA[][] = new int [baris][kolom];
        int matriksB[][] = new int [baris][kolom];
        int Hasil[][] = new int [baris][kolom];

        System.out.println("Masukkan elemen matriks A:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Elemen [" + i + "][" + j + "]: ");
                matriksA[i][j] = input.nextInt();
            }
           

        }
        System.out.println("Masukkan elemen matriks B:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Elemen [" + i + "][" + j + "]: ");
                matriksB[i][j] = input.nextInt();
            }
        }
        System.out.println("Hasil Penjumlahan Matriks A dan B: ");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                Hasil[i][j] = matriksA[i][j] + matriksB[i][j];
                System.out.print(Hasil[i][j] + " ");
            }
            System.out.println();
        }
        input.close();
        

        
       }
    
    
}
