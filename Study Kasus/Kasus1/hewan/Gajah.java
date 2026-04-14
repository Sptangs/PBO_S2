package hewan;

/**
 * Concrete Class: Gajah
 * Turunan dari MamaliaDarat — implementasi konkret seekor gajah.
 */
public class Gajah extends MamaliaDarat {

    private double panjangGading; // dalam cm

    public Gajah(String nama, String asalNegara, int umur,
                 double beratBadan, double panjangGading) {
        super(nama, asalNegara, umur, beratBadan, "Hutan & Sabana");
        this.panjangGading = panjangGading;
    }

    @Override
    public void bersuara() {
        System.out.println("PRROOOTTTT!!! 🐘 (terompet gajah)");
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " berjalan pelan-pelan dengan langkah berat, namun mantap!");
    }

    @Override
    public String getJenisMakanan() {
        return "Rerumputan, daun, & buah (Herbivora)";
    }

    @Override
    public String getJadwalMakan() {
        return "Pagi (06:00), Siang (12:00), Sore (17:00) — 150 kg pakan/hari";
    }

    public double getPanjangGading() { return panjangGading; }
}
