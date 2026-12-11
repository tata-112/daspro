package Pertemuan14;

public class pengunjungKafe29 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung){
        System.out.println("Daftar nama pengunjung");
        // for (int i = 0; i < namaPengunjung.length; i++) {
        //     System.out.println("- "+namaPengunjung[i]);
        // }
        for (String tamu : namaPengunjung) {
            System.out.println("Meja:"+nomorMeja+"- "+tamu);
        }
    }

    public static void main(String[] args) {
        String [] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1, tamu);

        int total = hitungTotalBelanja(1,3,5);

        System.out.println("Total belanja: "+total);
    }

    public static int hitungTotalBelanja(int... harga){
        int total=0;
        for (int i = 0; i < harga.length; i++) {
            total += harga[i];
        }
        return total;
    }
}
