package Pertemuan13;

import java.util.Scanner;

public class Tugas_29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SURVEY KEPUASAN PELANGGAN ===");
        int [][] hasilSurvey= new int[10][6];
    
        int totalPertanyaan=0;
        int totalSemua=0;    
        for (int i = 0; i < hasilSurvey.length; i++) {
           System.out.println("\n-- Responden ke-"+(i+1)+" --");
           for (int j = 0; j < hasilSurvey[i].length; j++) {
            do{
            System.out.print("\tPertanyaan ke-"+(j+1)+" (1-5)\t: ");
            hasilSurvey[i][j] = sc.nextInt();

            if (((hasilSurvey[i][j]) > (hasilSurvey[j].length-1)) || (hasilSurvey[i][j]<=0)) {
                System.out.println("Skor nilai hanya dalam rentang 1-5. Ulangi input!");
                continue;
            }
            totalPertanyaan += hasilSurvey[i][j];
            totalSemua += hasilSurvey[i][j];
        }while(hasilSurvey[i][j] > (hasilSurvey[j].length-1));
    }     
       System.out.println("Rata-rata responden ke-"+(i+1)+"\t: "+((double)totalPertanyaan/hasilSurvey[i].length));
       totalPertanyaan=0;
        }
        System.out.println("\n ====================================================");
        System.out.println("\n  RATA-RATA SETIAP PERTANYAAN");
        for (int i = 0; i < hasilSurvey[0].length; i++) {
            int totalResponden=0;
            for (int j = 0; j < hasilSurvey.length; j++) {
                totalResponden += hasilSurvey[j][i];
            }
            System.out.println("Rata-rata pertanyaan ke-"+(i+1)+"\t: "+((double)totalResponden/hasilSurvey[i].length));
        }
        System.out.println("\n  RATA-RATA AKHIR");
        System.out.println("Rata-rata total hasil survey\t: "+((double)totalSemua/hasilSurvey[0].length));
       
    }
}
