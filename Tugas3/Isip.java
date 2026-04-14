// Interface (Abstraksi)
interface MetodePembayaran {
    void bayar();
}

// Implementasi 1
class QRIS implements MetodePembayaran {
    @Override
    public void bayar() {
        System.out.println("Bayar menggunakan QRIS");
    }
}

// Implementasi 2
class TransferBank implements MetodePembayaran {
    @Override
    public void bayar() {
        System.out.println("Bayar menggunakan Transfer Bank");
    }
}

// Implementasi 3
class EWallet implements MetodePembayaran {
    @Override
    public void bayar() {
        System.out.println("Bayar menggunakan E-Wallet");
    }
}

// Bagian Utama (High-Level Module)
class Checkout {
    private MetodePembayaran metode;

    // Constructor Injection
    public Checkout(MetodePembayaran metode) {
        this.metode = metode;
    }

    public void prosesPembayaran() {
        System.out.println("Memproses pembayaran...");
        metode.bayar();
        System.out.println("Pembayaran selesai\n");
    }
}

public class Main {
    public static void main(String[] args) {

        // Pilih metode pembayaran
        MetodePembayaran metode = new QRIS();

        // Kirim ke Checkout
        Checkout checkout = new Checkout(metode);

        // Jalankan
        checkout.prosesPembayaran();
    }
}