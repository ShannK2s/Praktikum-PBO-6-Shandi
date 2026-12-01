package P7;

import java.util.Scanner;

public class Rekursif_5 {
    static int hitungFaktorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * hitungFaktorial(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan faktorial: ");
        int angka = input.nextInt();
        
        System.out.println("Hasil " + angka + "! = " + hitungFaktorial(angka));
    }
}