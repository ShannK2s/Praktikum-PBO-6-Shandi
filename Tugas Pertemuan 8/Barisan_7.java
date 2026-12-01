package P8;

class DeretAngka {
    int[] barisan;

    DeretAngka(int panjang) {
        barisan = new int[panjang];
    }
}

public class Barisan_7 {
    static void isiBarisan(DeretAngka refObjek) {
        int nilaiAwal = 6;
        for (int i = 0; i < refObjek.barisan.length; i++) {
            refObjek.barisan[i] = nilaiAwal;
            nilaiAwal *= 2;
        }
    }

    public static void main(String[] args) {
        DeretAngka dataBarisan = new DeretAngka(5);

        isiBarisan(dataBarisan);

        System.out.print("Barisan angka: {");
        for (int i = 0; i < dataBarisan.barisan.length; i++) {
            System.out.print(dataBarisan.barisan[i]);
            if (i < dataBarisan.barisan.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}