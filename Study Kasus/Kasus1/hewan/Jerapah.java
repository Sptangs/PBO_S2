package hewan;

/**
 * Concrete Class: Jerapah
 * Turunan dari MamaliaDarat — implementasi konkret seekor jerapah.
 */
public class Jerapah extends MamaliaDarat {

    private double tinggiLeher; // dalam meter

    public Jerapah(String nama, String asalNegara, int umur,
                   double beratBadan, double tinggiLeher) {
        super(nama, asalNegara, umur, beratBadan, "Sabana Afrika");
        this.tinggiLeher = tinggiLeher;
    }

    @Override
    public void bersuara() {
        System.out.println("*suara dengkuran pelan...* 🦒 (jerapah jarang bersuara keras)");
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " berjalan dengan anggun, mengayunkan lehernya yang panjang!");
    }

    @Override
    public String getJenisMakanan() {
        return "Daun akasia & dedaunan pohon tinggi (Herbivora)";
    }

    @Override
    public String getJadwalMakan() {
        return "Sepanjang hari (merumput 16-20 jam) — 34 kg daun/hari";
    }

    public double getTinggiLeher() { return tinggiLeher; }
}
