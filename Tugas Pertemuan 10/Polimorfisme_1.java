package P10;

class Bentuk{
    public double luas(){
        return 0;
    }
}

class Persegipanjang extends Bentuk{
    private double panjang,lebar;
    
    public Persegipanjang(double panjang, double lebar){
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    @Override
    public double luas(){
        return panjang * lebar;
    }
}

class Bujursangkar extends Bentuk{
    private double sisi;
    
    public Bujursangkar (double sisi){
        this.sisi = sisi;
    }
    
    @Override
    public double luas(){
        return sisi * sisi;
    }
}

class Segitiga extends Bentuk{
    private double alas, tinggi;
    
    public Segitiga(double alas, double tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas(){
        return alas * tinggi;
    }
}

class Lingkaran extends Bentuk{
    private double jarijari;
    
    public Lingkaran(double jarijari){
        this.jarijari = jarijari;
        
    }
    
    @Override
    public double luas(){
        return Math.PI * jarijari * jarijari;
    }
}

public class Polimorfisme_1 {
    public static void main(String[] args) {
        Bentuk[] daftar ={
            new Persegipanjang(10,5),
            new Bujursangkar(6),
            new Segitiga (10,4),
            new Lingkaran (7)
        };    
        
        String[]nama = {"Persegipanjang", "Bujursangkar", "Segitiga", "Lingkaran"};
        
        for (int i = 0; i < daftar.length; i++) {
            System.out.println("Luas : " + nama[i] + " = " + daftar [i].luas());
        }
    }   
}