interface MetodePembayaran{
    void prosesPembayaran(double nominal);
    boolean validasiPin(String pin);
}

class BankBCA implements MetodePembayaran {
    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Memproses pembayaran sebesar: " + nominal + " melalui Bank BCA.");
    }

    @Override
    public boolean validasiPin(String pin) {
        return pin.equals("1234");
    }
}

class Gopay implements MetodePembayaran {
    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Memproses pembayaran sebesar: " + nominal + " melalui Gopay.");
    }

    @Override
    public boolean validasiPin(String pin) {
        return pin.equals("5678");
    }
}

class Pembayaran {
            private MetodePembayaran metodePembayaran;

    public Pembayaran(MetodePembayaran metodePembayaran) {
        this.metodePembayaran = metodePembayaran;
    }

    public void lakukanPembayaran(double nominal, String pin) {
        if (metodePembayaran.validasiPin(pin)) {
            metodePembayaran.prosesPembayaran(nominal);
            System.out.println("Pembayaran berhasil!");
        } else {
            System.out.println("PIN salah. Pembayaran gagal.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Pembayaran pembayaranBCA = new Pembayaran(new BankBCA());
        pembayaranBCA.lakukanPembayaran(100000, "1234"); 

        Pembayaran pembayaranGopay = new Pembayaran(new Gopay());
        pembayaranGopay.lakukanPembayaran(50000, "1678"); 

    }
}
