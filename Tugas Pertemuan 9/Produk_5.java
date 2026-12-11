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
        public Komik(String judul, String penulis) {
            super(judul, penulis);
        }
        
        
    public void getinfoProduk(){
        System.out.println("Komik");
        System.out.println("Judul Buku : " + judul);
        System.out.println("Penulis Buku : " + penulis);
    }
 }

    class Games extends Produk{
        public Games(String judul, String penulis) {
            super(judul, penulis);
        }

    public void getinfoProduk(){
        System.out.println("Games");
        System.out.println("Judul Game :" + judul);
        System.out.println("Penulis Game :" + penulis);
        
    }
}
        


public class Produk_5 {
    public static void main(String[] args) {
        Komik k = new Komik ("Jujutsu Kaisen", "Gege Akutami" );
        Games g = new Games ("Resident evil requiem", "Haris orkin" );
        
        k.getinfoProduk();
        System.out.println();
        g.getinfoProduk();
        
    }
}
