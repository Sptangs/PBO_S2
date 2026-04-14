package hewan;

/**
 * Concrete Class: Kakatua
 * Turunan dari Burung — implementasi konkret burung kakatua.
 */
public class Kakatua extends Burung {

    private boolean bisaMeniru; // kemampuan meniru suara manusia
    private String warnaBulu;

    public Kakatua(String nama, String asalNegara, int umur,
                   double rentangSayap, boolean bisaMeniru, String warnaBulu) {
        super(nama, asalNegara, umur, rentangSayap, true);
        this.bisaMeniru = bisaMeniru;
        this.warnaBulu = warnaBulu;
    }

    @Override
    public void bersuara() {
        if (bisaMeniru) {
            System.out.println("Halooo! Siapa nama kamu? 🦜 (meniru suara manusia)");
        } else {
            System.out.println("KWAK KWAK KWAK! 🦜");
        }
    }

    @Override
    public void terbang() {
        System.out.println(getNama() + " terbang dengan gesit di antara dahan pohon sambil berceloteh!");
    }

    @Override
    public String getJenisMakanan() {
        return "Buah-buahan & Biji-bijian (Herbivora)";
    }

    @Override
    public String getJadwalMakan() {
        return "Pagi (07:30) & Siang (13:00) — campuran buah & biji";
    }

    public boolean isBisaMeniru() { return bisaMeniru; }
    public String getWarnaBulu() { return warnaBulu; }
}
