package P9;

class Produk{
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}
 
class Komik extends Produk{
    private int jumlahhalaman;
    public Komik(int jumlahhalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahhalaman = jumlahhalaman;
    }
    
    public void getinfoProduk(){
        System.out.println("Judul Komik : " + judul);
        System.out.println("Penulis Komik : " + penulis);
        System.out.println("Jumlah Halaman : " + jumlahhalaman + "Halaman");
    }
}

class Games extends Produk{
    private int waktumain;
    public Games(int waktumain, String judul, String penulis){
        super(judul, penulis);
        this.waktumain = waktumain;
    }
    
    public void getinfoProduk(){
        System.out.println("Judul game : " + judul);
        System.out.println("Judul penulis : " + penulis);
        System.out.println("Waktu Main: " + waktumain + "Jam");
    }
}


public class Produk_6 {
    public static void main(String[] args) {
        Komik k = new Komik (192, "Kimetsu No Yaiba", "Koyoharu Gotouge");
        Games g = new Games (15, "Resident evil 4 remake", "Matthew Costello");
        
        k.getinfoProduk();
        System.out.println();
        g.getinfoProduk();
        
    }
}
