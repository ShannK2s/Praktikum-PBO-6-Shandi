package P9;

class Hewan{
    protected String nama;

    public Hewan(String nama){
        this.nama = nama;
    }
    
    public void makan (){
        System.out.println(nama + "Sedang makan");
    }
}

class Kucing extends Hewan{
    public Kucing (String nama){
        super(nama);
}

    public String display(){
        return nama;
    }
}

public class Hewan_4 {
    public static void main(String[] args) {
        Kucing k = new Kucing ("Leon");
        k.makan();
        System.out.println("Nama hewan : " + k.display());        
    }
}
