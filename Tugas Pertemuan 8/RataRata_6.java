package P8;
class HasilRata {
    double rataRata;

    HasilRata(double rataRata) {
        this.rataRata = rataRata;
    }
}

class PengolahNilai {
    double[] daftarNilai;

    PengolahNilai(double... nilai) {
        this.daftarNilai = nilai;
    }

    HasilRata hitungRataRata() {
        double total = 0;
        for (double n : daftarNilai) {
            total += n;
        }
        double rata = total / daftarNilai.length;
        return new HasilRata(rata);
    }
}

public class RataRata_6 {
    public static void main(String[] args) {
        PengolahNilai data = new PengolahNilai(80, 85, 90, 75, 95);
        HasilRata hasil = data.hitungRataRata();

        System.out.println("Rata-rata nilai = " + hasil.rataRata);
    }
}