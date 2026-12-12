package P10;

class Produk{
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
    
    public void getinfoProduk(){
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}

class Komik extends Produk{
    private int jumlahHalaman;
    
    public Komik (int jumlahHalaman, String judul, String penulis){
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }
    
    @Override
    public void getinfoProduk(){
        System.out.println("Komik");
        super.getinfoProduk();
        System.out.println("Jumlah halaman : " + jumlahHalaman + "Halaman");
    }
}

class Games extends Produk{
    private int WaktuMain;
    
    public Games (int WaktuMain, String judul, String penulis){
        super(judul, penulis);
        this.WaktuMain = WaktuMain;
    }
    
    @Override
    public void getinfoProduk(){
        System.out.println("Games");
        super.getinfoProduk();
        System.out.println("Waktu Main : " + WaktuMain + "Jam");
    }
}

public class ProdukOverride_3 {
    public static void main(String[] args) {
        Komik k = new Komik (192, "Kimetsu No Yaiba", "Koyoharu Gotouge");
        Games g = new Games (15, "Resident evil 4 remake", "Matthew Costello");
        
        k.getinfoProduk();
        System.out.println();
        g.getinfoProduk();
    }
}
