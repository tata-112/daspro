package Pertemuan14;

import java.util.Scanner;

public class BankSampah29 {
    static double[] inputSetoran( int n){
        Scanner sc = new Scanner(System.in);

        double [] beratSetoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran : ");
            beratSetoran[i] = sc.nextDouble();

        }
        return beratSetoran;
    }
    static void tampiSetoran(double [] beratSetoran){
        for (int i = 0; i < beratSetoran.length; i++) {
            // double [] tampiSetoran = inputSetoran(i);
            System.out.println("Berat setoran nasabah ke-"+(i+1)+": "+beratSetoran[i]);
        }
    }
    static double totalSetoran(double [] beratSetoran){
        double total=0;

        for (int i = 0; i < beratSetoran.length; i++) {
            total += beratSetoran[i];
        }
        return total;
    }
    static double hitungSaldo(double [] beratSetoran, double harga){
        double saldo=0;
        harga =3000;
        for (int i = 0; i < beratSetoran.length; i++) {
            saldo = beratSetoran[i]*harga;
            System.out.println("Saldo nasabah ke-"+(i+1)+" : Rp"+saldo);
        }
        return saldo;
    }
    static int nasabahTerbanyak(double [] setoran){
        int terbanyak=0;
        for (int j = 0; j < setoran.length; j++) {
        if (setoran[j] > terbanyak) {
            terbanyak =(int) setoran[j];
        }
    }
        return terbanyak;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n=0;
        System.out.print("Jumlah nasabah : ");
        n=sc.nextInt();

        System.out.println();
        double[] inputBerat = inputSetoran(n);
        tampiSetoran(inputBerat);
        double totalSetoran = totalSetoran(inputBerat);
        System.out.println("\nTotal seluruh nasabah : "+totalSetoran);
        double saldo = hitungSaldo(inputBerat, totalSetoran);
        int nasabahTerbanyak = nasabahTerbanyak(inputBerat);
        System.out.println("\nNasabah dengan setoran terbesar adalah "+nasabahTerbanyak);
    }
}
