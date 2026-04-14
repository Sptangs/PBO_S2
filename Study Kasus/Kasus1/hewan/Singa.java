package hewan;

/**
 * Concrete Class: Singa
 * Turunan dari HewanBuas — implementasi konkret seekor singa.
 */
public class Singa extends HewanBuas {

    private String warnaSurai; // khas singa jantan

    public Singa(String nama, String asalNegara, int umur, String warnaSurai) {
        super(nama, asalNegara, umur, "Tinggi", true);
        this.warnaSurai = warnaSurai;
    }

    @Override
    public void bersuara() {
        System.out.println("ROARRR!! 🦁");
    }

    @Override
    public void menyerang() {
        System.out.println(getNama() + " menerkam mangsa dengan cakarnya yang tajam!");
    }

    @Override
    public String getJadwalMakan() {
        return "Pagi (07:00) & Sore (16:00) — 5 kg daging segar/hari";
    }

    public String getWarnaSurai() { return warnaSurai; }
}
