package hewan;

/**
 * Abstract Class: MamaliaDarat
 * Turunan dari Hewan — merepresentasikan mamalia yang hidup di daratan.
 * Menambahkan atribut & perilaku khusus mamalia darat.
 */
public abstract class MamaliaDarat extends Hewan {

    private double beratBadan;  // dalam kilogram
    private String habitatAlami;

    public MamaliaDarat(String nama, String asalNegara, int umur,
                        double beratBadan, String habitatAlami) {
        super(nama, asalNegara, umur);
        this.beratBadan = beratBadan;
        this.habitatAlami = habitatAlami;
    }

    /**
     * Cara bergerak khas mamalia darat ini.
     */
    public abstract void bergerak();

    @Override
    public String getKategori() {
        return "🐘 Mamalia Darat";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("  [Mamalia] Berat Badan    : " + beratBadan + " kg");
        System.out.println("  [Mamalia] Habitat Alami  : " + habitatAlami);
        System.out.println();
    }

    // Getters & Setters
    public double getBeratBadan() { return beratBadan; }
    public void setBeratBadan(double beratBadan) { this.beratBadan = beratBadan; }

    public String getHabitatAlami() { return habitatAlami; }
    public void setHabitatAlami(String habitatAlami) { this.habitatAlami = habitatAlami; }
}
