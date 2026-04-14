package hewan;

/**
 * Concrete Class: Elang
 * Turunan dari Burung — implementasi konkret burung elang.
 */
public class Elang extends Burung {

    private int ketajamPenglihatan; // kelipatan, mis: 8x lebih tajam dari manusia

    public Elang(String nama, String asalNegara, int umur,
                 double rentangSayap, int ketajamPenglihatan) {
        super(nama, asalNegara, umur, rentangSayap, true);
        this.ketajamPenglihatan = ketajamPenglihatan;
    }

    @Override
    public void bersuara() {
        System.out.println("KREEEK! KREEK! 🦅");
    }

    @Override
    public void terbang() {
        System.out.println(getNama() + " melayang tinggi di angkasa, mengitari area dengan wingsan lebar!");
    }

    @Override
    public String getJenisMakanan() {
        return "Ikan & Tikus kecil (Karnivora)";
    }

    @Override
    public String getJadwalMakan() {
        return "Siang (12:00) — 2 ekor ikan/hari";
    }

    public int getKetajamPenglihatan() { return ketajamPenglihatan; }
}
