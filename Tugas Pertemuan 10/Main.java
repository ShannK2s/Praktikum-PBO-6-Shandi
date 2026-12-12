package P10;

public class Main {
    public static void main(String[] args) {
        Mobil_7 mobil = new Mobil_7("Sedan", "Toyota Camry", "Mobil penumpang");
        Pesawat_7 pesawat = new Pesawat_7("Jet", "Boeing 737", "Pesawat komersial");
        KapalLaut_7 kapal = new KapalLaut_7("Feri", "KM Sinabung", "Kapal penumpang");

        mobil.informasi();
        System.out.println();
        pesawat.informasi();
        System.out.println();
        kapal.informasi();
    }
}