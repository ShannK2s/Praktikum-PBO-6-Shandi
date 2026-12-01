package P7;

class Civitas {
    String nama;
    String status;

    void tampilInfo() {
        System.out.println("Nama   : " + nama);
        System.out.println("Status : " + status + " (Civitas Akademika Fakultas Teknik)");
        System.out.println("--------------------------------------------------");
    }
}

class Dosen extends Civitas {
    Dosen(String nama) {
        this.nama = nama;
        this.status = "Dosen";
    }
}

class Mahasiswa extends Civitas {
    Mahasiswa(String nama) {
        this.nama = nama;
        this.status = "Mahasiswa";
    }
}

class Staff extends Civitas {
    Staff(String nama) {
        this.nama = nama;
        this.status = "Staff";
    }
}

public class Civitas_Akademika_6 {
    public static void main(String[] args) {
        Dosen dsn = new Dosen("Ai Musrifah");
        Mahasiswa mhs = new Mahasiswa("Muhammad Shandi Suhermawan");
        Staff stf = new Staff("Anothershann");

        dsn.tampilInfo();
        mhs.tampilInfo();
        stf.tampilInfo();
    }
}