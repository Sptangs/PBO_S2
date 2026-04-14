package hewan;

/**
 * Concrete Class: HarimauBenggala
 * Turunan dari HewanBuas — implementasi konkret harimau benggala.
 */
public class HarimauBenggala extends HewanBuas {

    private String polaMotif; // corak loreng

    public HarimauBenggala(String nama, String asalNegara, int umur, String polaMotif) {
        super(nama, asalNegara, umur, "Sangat Tinggi", true);
        this.polaMotif = polaMotif;
    }

    @Override
    public void bersuara() {
        System.out.println("GRRRR... RAWR!! 🐯");
    }

    @Override
    public void menyerang() {
        System.out.println(getNama() + " melompat dari semak dan menerkam dengan kecepatan tinggi!");
    }

    @Override
    public String getJadwalMakan() {
        return "Pagi (08:00) & Malam (17:30) — 7 kg daging/hari";
    }

    public String getPolaMotif() { return polaMotif; }
}
