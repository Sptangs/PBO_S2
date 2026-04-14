package hewan;

/**
 * Abstract Class: HewanBuas
 * Turunan dari Hewan — merepresentasikan hewan predator/buas.
 * Menambahkan atribut & perilaku khusus hewan buas.
 */
public abstract class HewanBuas extends Hewan {

    private String tingkatBahaya;   // rendah, sedang, tinggi
    private boolean statusLiar;     // apakah masih bersifat liar

    public HewanBuas(String nama, String asalNegara, int umur,
                     String tingkatBahaya, boolean statusLiar) {
        super(nama, asalNegara, umur);
        this.tingkatBahaya = tingkatBahaya;
        this.statusLiar = statusLiar;
    }

    /**
     * Perilaku menyerang — unik untuk setiap hewan buas.
     */
    public abstract void menyerang();

    /**
     * Semua hewan buas adalah karnivora.
     */
    @Override
    public String getJenisMakanan() {
        return "Daging (Karnivora)";
    }

    @Override
    public String getKategori() {
        return "🦁 Hewan Buas";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("  [Hewan Buas] Tingkat Bahaya : " + tingkatBahaya);
        System.out.println("  [Hewan Buas] Status Liar    : " + (statusLiar ? "Ya" : "Sudah Jinak"));
        System.out.println();
    }

    // Getters & Setters
    public String getTingkatBahaya() { return tingkatBahaya; }
    public void setTingkatBahaya(String tingkatBahaya) { this.tingkatBahaya = tingkatBahaya; }

    public boolean isStatusLiar() { return statusLiar; }
    public void setStatusLiar(boolean statusLiar) { this.statusLiar = statusLiar; }
}
