abstract class Hewan {
    protected String nama;
    protected String jenisMakanan;

    public Hewan(String nama, String jenisMakanan) {
        this.nama = nama;
        this.jenisMakanan = jenisMakanan;
    }

    public abstract void suara();

    public void info() {
        System.out.println("Nama: " + nama + ", Makanan: " + jenisMakanan);
    }
}

class Mamalia extends Hewan {
    public Mamalia(String nama, String jenisMakanan) {
        super(nama, jenisMakanan);
    }

    @Override
    public void suara() {
        System.out.println("Suara mamalia");
    }
}

class Burung extends Hewan {
    public Burung(String nama, String jenisMakanan) {
        super(nama, jenisMakanan);
    }

    @Override
    public void suara() {
        System.out.println("Cuit cuit");
    }
}

class Harimau extends Mamalia {
    public Harimau(String nama) {
        super(nama, "Daging");
    }

    @Override
    public void suara() {
        System.out.println("Roarrr!");
    }
}

class Elang extends Burung {
    public Elang(String nama) {
        super(nama, "Daging");
    }

    @Override
    public void suara() {
        System.out.println("Kiiiik!");
    }
}

class Kandang {
    private String namaKandang;
    private Hewan hewan;

    public Kandang(String namaKandang, Hewan hewan) {
        this.namaKandang = namaKandang;
        this.hewan = hewan;
    }

    public void info() {
        System.out.println("Kandang: " + namaKandang);
        hewan.info();
    }
}

class Petugas {
    private String nama;

    public Petugas(String nama) {
        this.nama = nama;
    }

    public void beriMakan(Hewan h) {
        System.out.println(nama + " memberi makan " + h.jenisMakanan + " kepada " + h.nama);
    }
}

public class Main {
    public static void main(String[] args) {
        Hewan harimau = new Harimau("Si Harimau");
        Hewan elang = new Elang("Si Elang");

        Kandang kandang1 = new Kandang("Kandang A", harimau);
        Kandang kandang2 = new Kandang("Kandang B", elang);

        Petugas petugas = new Petugas("Budi");

        kandang1.info();
        kandang2.info();

        petugas.beriMakan(harimau);
        petugas.beriMakan(elang);

        harimau.suara();
        elang.suara();
    }
}