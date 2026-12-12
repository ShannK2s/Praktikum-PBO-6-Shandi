package P10;

interface Datauniv{
    void tampilkandata();
}

class Universitas implements Datauniv{
    private String nama = "Universitas Suryakencana";
    private String alamat = "Pasir-gede";
    private String telpon = "08123-3210-3123";
    private String provinsi = "Jawabarat";
    private String negara = "Indonesia";
    
    @Override
    public void tampilkandata(){
        System.out.println("DATA UNIVERSITAS");
        System.out.println("Nama Universitas    : " + nama);
        System.out.println("Alamat Universitas  : "  + alamat);
        System.out.println("No telp Universitas : " + telpon);
        System.out.println("Provinsi            : " + provinsi);
        System.out.println("Negara              : " + negara);
    }
}

public class Interface_2 {
    public static void main(String[] args) {
        Datauniv d = new Universitas ();
        d.tampilkandata();
    }
}
