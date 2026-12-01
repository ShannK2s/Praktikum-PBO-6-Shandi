package P8;
class Kasir {
    double hargaBarang;
    int jumlahBarang;
    double diskon;
    double totalHarga;

    Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
        this.totalHarga = hargaBarang;
    }

    Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
        this.totalHarga = hargaBarang * jumlahBarang;
    }

    Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
        double kotor = hargaBarang * jumlahBarang;
        this.totalHarga = kotor - (kotor * (diskon / 100));
    }

    void tampilStruk() {
        System.out.println("Harga Satuan : Rp " + hargaBarang);
        System.out.println("Jumlah       : " + jumlahBarang);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total Bayar  : Rp " + totalHarga);
        System.out.println("------------------------------------");
    }
}

public class Kasir_4 {
    public static void main(String[] args) {
        Kasir transaksi1 = new Kasir(15000);
        Kasir transaksi2 = new Kasir(15000, 3);
        Kasir transaksi3 = new Kasir(15000, 3, 10);

        transaksi1.tampilStruk();
        transaksi2.tampilStruk();
        transaksi3.tampilStruk();
    }
}