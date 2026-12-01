package P8;
import java.util.Scanner;

class HitungPangkat {
    double pangkat(double basis, int eksponen) {
        double hasil = 1;
        for (int i = 1; i <= eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}

public class Pangkat_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HitungPangkat obj = new HitungPangkat();

        System.out.print("Masukkan angka basis   : ");
        double basis = input.nextDouble();

        System.out.print("Masukkan angka pangkat : ");
        int eksponen = input.nextInt();

        System.out.println("Hasil " + basis + "^" + eksponen + " = " + obj.pangkat(basis, eksponen));
    }
}