package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Jumlah Hari\t: ");
        int jmlHari = sc.nextInt();
        System.out.print("Jumlah Layanan\t: ");
        int jmlLayanan = sc.nextInt();
    
        int [][] berat = new int[jmlHari][jmlLayanan];
        String [] namaLayanan = new String[jmlLayanan];
        int [] hargaPerKg= new int[jmlLayanan];

        berat = inputData(jmlHari,jmlLayanan,namaLayanan,hargaPerKg);
        System.out.println("\n=== Rekap Penjualan Jasa Laundry ===");
        tampilData(berat, namaLayanan, hargaPerKg);
        System.out.println("\n-- Total berat cucian per layanan --");
        int total = totalPerlayanan(berat, namaLayanan);
        int hariTersibuk = hariTersibuk(berat);
        System.out.println("\nTotal cucian terbanyak pada hari "+hariTersibuk);
        System.out.println("\n-- Total pendapatan per laayanan --");
        int totalAkhir = totalAkhir(berat, hargaPerKg, namaLayanan);

    }
    static int[][] inputData(int jmlHari, int jmlLayanan, String [] namaLayanan, int [] hargaPerKg){
        Scanner sc = new Scanner(System.in);

        int [][] beratPerHari = new int[jmlHari][jmlLayanan];

        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.print("Masukkan nama layanan\t: ");
            namaLayanan[i] = sc.nextLine();
        }
        for (int i = 0; i < hargaPerKg.length; i++) {
            System.out.print("Harga pelayanan "+namaLayanan[i]+" per kilo\t: ");
            hargaPerKg[i] = sc.nextInt(); 
        }
        for (int i = 0; i < beratPerHari.length; i++) {
            System.out.println("\nHari ke "+(i+1));
            for (int j = 0; j < beratPerHari[i].length; j++) {
                System.out.print("Jumlah layanan "+namaLayanan[j]+"\t: ");
                beratPerHari[i][j] = sc.nextInt(); sc.nextLine();
            }
        }

        return beratPerHari;
}
    static void tampilData(int [][] beratPerHari, String [] namaLayanan, int [] hargaPerKg){
        for (int i = 0; i < beratPerHari.length; i++) {
            System.out.println("Hari ke-"+(i+1));
            for (int j = 0; j < beratPerHari[i].length; j++) {
                System.out.println(namaLayanan[j]+" ("+hargaPerKg[j]+"/Kg)\t:"+beratPerHari[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerlayanan(int [][] beratPerHari, String[] namaLayanan){
        int totalPerLayanan=0;
        int tertinggi=0;
        String layanan="";
            for (int i = 0; i < beratPerHari[0].length; i++) { //total baris nya 4
                totalPerLayanan=0;
                for (int j = 0; j < beratPerHari.length; j++) { // ngitung sesuai index kolom per 4 baris 1-6
                    totalPerLayanan += beratPerHari[j][i];
                
                }
            System.out.println(namaLayanan[i]+"\t: "+totalPerLayanan);
                if (totalPerLayanan > tertinggi) {
                    tertinggi = totalPerLayanan;
                    layanan = namaLayanan[i];
                }
            }
        System.out.println("Total berat tertinggi adalah layanan "+layanan+" dengan berat "+tertinggi);
        return totalPerLayanan;
    }
    static int hariTersibuk(int [][] berat){
        int total=0;
        int terbanyak=0;
        int index=0;

        for (int i = 0; i < berat.length; i++) {
            total=0;
            for (int j = 0; j < berat[i].length; j++) {
                total += berat[i][j];
            }
            if (total > terbanyak) {
                terbanyak = total;
                index = i+1;
            }
        }
        return index;
    }
    static int totalAkhir(int [][] beratPerHari, int[] harga, String[] namaLayanan){
       int totalPerLayanan =0;
       int totalPendapatan=0;
       int total=0;

       for (int i = 0; i < beratPerHari[0].length; i++) {
        totalPerLayanan=0;
        for (int j = 0; j < beratPerHari.length; j++) {
            totalPerLayanan += beratPerHari[j][i];
            totalPendapatan = totalPerLayanan*harga[i];
            
        }
        total += totalPendapatan;
        System.out.println("Total pendapatan pada layanan "+namaLayanan[i]+"\t: Rp"+totalPendapatan);
       }
       System.out.println("\nTotal pendapatan selama 6 hari adalah Rp"+total);
       return total;
    }
}
