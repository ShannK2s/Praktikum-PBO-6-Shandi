package P7;

import java.util.Scanner;

public class HitKel_2 {
    static double hitungKeliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan panjang : ");
        double p = input.nextDouble();
        
        System.out.print("Masukkan lebar   : ");
        double l = input.nextDouble();
        
        double keliling = hitungKeliling(p, l);
        System.out.println("Keliling Persegi Panjang = " + keliling);
    }
}