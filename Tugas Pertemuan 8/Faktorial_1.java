package P8;
import java.util.Scanner;

class HitungFaktorial {
    long hitung(int n) {
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Faktorial_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HitungFaktorial obj = new HitungFaktorial();

        System.out.print("Masukkan bilangan: ");
        int angka = input.nextInt();

        System.out.println("Nilai faktorial dari " + angka + "! = " + obj.hitung(angka));
    }
}