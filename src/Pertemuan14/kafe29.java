package Pertemuan14;

import java.util.Scanner;

public class kafe29 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       System.out.print("Input nama : ");
        String nama = sc.nextLine();
       System.out.print("Apakah anda member (y/n): ");
       String member = sc.nextLine();
       System.out.print("Berapa lama anda berkunjung : ");
       int jamKungjung = sc.nextInt(); sc.nextLine();

       menu(nama, member, jamKungjung);
    }

    public static void menu(String namaPelanggan,String isMember, int jamKunjung){
        System.out.println("Selamat Datang "+namaPelanggan+"!");

        if (isMember.equalsIgnoreCase("y") ) {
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
        System.out.println("Silahkan pilih menu yang Anda inginkan : ");
    }
}
