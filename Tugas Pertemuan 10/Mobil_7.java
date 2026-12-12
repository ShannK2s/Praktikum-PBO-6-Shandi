package P10;

public class Mobil_7 extends Kendaraan_7{
    public String nama;
    public String jenis;

    public Mobil_7(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Mobil ===");
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}