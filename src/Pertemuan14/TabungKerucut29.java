package Pertemuan14;

import java.util.Scanner;

public class TabungKerucut29{
    static double luasLingkaran(double r){
        double luas = 3.14*r*r;
        return luas;
    }
    static double volumeTabung(double r, double t){
        double volumeTabung = luasLingkaran(r)*t;
        return volumeTabung; 
    }
    static double hitungLuasPermukaanTabung(double r, double t){
        double lpTabung = 2*3.14*r*(r+t);
        return lpTabung;
    }
    static double volumeKerucut(double r, double t){
        double volumeKerucut = volumeTabung(r, t)/3;
        return volumeKerucut;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double r=0, t=0, luas, volTabung, lpTabung, volKerucut;
        int pilih=0;

        System.out.println("=== PERHITUNGAN TABUNG KERUCUT ===");
        System.out.println("1. Input");
        System.out.println("2. Luas Lingkaran");
        System.out.println("3. Volume Tabung");
        System.out.println("4. Luas Permukaan Tabung");
        System.out.println("5. Volume Kerucut");
        System.out.println("----------------------------------");
        
        do{
        System.out.print("Pilih menu perhitungan (0 = keluar) : ");
        pilih = sc.nextInt();
        switch (pilih) {
            case 1 :
            System.out.print("Panjang jari-jari\t: ");
            r = sc.nextDouble();
            System.out.print("Tinggi\t: ");
            t = sc.nextDouble();    
                break;
            case 2 :
            luas = luasLingkaran(r);  
            System.out.println("Luas lingkaran\t: "+luas); 
                break;
            case 3 :
            volTabung = volumeTabung(r, t);
            System.out.println("Volume tabung\t: "+volTabung);
                break;
            case 4 :
            lpTabung = hitungLuasPermukaanTabung(r, t);
            System.out.println("Luas permukaan tabung\t: "+lpTabung);
                break;
            case 5 :
            volKerucut = volumeKerucut(r, t);
            System.out.println("Volume Kerucut\t: "+volKerucut);  
                break;
            case 0:
                break;
        }
    }while(pilih != 0);
    }
}
