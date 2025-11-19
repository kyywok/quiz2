import java.util.Scanner;

public class soal3_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // deklarasi array
        int[][] toko = new int[7][4];
        String[] p = { "A", "B", "C", "D" };
        String[] h = { "senin", "selasa", "rabu", "kamis", "jumat", "sabtu", "minggu" };

        // input produk
        for (int i = 0; i < 7; i++) {
            System.out.println(h[i] + ":");
            for (int j = 0; j < 4; j++) {
                System.out.print("  " + p[j] + ": ");
                toko[i][j] = sc.nextInt();
            }
        }

        // perulangan untuk menu berulang
        int m;
        do {
            System.out.println("1.total produk");
            System.out.println("2.Total hari");
            System.out.println("3.Produk max");
            System.out.println("4.Hari max");
            System.out.println("5.Keluar");
            System.out.print("Pilih: ");
            m = sc.nextInt();

            // jika memilih 1,tampilkan total penjualan per produk
            if (m == 1) {
                for (int j = 0; j < 4; j++) {
                    int t = 0;
                    for (int i = 0; i < 7; i++)
                        t += toko[i][j];
                    System.out.println(p[j] + " = " + t);
                }
            }

            // jika memilih 2, tampilkan total penjualan per hari
            else if (m == 2) {
                for (int i = 0; i < 7; i++) {
                    int t = 0;
                    for (int j = 0; j < 4; j++)
                        t += toko[i][j];
                    System.out.println(h[i] + " = " + t);
                }
            }

            // jika memilih 3,tampilkan penjualan tertinggi
            else if (m == 3) {
                int max = -1, idx = 0;
                for (int j = 0; j < 4; j++) {
                    int t = 0;
                    for (int i = 0; i < 7; i++)
                        t += toko[i][j];
                    if (t > max) {
                        max = t;
                        idx = j;
                    }
                }
                System.out.println("produk max: " + p[idx] + " (" + max + ")");
            }

            // jika memilih 4,hari dengan penjualan tertinggi
            else if (m == 4) {
                int max = -1, idx = 0;
                for (int i = 0; i < 7; i++) {
                    int t = 0;
                    for (int j = 0; j < 4; j++)
                        t += toko[i][j];
                    if (t > max) {
                        max = t;
                        idx = i;
                    }
                }
                System.out.println("hari max: " + h[idx] + " (" + max + ")");
            }

            // jika memilih 5, perulangan akan selesai
        } while (m != 5);

        System.out.println("Keluar.");
    }
}
