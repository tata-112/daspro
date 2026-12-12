package Pertemuan14;

import java.util.Scanner;

public class hitungBalok20 {

    //VERSI TANPA FUNGSI
    // public static void main(String[] args) {
    //     Scanner input = new Scanner(System.in);
    //     int p, l, t, L, vol;

    //     System.out.print("Masukkan panjang: ");
    //     p = input.nextInt();
    //     System.out.print("Masukkan lebar: ");
    //     l = input.nextInt();
    //     System.out.print("Masukkan tinggi: ");
    //     t = input.nextInt();

    //     L = p*l;
    //     System.out.println("Luas persegi panjang adalah : "+L);
    //     vol = p*l*t;
    //     System.out.println("Volume balok adalah : "+vol);

    //     input.close();
    // }
    
    //VERSI DENGAN FUNGSI
    public static int hitungLuas(int pjg, int lb){
        int luas=pjg*lb;
        return luas;

    }
    public static int hitungVolume(int tinggi, int a, int b){
        int volume=tinggi*a*b;
        return volume;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol;
        System.out.print("Masukkan panjang: ");
        p = input.nextInt();
        System.out.print("Masukkan lebar: ");
        l = input.nextInt();
        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah "+L);
        vol = hitungVolume(p, l, t);
        System.out.println("Volume balok adalah "+vol);

        input.close();
    }
}
