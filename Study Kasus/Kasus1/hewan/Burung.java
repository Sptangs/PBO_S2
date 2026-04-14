package hewan;

/**
 * Abstract Class: Burung
 * Turunan dari Hewan — merepresentasikan semua jenis burung.
 * Menambahkan atribut & perilaku khusus burung.
 */
public abstract class Burung extends Hewan {

    private double rentangSayap; // dalam meter
    private boolean bisaTerbang;

    public Burung(String nama, String asalNegara, int umur,
                  double rentangSayap, boolean bisaTerbang) {
        super(nama, asalNegara, umur);
        this.rentangSayap = rentangSayap;
        this.bisaTerbang = bisaTerbang;
    }

    /**
     * Perilaku terbang — unik tergantung jenis burung.
     */
    public abstract void terbang();

    @Override
    public String getKategori() {
        return "🦅 Burung";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("  [Burung] Rentang Sayap : " + rentangSayap + " meter");
        System.out.println("  [Burung] Bisa Terbang  : " + (bisaTerbang ? "Ya" : "Tidak"));
        System.out.println();
    }

    // Getters & Setters
    public double getRentangSayap() { return rentangSayap; }
    public void setRentangSayap(double rentangSayap) { this.rentangSayap = rentangSayap; }

    public boolean isBisaTerbang() { return bisaTerbang; }
    public void setBisaTerbang(boolean bisaTerbang) { this.bisaTerbang = bisaTerbang; }
}
