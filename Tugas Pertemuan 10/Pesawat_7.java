package P10;

public class Pesawat_7 extends Kendaraan_7 {
    public String nama;
    public String jenis;

    public Pesawat_7(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Pesawat ===");
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}