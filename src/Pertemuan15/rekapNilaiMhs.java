package Pertemuan15;

import java.util.Scanner;

public class rekapNilaiMhs {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nama="";
        String [] nilai = {"Kuis", "UTS", "UAS"};
        int [] inputNilai = new int[3];
        int [] nilaiTugas = new int[5];
        int totalTugas=0;
        String tambah="";
        int jmlMhs = 1;
        int jmlLulus=0;
        int jmlTdkLulus=0;

        do{
        System.out.print("Nama mahasiswa\t: ");
        nama = sc.nextLine(); 
        for (int i = 0; i < inputNilai.length; i++) {
            System.out.print("Nilai "+nilai[i]+": ");
            inputNilai[i] = sc.nextInt(); sc.nextLine();
            if (inputNilai[i]<0 || inputNilai[i]>100) {
                System.out.println("Nilai hanya 0-100. Ulangi input!");
                i--;
                continue;
            }
        }      
        
        for (int i = 0; i < nilaiTugas.length; i++) {
            System.out.print("Nilai tugas "+(i+1)+": ");
            nilaiTugas[i] = sc.nextInt(); sc.nextLine();
            if (nilaiTugas[i]<0 || nilaiTugas[i]>100) {
                System.out.println("Nilai hanya 0-100. Ulangi input!");
                i--;
                continue;
            }
            totalTugas += nilaiTugas[i];
        }

        
        double nilaiAkhir = hitungNilaiAkhir(inputNilai, totalTugas, nilaiTugas);
        String statusNA = tentukanStatus(nilaiAkhir);
        if (statusNA == "LULUS") {
            jmlLulus++;
        }else if(statusNA == "TIDAK LULUS"){
            jmlTdkLulus++;
        }
        System.out.println("Nilai akhir mahasiswa "+nama+": "+nilaiAkhir);
        System.out.println("Status Kelulusan\t: "+statusNA);

        System.out.print("\nTambah Mahasiswa (y/n) : ");
        tambah = sc.nextLine();
        if (tambah.equalsIgnoreCase("y")) {
            jmlMhs++;
        }
    }while(tambah.equalsIgnoreCase("y"));
       
    System.out.println("== Rekap Akhir ==");
    System.out.println("Jumlah Mahasiswa\t: "+jmlMhs);
    System.out.println("Jumlah Lulus\t: "+jmlLulus);
    System.out.println("Jumlah Tidak Lulus\t: "+jmlTdkLulus);
    }

    public static double hitungNilaiAkhir(int [] inputNilai, int totalTugas, int [] nilaiTugas){
        double nilaiAkhir = 0;

        nilaiAkhir = (double)(inputNilai[0]*0.35)+(inputNilai[1]*0.15)+(inputNilai[2]*0.3)+(((double)totalTugas/nilaiTugas.length)*0.2);

        return nilaiAkhir;
    }

    public static String tentukanStatus(double nilaiAkhir){
        String status;

        if(nilaiAkhir > 50){
            status = "LULUS";
        }else{
            status = "TIDAK LULUS";
        }
        return status;
    }
}
