package petugas;

import hewan.Hewan;
import java.util.ArrayList;
import java.util.List;

/**
 * Class: Petugas
 * Merepresentasikan petugas/keeper yang merawat hewan di kebun binatang.
 * Setiap petugas memiliki spesialisasi dan bertanggung jawab atas hewan tertentu.
 */
public class Petugas {

    private String idPetugas;
    private String namaPetugas;
    private String jabatan;           // "Keeper", "Dokter Hewan", "Supervisor"
    private String spesialisasi;      // kategori hewan yang dirawat
    private String noTelepon;
    private List<Hewan> hewanTanggungJawab;

    public Petugas(String idPetugas, String namaPetugas,
                   String jabatan, String spesialisasi, String noTelepon) {
        this.idPetugas = idPetugas;
        this.namaPetugas = namaPetugas;
        this.jabatan = jabatan;
        this.spesialisasi = spesialisasi;
        this.noTelepon = noTelepon;
        this.hewanTanggungJawab = new ArrayList<>();
    }

    /**
     * Menugaskan petugas untuk merawat seekor hewan.
     */
    public void tugaskanHewan(Hewan hewan) {
        hewanTanggungJawab.add(hewan);
        System.out.println("📋 " + namaPetugas + " ditugaskan merawat: " + hewan.getNama());
    }

    /**
     * Simulasi memberi makan seluruh hewan yang menjadi tanggung jawabnya.
     */
    public void beriMakan() {
        System.out.println("🍖 " + namaPetugas + " sedang memberi makan semua hewan yang dirawatnya:");
        if (hewanTanggungJawab.isEmpty()) {
            System.out.println("   (Belum ada hewan yang ditugaskan)");
        } else {
            for (Hewan h : hewanTanggungJawab) {
                System.out.println("   ✓ Memberi makan " + h.getNama()
                        + " | Jadwal: " + h.getJadwalMakan());
            }
        }
        System.out.println();
    }

    /**
     * Simulasi pemeriksaan kesehatan seluruh hewan.
     */
    public void periksaKesehatan() {
        System.out.println("🏥 " + namaPetugas + " memeriksa kesehatan hewan:");
        if (hewanTanggungJawab.isEmpty()) {
            System.out.println("   (Belum ada hewan yang ditugaskan)");
        } else {
            for (Hewan h : hewanTanggungJawab) {
                System.out.println("   🔍 " + h.getNama() + " — Status: " + h.getKondisiKesehatan());
            }
        }
        System.out.println();
    }

    /**
     * Menampilkan profil lengkap petugas.
     */
    public void tampilkanProfil() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("  👤 PETUGAS: " + namaPetugas.toUpperCase());
        System.out.println("├─────────────────────────────────────────┤");
        System.out.println("  ID Petugas    : " + idPetugas);
        System.out.println("  Jabatan       : " + jabatan);
        System.out.println("  Spesialisasi  : " + spesialisasi);
        System.out.println("  No. Telepon   : " + noTelepon);
        System.out.println("  Tanggung Jawab: " + hewanTanggungJawab.size() + " hewan");
        for (Hewan h : hewanTanggungJawab) {
            System.out.println("    → " + h.getNama());
        }
        System.out.println("└─────────────────────────────────────────┘");
        System.out.println();
    }

    // Getters
    public String getIdPetugas() { return idPetugas; }
    public String getNamaPetugas() { return namaPetugas; }
    public String getJabatan() { return jabatan; }
    public String getSpesialisasi() { return spesialisasi; }
    public String getNoTelepon() { return noTelepon; }
    public List<Hewan> getHewanTanggungJawab() { return hewanTanggungJawab; }
}
