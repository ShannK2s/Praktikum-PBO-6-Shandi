package P10;

public class KapalLaut_7 extends Kendaraan_7 {
    public String nama;
    public String jenis;

    public KapalLaut_7(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Kapal Laut ===");
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}