package Pertemuan13;

import java.util.Scanner;

public class SIAKAD29{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah Mahasiswa\t: ");
        int jmlMhs = sc.nextInt();
        System.out.print("Jumlah Mata Kuliah\t: ");
        int jmlMatkul = sc.nextInt();

        int [][] nilai = new int[jmlMhs][jmlMatkul];
        
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-"+(i+1));

            double totalPerSiswa=0;
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai nata kuliah "+(j+1)+" : ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.println("Rata-rata : "+totalPerSiswa/nilai[i].length);
        }
        System.out.println("===========================================");
        System.out.println("Rata-rata setiap mata kuliah: ");

        for (int i = 0; i < nilai[0].length; i++) {
            double totalPerMatkul=0;

            for (int j = 0; j < nilai.length; j++) {
                totalPerMatkul += nilai[j][i];
            }
            System.out.println("Mata kuliah "+(i+1)+": "+totalPerMatkul/nilai.length);
        }
    }
}