import hewan.*;
import kandang.Kandang;
import petugas.Petugas;

/**
 * ============================================================
 *  KASUS 1 — SISTEM KEBUN BINATANG
 *  Konsep PBO: Class Identification, Abstraction & Inheritance
 * ============================================================
 *
 *  Hierarki Kelas:
 *
 *  Hewan (Abstract)
 *  ├── HewanBuas (Abstract)
 *  │   ├── Singa              ← Concrete
 *  │   └── HarimauBenggala   ← Concrete
 *  ├── Burung (Abstract)
 *  │   ├── Elang              ← Concrete
 *  │   └── Kakatua            ← Concrete
 *  └── MamaliaDarat (Abstract)
 *      ├── Gajah              ← Concrete
 *      └── Jerapah            ← Concrete
 *
 *  Kandang  — menampung hewan
 *  Petugas  — merawat hewan
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║     🦁 SISTEM KEBUN BINATANG NUSANTARA ZOO 🐘    ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        // ─────────────────────────────────────────
        // 1. MEMBUAT OBJEK HEWAN (Instantiasi)
        // ─────────────────────────────────────────
        System.out.println("═══ [1] PENDATAAN HEWAN ═══");

        Singa simba = new Singa("Simba", "Afrika Selatan", 5, "Hitam kecoklatan");
        HarimauBenggala sultan = new HarimauBenggala("Sultan", "India", 3, "Loreng hitam-oranye");
        Elang rajawali = new Elang("Rajawali", "Indonesia", 2, 1.8, 8);
        Kakatua coco = new Kakatua("Coco", "Australia", 4, 0.5, true, "Putih");
        Gajah dumbo = new Gajah("Dumbo", "Thailand", 10, 4500.0, 80.0);
        Jerapah jojo = new Jerapah("Jojo", "Kenya", 7, 800.0, 2.5);

        // Tampilkan semua info hewan
        simba.tampilkanInfo();
        sultan.tampilkanInfo();
        rajawali.tampilkanInfo();
        coco.tampilkanInfo();
        dumbo.tampilkanInfo();
        jojo.tampilkanInfo();

        // ─────────────────────────────────────────
        // 2. MEMBUAT KANDANG
        // ─────────────────────────────────────────
        System.out.println("═══ [2] DATA KANDANG ═══\n");

        Kandang kandangPredator = new Kandang("K001", "Zona Predator",
                "Kandang Baja Bermoat", 3, 500.0);
        Kandang kandangBurung = new Kandang("K002", "Aviary Nusantara",
                "Sangkar Terbuka Besar", 5, 200.0);
        Kandang kandangSavana = new Kandang("K003", "Padang Savana",
                "Padang Terbuka", 4, 2000.0);

        // Tempatkan hewan ke kandang
        System.out.println("--- Menempatkan Hewan ke Kandang ---");
        kandangPredator.tambahHewan(simba);
        kandangPredator.tambahHewan(sultan);
        kandangBurung.tambahHewan(rajawali);
        kandangBurung.tambahHewan(coco);
        kandangSavana.tambahHewan(dumbo);
        kandangSavana.tambahHewan(jojo);
        System.out.println();

        // Tampilkan info kandang
        kandangPredator.tampilkanInfo();
        kandangBurung.tampilkanInfo();
        kandangSavana.tampilkanInfo();

        // ─────────────────────────────────────────
        // 3. MEMBUAT PETUGAS
        // ─────────────────────────────────────────
        System.out.println("═══ [3] DATA PETUGAS ═══\n");

        Petugas budi = new Petugas("P001", "Budi Santoso",
                "Keeper Predator", "Hewan Buas", "081234567890");
        Petugas sari = new Petugas("P002", "Sari Dewi",
                "Keeper Aviari", "Burung", "081298765432");
        Petugas andi = new Petugas("P003", "Andi Prasetyo",
                "Keeper Savana", "Mamalia Darat", "087654321098");

        // Tugaskan hewan ke petugas
        budi.tugaskanHewan(simba);
        budi.tugaskanHewan(sultan);
        sari.tugaskanHewan(rajawali);
        sari.tugaskanHewan(coco);
        andi.tugaskanHewan(dumbo);
        andi.tugaskanHewan(jojo);
        System.out.println();

        // Tampilkan profil petugas
        budi.tampilkanProfil();
        sari.tampilkanProfil();
        andi.tampilkanProfil();

        // ─────────────────────────────────────────
        // 4. SIMULASI OPERASIONAL HARIAN
        // ─────────────────────────────────────────
        System.out.println("═══ [4] SIMULASI JADWAL HARIAN ═══\n");

        System.out.println("--- Jadwal Pemberian Makan ---");
        budi.beriMakan();
        sari.beriMakan();
        andi.beriMakan();

        System.out.println("--- Pemeriksaan Kesehatan ---");
        // Ubah status kesehatan salah satu hewan dulu untuk variasi
        sultan.setKondisiKesehatan("Dalam Pemantauan (flu ringan)");
        budi.periksaKesehatan();
        sari.periksaKesehatan();
        andi.periksaKesehatan();

        // ─────────────────────────────────────────
        // 5. DEMONSTRASI POLIMORFISME
        //    (Semua hewan dipanggil lewat tipe Hewan)
        // ─────────────────────────────────────────
        System.out.println("═══ [5] DEMONSTRASI: SEMUA HEWAN BERSUARA ═══\n");

        Hewan[] semuaHewan = {simba, sultan, rajawali, coco, dumbo, jojo};
        for (Hewan h : semuaHewan) {
            System.out.print("  " + h.getNama() + " (" + h.getKategori() + ") bersuara: ");
            h.bersuara();
        }

        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║     ✅ Sistem Kebun Binatang Berjalan Rapi!      ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
    }
}
