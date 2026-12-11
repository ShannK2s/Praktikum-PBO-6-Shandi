package P9;

class Kubus{
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }
    
    public double getSisi(){
        return sisi;
    }

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }
    
    public double hitungVolume(){
        return sisi * sisi * sisi;
    }
    
    
    
}

public class Vkubus_3 {
    public static void main(String[] args) {
        Kubus b = new Kubus (5);
        System.out.println("sisi Kubus : " + b.getSisi());
        System.out.println("Volume kubus : " + b.hitungVolume());
    }
}
