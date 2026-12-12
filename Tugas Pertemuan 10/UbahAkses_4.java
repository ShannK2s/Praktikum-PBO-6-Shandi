package P10;

class Produk {
    protected String judul;      
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("Komik");
        System.out.println("Judul          : " + judul);      
        System.out.println("Penulis        : " + penulis);
        System.out.println("Jumlah halaman : " + jumlahHalaman + " halaman");
    }
}

class Games extends Produk {
    private int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("Games");
        System.out.println("Judul          : " + judul);      
        System.out.println("Penulis        : " + penulis);
        System.out.println("Waktu main     : " + waktuMain + " jam");
    }
}

public class UbahAkses_4 {
    public static void main(String[] args) {
        Komik komik = new Komik(192, "Naruto", "Masashi Kishimoto");
        Games games = new Games(50, "Minecraft", "Markus Persson");

        komik.getInfoProduk();
        System.out.println();
        games.getInfoProduk();
    }
}