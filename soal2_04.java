import java.util.Scanner;

public class soal2_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // input jumlah kota dan jumlah hari
        System.out.print("masukkan jumlah kotak : ");
        int k = sc.nextInt();
        System.out.print("masukkan jumlah hari ha : ");
        int h = sc.nextInt();

        // deklarasi array
        double[][] suhu = new double[k][h];

        // input hari
        for (int i = 0; i < suhu.length; i++) {
            System.out.println("kota ke -" + (i + 1));
            for (int j = 0; j < suhu[i].length; j++) {
                System.out.print("hari ke-" + (j + 1) + " :");
                suhu[i][j] = sc.nextDouble();
            }
        }

        // deklarasi dan menentukan suhu max,min, dan rata rata dari setiap kota
        double[] rataKota = new double[k];
        for (int l = 0; l < suhu.length; l++) {
            double max = suhu[l][0], min = suhu[l][0], total = 0;
            for (int m = 0; m < suhu[l].length; m++) {
                double s = suhu[l][m];
                total += s;

                if (s > max) {
                    max += s;
                } else if (s < max) {
                    min += s;
                }
            }
            double rata = total / h;
            rataKota[l] = rata;

            // output suhu dari setiap kota
            System.out.println("kota ke-" + (l + 1));
            System.out.println("suhu max :" + max);
            System.out.println(" suhu min :" + min);
            System.out.println("rata rata : " + rata);
        }

        // deklarasi dan menentukan max dan min rata rata semua kota
        double maxRata = rataKota[0];
        double minRata = rataKota[0];
        int kotaMax = 0, kotaMin = 0;
        for (int i = 1; i < k; i++) {
            if (rataKota[i] > maxRata) {
                maxRata = rataKota[i];
                kotaMax = i;
            }
            if (rataKota[i] < minRata) {
                minRata = rataKota[i];
                kotaMin = i;
            }
        }

        // output max dan min semua kota
        System.out.println("Kota dengan rata-rata suhu tertinggi : Kota " + (kotaMax + 1));
        System.out.println("Kota dengan rata-rata suhu terendah  : Kota " + (kotaMin + 1));

    }
}