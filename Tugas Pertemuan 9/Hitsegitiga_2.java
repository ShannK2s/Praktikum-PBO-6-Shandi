package P9;

class Bangun{
    protected double alas;
    protected double tinggi;
}

class Segitiga extends Bangun{
    public Segitiga (double alas, double tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    public double hitungLuas(){
        return 0.5 * alas * tinggi;
    }
    
}


public class Hitsegitiga_2 {
    public static void main(String[] args) {
        Segitiga s = new Segitiga(10,6);
        System.out.println("Alas : 10");
        System.out.println("Tinggi: 6");
        System.out.println("Luas Segitiga : " + s.hitungLuas());
        
        
    }
}
