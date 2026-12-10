package Pertemuan15;

import java.util.Scanner;

public class rekapJamKerja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahPegawai=0;      
        System.out.print("Jumlah Pegawai\t: ");
        jumlahPegawai=sc.nextInt(); sc.nextLine();
        
        String[] nama= new String[jumlahPegawai];
        int [][] jamKerja = new int[jumlahPegawai][5];
        int []total = new int[jumlahPegawai];
        int jamTertinggi=0;
        int hari=0;
        
        
        for (int i = 0; i < jamKerja.length; i++) {
            System.out.print("\nNama pegawai ke-"+(i+1)+": ");
            nama[i] = sc.nextLine(); 
            for (int j = 0; j < jamKerja[i].length; j++) {
                System.out.print("  Jam kerja hari "+(j+1)+": ");
                jamKerja[i][j] = sc.nextInt(); sc.nextLine();

                if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam kerja tidak valid. Ulangi input!");
                    j--;
                    continue;
                }
                total[i] += jamKerja[i][j];
            }  
        
        }

        for (int i = 0; i < jamKerja[0].length; i++) {
            int [] totalPerHari = new int[5];
            for (int j = 0; j < jamKerja.length; j++) {
                totalPerHari[i] += jamKerja[j][i];
            }
            if (totalPerHari[i] > jamTertinggi) {
                    jamTertinggi = totalPerHari[i];
                    hari = i;
                }
        }

        int [] jamTerlama = cariJamTerbanyak(jamKerja);
        String [] statusPegawai = tentukanStatusLembur(total);
        
        System.out.println("\n== Rekap Akhir ==");
        for (int i = 0; i < jamKerja.length; i++) {
            System.out.println((i+1)+". "+nama[i]+" - total: "+total[i]+", terbanyak: "+jamTerlama[i]+", "+statusPegawai[i]);
        }
        System.out.println(" --- Hari tertinggi adalah "+(hari+1)+" ---");
    }

    public static int []cariJamTerbanyak(int [][] jamKerja){
        int jamTerbanyak[] = new int[jamKerja.length];

        for (int a = 0; a < jamKerja.length; a++) {
            for (int j = 0; j < jamKerja[a].length; j++) {
                if (jamKerja[a][j] > jamTerbanyak[a]) {
                    jamTerbanyak[a] = jamKerja[a][j];
        }
            }
        }
        
        return jamTerbanyak;
    }

    public static String [] tentukanStatusLembur(int [] total){
        String []status = new String[total.length];

        for (int i = 0; i < total.length; i++) {
            if (total[i] > 40) {
                status[i] = "LEMBUR";
            }else{
                status[i] = "TIDAK LEMBUR";
            }
        }
        return status;
    }
}