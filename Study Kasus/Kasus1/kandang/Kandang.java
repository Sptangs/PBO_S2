package kandang;

import hewan.Hewan;
import java.util.ArrayList;
import java.util.List;

/**
 * Class: Kandang
 * Merepresentasikan kandang tempat hewan tinggal di kebun binatang.
 * Setiap kandang memiliki kapasitas dan jenis kandang tertentu.
 */
public class Kandang {

    private String idKandang;
    private String namaKandang;
    private String jenisKandang;       // "Savana", "Hutan Hujan", "Kandang Burung", dll.
    private int kapasitasMaksimal;
    private double luasArea;           // dalam meter persegi
    private List<Hewan> daftarHewan;

    public Kandang(String idKandang, String namaKandang,
                   String jenisKandang, int kapasitasMaksimal, double luasArea) {
        this.idKandang = idKandang;
        this.namaKandang = namaKandang;
        this.jenisKandang = jenisKandang;
        this.kapasitasMaksimal = kapasitasMaksimal;
        this.luasArea = luasArea;
        this.daftarHewan = new ArrayList<>();
    }

    /**
     * Menambahkan hewan ke kandang (cek kapasitas terlebih dahulu).
     */
    public boolean tambahHewan(Hewan hewan) {
        if (daftarHewan.size() >= kapasitasMaksimal) {
            System.out.println("⚠️  Kandang " + namaKandang + " sudah penuh! Kapasitas: " + kapasitasMaksimal);
            return false;
        }
        daftarHewan.add(hewan);
        System.out.println("✅ " + hewan.getNama() + " berhasil ditempatkan di kandang " + namaKandang);
        return true;
    }

    /**
     * Mengeluarkan hewan dari kandang.
     */
    public boolean keluarkanHewan(Hewan hewan) {
        if (daftarHewan.remove(hewan)) {
            System.out.println("✅ " + hewan.getNama() + " dipindahkan dari kandang " + namaKandang);
            return true;
        }
        System.out.println("⚠️  Hewan tidak ditemukan di kandang ini.");
        return false;
    }

    /**
     * Menampilkan informasi lengkap kandang beserta isinya.
     */
    public void tampilkanInfo() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("  🏠 KANDANG: " + namaKandang.toUpperCase());
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("  ID Kandang   : " + idKandang);
        System.out.println("  Jenis        : " + jenisKandang);
        System.out.println("  Kapasitas    : " + daftarHewan.size() + "/" + kapasitasMaksimal + " hewan");
        System.out.println("  Luas Area    : " + luasArea + " m²");
        System.out.println("  Isi Kandang  :");
        if (daftarHewan.isEmpty()) {
            System.out.println("    (Kosong)");
        } else {
            for (Hewan h : daftarHewan) {
                System.out.println("    - " + h.getNama() + " (" + h.getKategori() + ")");
            }
        }
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
    }

    // Getters
    public String getIdKandang() { return idKandang; }
    public String getNamaKandang() { return namaKandang; }
    public String getJenisKandang() { return jenisKandang; }
    public int getKapasitasMaksimal() { return kapasitasMaksimal; }
    public double getLuasArea() { return luasArea; }
    public List<Hewan> getDaftarHewan() { return daftarHewan; }
    public int getJumlahHewan() { return daftarHewan.size(); }
    public boolean isMasihAda() { return daftarHewan.size() < kapasitasMaksimal; }
}
