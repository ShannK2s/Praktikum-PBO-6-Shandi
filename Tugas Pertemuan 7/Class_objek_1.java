//Kelas (Class): Cetak biru (blueprint) atau rancangan yang berisi atribut (variabel) 
//               dan perilaku (method), belum memakan memori.
//Objek (Object): Perwujudan nyata (instance) dari sebuah kelas yang sudah memiliki ruang di memori.

package P7;

class Saya {
    String merk; 

    void PunyaMobilGt86() {
        System.out.println("Shann pw nya apa???!" + merk + " GT86!");
    }
}

public class Class_objek_1 {
    public static void main(String[] args) {
        Saya Shann = new Saya();
        Shann.merk = "\nPunya toyota";
        Shann.PunyaMobilGt86();
    }
}