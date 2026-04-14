public class DompetDigital {
    private String namaUser;
    private double saldo;

    public DompetDigital(String namaUser) {
        this.namaUser = namaUser;
        this.saldo = 0;  
    }

    public void topUp(double nominal) {
        if (nominal > 0) {
            saldo += nominal;
            System.out.println("Top up Rp" + nominal + " berhasil! Saldo: Rp" + saldo);
        } else {
            System.out.println("Nominal tidak valid! Harus lebih dari 0.");
        }
    }
    public void bayar(double harga) {
        if (harga <= 0) {
            System.out.println("Nominal pembayaran tidak valid!");
        } else if (saldo >= harga) {
            saldo -= harga;
            System.out.println("Pembayaran Rp" + harga + " berhasil! Saldo: Rp" + saldo);
        } else {
            System.out.println("Saldo tidak mencukupi! Saldo: Rp" + saldo);
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNamaUser() {
        return namaUser;
    }
}