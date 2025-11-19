import java.util.Scanner;

public class soal1_04 {
    public static void main(String[] args) {
        // deklarasi scanner
        Scanner sc = new Scanner(System.in);

        // input jumlah array
        System.out.println("masukkan jumlah array ke n:");
        int n = sc.nextInt();

        int[] array = new int[n];

        // input array
        for (int i = 0; i < array.length; i++) {
            System.out.print("masukkan array ke " + i + " : ");
            array[i] = sc.nextInt();
        }

        // deklarasi variabel ganjil, genap
        String genap = "";
        String ganjil = "";
        int jumlahGanjil = 0;
        int jumlahgenap = 0;

        // memisahkan ganjil dan genap
        for (int j = 0; j < array.length; j++) {
            if (array[j] % 2 == 0) {
                jumlahgenap++;
                genap += array[j] + " ";
            } else {
                jumlahGanjil++;
                ganjil += array[j] + " ";
            }
        }

        // output
        System.out.println("jumlah angka genap " + jumlahgenap);
        System.out.println("jumlah angka ganjil " + jumlahGanjil);
        System.out.println("daftar angka genap " + genap);
        System.out.println("daftar angka ganjil " + ganjil);

    }
}