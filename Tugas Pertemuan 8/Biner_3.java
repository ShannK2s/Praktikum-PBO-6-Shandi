package P8;
import java.util.Scanner;

class KonversiBiner {
    String keBiner(int desimal) {
        if (desimal == 0) {
            return "0";
        }
        String biner = "";
        int sisa;
        while (desimal > 0) {
            sisa = desimal % 2;
            biner = sisa + biner;
            desimal = desimal / 2;
        }
        return biner;
    }
}

public class Biner_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KonversiBiner kb = new KonversiBiner();

        System.out.print("Masukkan bilangan bulat: ");
        int angka = input.nextInt();

        System.out.println("Bilangan biner = " + kb.keBiner(angka));
    }
}