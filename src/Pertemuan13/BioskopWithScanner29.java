package Pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int baris=0, kolom=0, pilih=0;
        String nama="", pilihan="";
        String[][] penonton = new String[4][2];
        String [] menu = {"Input data penonton", "Tampilkan daftar penonton", "Exit"};
        do{
            System.out.println();
            for (int i = 0; i < menu.length; i++) {
            System.out.println((i+1)+". "+menu[i]);
        }
        System.out.print("\nPilih nomor menu : ");
        pilih = sc.nextInt(); sc.nextLine();
        
            switch (pilih) {
                case 1:
                    while (true) {
                    System.out.print("Masukkan nama : ");
                nama = sc.nextLine();
                System.out.print("Masukkan baris : ");
                baris = sc.nextInt(); 
                System.out.print("Masukkan kolom : ");
                kolom = sc.nextInt(); sc.nextLine();
                      
                if((baris> 4 || kolom >2) || (baris<=0 || kolom <=0)){
                    System.out.println("Baris dan kolom tidak tersedia. ulangi input!");
                    continue;
                }else  if (penonton[baris-1][kolom-1] != null) {
                    System.out.println("Kursi sudah terisi. Ulangi input!");
                    continue;
                }else{
                penonton[baris-1][kolom-1] = nama;
                }

               
            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = sc.nextLine();
            if(pilihan.equalsIgnoreCase("n")){
                break;
                }
            }
                break;
                case 2:
                    String print="";
                    System.out.println("\n-- DAFTAR PENONTON --");
            for (int i = 0; i < penonton.length; i++) {
                for (int j = 0; j < penonton[i].length; j++) {
                    if (penonton[i][j] == null) {
                        print ="***";
                         System.out.print("Penonton pada baris ke-"+(i+1)+": "+print);
                    }else{
                         System.out.print("Penonton pada baris ke-"+(i+1)+": :"+penonton[i][j]);
                    }
                    System.out.println();
                }
            }

            //     for (int i = 0; i < penonton.length; i++) { 
            //         System.out.print("Penonton pada baris ke-"+(i+1)+": :"+String.join(", ", penonton[i]));
                    
            //     System.out.println();
            // }
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Menu tidak ada dipilihan");
                    break;
            }        
        }while(pilih != 3);
    }
}
