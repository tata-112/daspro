package Pertemuan14;

import java.util.Scanner;

public class kafe29 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isMember=true;
        menu("Andi", true, 14);
       
        String tambah ="";
        String kodePromo="";
        int totalBayar=0;
        int totalHarga=0;
        do{
        System.out.print("\nMasukkan nomor menu yang ingin Anda pesan : ");
        int pilihanMenu = sc.nextInt(); sc.nextLine();

        if (pilihanMenu<1 || pilihanMenu>6) {
            System.out.println("Menu tidak tersedia, Silahkan ulangi input!");
            continue;
        }else{
        System.out.print("Masukkan jumlah item yang ingin dipesan : ");
        int jmlItem = sc.nextInt(); sc.nextLine();
        System.out.print("Apakah ingin menambah menu (y/n): ");
        tambah = sc.nextLine();
        
        totalHarga += hitungTotalHarga29(pilihanMenu, jmlItem);
        }
        }while(tambah.equalsIgnoreCase("y"));
        System.out.print("Masukkan kode promo:");
        kodePromo = sc.nextLine();
        double diskon = hitungDiskon(totalHarga, kodePromo, isMember);

        System.out.println("\nTotal harga untuk pesanan Anda: Rp"+totalHarga);
        System.out.println("Besar diskon yang didapatkan: "+diskon);
        System.out.println("\nTotal harga untuk pesanan Anda: Rp"+(totalHarga-(totalHarga*(diskon))));

}

    public static void menu(String namaPelanggan,boolean isMember, int jamKunjung){
        System.out.println("Selamat Datang "+namaPelanggan+"!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("=== MENU RESTO KAFE ===");
        System.out.println("1. Kopi Hitam - Rp15,000");
        System.out.println("2. Cappucino - Rp20,000");
        System.out.println("3. Latte - 22,000");
        System.out.println("4. Teh Tarik - Rp12,000");
        System.out.println("5. Roti Bakar - Rp10,000");
        System.out.println("6. Mie Goreng - Rp18,000");
        System.out.println("==========================");
    }

    public static int hitungTotalHarga29(int pilihanMenu, int banyakItem){
        int[] hargaItem = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItem[pilihanMenu-1] * banyakItem;
        return hargaTotal;
    }

    public static double hitungDiskon(int total, String kodePromo, boolean isMember){
        double diskon=0;

        if (kodePromo.equals("DISKON50")) {
            diskon = 0.5;
        }else if(kodePromo.equals("DISKON30")){
            diskon = 0.3;
        }else{
            System.out.println("Kode promo invalid");
        }

        if (isMember == true) {
            diskon += 0.1;
        }
        return diskon;
    }

}
