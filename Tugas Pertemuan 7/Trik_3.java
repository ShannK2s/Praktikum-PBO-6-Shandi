package P7;
import java.util.Scanner;

public class Trik_3 {

public class Soal3 {
    static int tebakLahir(int bulan, int tanggal) {
        int hitung = (((bulan * 5 + 6) * 4 + 9) * 5) + tanggal;
        int hasilAkhir = hitung - 165;
        return hasilAkhir;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan bulan lahir (1-12)   : ");
        int bulan = input.nextInt();
        
        System.out.print("Masukkan tanggal lahir (1-31) : ");
        int tanggal = input.nextInt();
        
        int hasil = tebakLahir(bulan, tanggal);
        System.out.println("Hasil akhir tebakan (Bulan & Tanggal) = " + hasil);
    }
    }    
}
