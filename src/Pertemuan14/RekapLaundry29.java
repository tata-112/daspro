package Pertemuan14;

public class RekapLaundry29 {
    public static void main(String[] args) {
        int [][] berat = new int[6][4];
        String [] namaLayanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int [] hargaPerKg= {6000, 8000, 5000, 12000};

        berat = inputData(berat);
        System.out.println("=== Rekap Penjualan Jasa Laundry ===");
        tampilData(berat, namaLayanan, hargaPerKg);
        System.out.println("\n-- Total berat cucian per layanan --");
        int total = totalPerlayanan(berat, namaLayanan);
        int hariTersibuk = hariTersibuk(berat);
        System.out.println("\nTotal cucian terbanyak pada hari "+hariTersibuk);
        System.out.println("\n-- Total pendapatan per laayanan --");
        int totalAkhir = totalAkhir(berat, hargaPerKg, namaLayanan);

    }
    static int[][] inputData(int [][] berat){
        int [][] beratPerHari = {{12, 20, 8, 3},{15, 18, 5, 6},{10, 22, 10, 2},{18, 15, 7, 5},{20, 30, 6, 8},{25, 35, 12 ,10}};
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
    static int hariTersibuk(int [][] beratPerHari){
        int total=0;
        int terbanyak=0;
        int index=0;

        for (int i = 0; i < beratPerHari.length; i++) {
            total=0;
            for (int j = 0; j < beratPerHari[i].length; j++) {
                total += beratPerHari[i][j];
            }
            if (total > terbanyak) {
                terbanyak = total;
                index = i;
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
