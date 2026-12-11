package Pertemuan14;

public class pengunjungKafe29 {
    static void daftarPengunjung(String... namaPengunjung){
        System.out.println("Daftar nama pengunjung");
        // for (int i = 0; i < namaPengunjung.length; i++) {
        //     System.out.println("- "+namaPengunjung[i]);
        // }
        for (String tamu : namaPengunjung) {
            System.out.println("- "+tamu);
        }
    }

    public static void main(String[] args) {
        String [] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
}
