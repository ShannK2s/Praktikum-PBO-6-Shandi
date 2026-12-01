package P8;
class PersegiPanjang {
    double panjang;
    double lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double hitungLuas() {
        return panjang * lebar;
    }
}

class HitungBidang {
    // Method menerima dua objek PersegiPanjang sebagai parameter
    double hitungLuasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }
}

public class LuasHitam_5 {
    public static void main(String[] args) {
        PersegiPanjang bidangLuar = new PersegiPanjang(10, 5);
        PersegiPanjang bidangDalam = new PersegiPanjang(8, 4);

        HitungBidang kalkulator = new HitungBidang();
        double luasHitam = kalkulator.hitungLuasHitam(bidangLuar, bidangDalam);

        System.out.println("Luas bidang luar  = " + bidangLuar.hitungLuas());
        System.out.println("Luas bidang dalam = " + bidangDalam.hitungLuas());
        System.out.println("Luas bidang hitam = " + luasHitam);
    }
}