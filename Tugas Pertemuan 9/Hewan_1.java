package P9;

class Hewan{
    protected String jenis;
    protected String contoh;

    public Hewan(String jenis, String contoh) {
        this.jenis = jenis;
        this.contoh = contoh;
    }
    
    public void tampilJenis(){
        System.out.println("- " + jenis);
    }
    
    public void tampilContoh(){
        System.out.println("- " + jenis + " : " + contoh);
    }
}

    class HewanBerkakiDua extends Hewan{
        public HewanBerkakiDua(){
            super("Hewan Berkaki dua", "yaitu ada Kangguru, Bebek, Ayam");
        }
    }
    class HewanBerkakiEnam extends Hewan{
        public HewanBerkakiEnam(){
            super("Hewan Berkaki enam", "yaitu ada Capung, Nyamuk, Kupu-kupu");
        }
    }
    class HewanBerkakiEmpat extends Hewan{
        public HewanBerkakiEmpat(){
            super("Hewan Berkaki empat", "yaitu ada Sapi, Harimau, Singa");
        }
    }
    class HewanBerkakiDelapan extends Hewan{
        public HewanBerkakiDelapan(){
            super("Hewan Berkaki delapan", "yaitu ada Laba-Laba, Kepiting, Belalang");
        }
    } 


public class Hewan_1 {
    public static void main(String[] args) {
        Hewan[]daftar = {
            new HewanBerkakiDua(),
            new HewanBerkakiEnam(),
            new HewanBerkakiEmpat(),
            new HewanBerkakiDelapan()
        };
        
        System.out.println("Macam-Macam Hewan : ");
        for (Hewan h : daftar){
            h.tampilJenis();
        }
        
        System.out.println("Contoh hewan : ");
        for (Hewan h : daftar){
            h.tampilContoh();
        }
    }
}
