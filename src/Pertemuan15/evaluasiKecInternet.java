package Pertemuan15;

import java.util.Scanner;

public class evaluasiKecInternet {
     
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] nilai = new int[5];
        int total=0;
        int ujiGagal=0;

        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Uji ke-"+(i+1)+": ");
            nilai[i] = sc.nextInt();

            if (nilai[i] == 0) {
                ujiGagal++;
            }

          total += nilai[i];
        }

        double hasilRata = hitungRataRata(total, nilai, ujiGagal);
        String hasilStatus = tentukanStatus(hasilRata);

        System.out.println("Uji gagal\t\t: "+ujiGagal);
        System.out.println("Rata-rata uji berhasil\t: "+hasilRata);
        System.out.println("Status\t\t\t: "+hasilStatus);

    }

    public static double hitungRataRata(int total, int[] nilai, int ujiGagal){

        double hasilRata=0;

        for (int i = 0; i < nilai.length; i++) {
            if (ujiGagal == 5) {
                hasilRata = 0;
            }else{
                hasilRata = (double) total/(nilai.length-ujiGagal);
            }
        }
        return hasilRata;
    }

    public static String tentukanStatus(double hasilRata){
        String status="";

        if (hasilRata >= 20) {
            status = "LAYAK";
        }else{
            status = "TIDAK LAYAK";
        }
        return status;
    }
}
