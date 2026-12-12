package P10;

abstract class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public abstract void getInfoProduk();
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
        System.out.println("Judul          : " + getJudul());
        System.out.println("Penulis        : " + getPenulis());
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
        System.out.println("Judul          : " + getJudul());
        System.out.println("Penulis        : " + getPenulis());
        System.out.println("Waktu main     : " + waktuMain + " jam");
    }
}

public class SupToAbs_6 {
    public static void main(String[] args) {
        Produk komik = new Komik(192, "Naruto", "Masashi Kishimoto");
        Produk games = new Games(50, "Minecraft", "Markus Persson");

        komik.getInfoProduk();
        System.out.println();
        games.getInfoProduk();
    }
}