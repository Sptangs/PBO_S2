import java.util.Scanner;

interface MetodePembayaran {
    void prosesPembayaran(double nominal);
    boolean verifikasiPin(String pin);
}

class BankBCA implements MetodePembayaran {
    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Memproses pembayaran Rp" + nominal + " via Virtual Account BCA");
    }

    @Override
    public boolean verifikasiPin(String pin) {
        // simulasi PIN benar = 1234
        return pin.equals("1234");
    }
}

class BankMandiri implements MetodePembayaran {
    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Memproses pembayaran Rp" + nominal + " via Virtual Account Mandiri");
    }

    @Override
    public boolean verifikasiPin(String pin) {
        return pin.equals("5678");
    }
}

// 4. Implementasi GoPay
class GoPay implements MetodePembayaran {
    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Memotong saldo GoPay sebesar Rp" + nominal);
    }

    @Override
    public boolean verifikasiPin(String pin) {
        return pin.equals("1111");
    }
}

// 5. Implementasi OVO
class OVO implements MetodePembayaran {
    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Memotong saldo OVO sebesar Rp" + nominal);
    }

    @Override
    public boolean verifikasiPin(String pin) {
        return pin.equals("2222");
    }
}

// 6. Class Checkout (Polymorphism terjadi di sini)
class Checkout {
    public void bayarSekarang(MetodePembayaran metode, double total, String pin) {
        if (metode.verifikasiPin(pin)) {
            metode.prosesPembayaran(total);
            System.out.println("✅ Pembayaran berhasil!");
        } else {
            System.out.println("❌ PIN salah! Pembayaran gagal.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Checkout checkout = new Checkout();

        System.out.println("=== SISTEM PEMBAYARAN E-COMMERCE ===");
        System.out.println("1. Bank BCA");
        System.out.println("2. Bank Mandiri");
        System.out.println("3. GoPay");
        System.out.println("4. OVO");

        System.out.print("Pilih metode pembayaran: ");
        int pilihan = input.nextInt();

        System.out.print("Masukkan nominal pembayaran: ");
        double total = input.nextDouble();

        System.out.print("Masukkan PIN: ");
        String pin = input.next();

        MetodePembayaran metode = null;
        switch (pilihan) {
            case 1:
                metode = new BankBCA();
                break;
            case 2:
                metode = new BankMandiri();
                break;
            case 3:
                metode = new GoPay();
                break;
            case 4:
                metode = new OVO();
                break;
            default:
                System.out.println("Metode tidak valid!");
                System.exit(0);
        }

        // Proses pembayaran
        checkout.bayarSekarang(metode, total, pin);

        input.close();
    }
}