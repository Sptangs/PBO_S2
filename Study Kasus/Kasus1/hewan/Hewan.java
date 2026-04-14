package hewan;

/**
 * Abstract Class: Hewan
 * Cetak biru (blueprint) dasar untuk semua hewan di kebun binatang.
 * Menggunakan abstraksi untuk memaksa setiap subclass mengimplementasikan
 * perilaku spesifik mereka sendiri.
 */
public abstract class Hewan {

    // Atribut umum yang dimiliki SEMUA hewan
    private String nama;
    private String asalNegara;
    private int umur;
    private String kondisiKesehatan;

    // Constructor
    public Hewan(String nama, String asalNegara, int umur) {
        this.nama = nama;
        this.asalNegara = asalNegara;
        this.umur = umur;
        this.kondisiKesehatan = "Sehat"; // default
    }

    // =========================================================
    // ABSTRACT METHODS — wajib diimplementasikan oleh subclass
    // =========================================================

    /**
     * Setiap hewan memiliki cara bersuara yang berbeda.
     */
    public abstract void bersuara();

    /**
     * Setiap hewan memiliki jenis makanan yang berbeda.
     */
    public abstract String getJenisMakanan();

    /**
     * Setiap hewan memiliki jadwal makan yang berbeda.
     */
    public abstract String getJadwalMakan();

    /**
     * Mengembalikan kategori hewan (HewanBuas / Burung / MamaliaDarat).
     */
    public abstract String getKategori();

    // =========================================================
    // CONCRETE METHODS — berlaku umum untuk semua hewan
    // =========================================================

    /**
     * Menampilkan informasi lengkap hewan.
     */
    public void tampilkanInfo() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("  🐾 DATA HEWAN: " + nama.toUpperCase());
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("  Kategori       : " + getKategori());
        System.out.println("  Nama           : " + nama);
        System.out.println("  Asal Negara    : " + asalNegara);
        System.out.println("  Umur           : " + umur + " tahun");
        System.out.println("  Kesehatan      : " + kondisiKesehatan);
        System.out.println("  Jenis Makanan  : " + getJenisMakanan());
        System.out.println("  Jadwal Makan   : " + getJadwalMakan());
        System.out.print("  Suara          : ");
        bersuara();
        System.out.println("└─────────────────────────────────────────┘");
    }

    // =========================================================
    // GETTERS & SETTERS
    // =========================================================

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getAsalNegara() { return asalNegara; }
    public void setAsalNegara(String asalNegara) { this.asalNegara = asalNegara; }

    public int getUmur() { return umur; }
    public void setUmur(int umur) { this.umur = umur; }

    public String getKondisiKesehatan() { return kondisiKesehatan; }
    public void setKondisiKesehatan(String kondisiKesehatan) {
        this.kondisiKesehatan = kondisiKesehatan;
    }
}
