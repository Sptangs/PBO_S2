abstract class EcommercePayment {
    public abstract void prosesPembayaran(double nominal);
    public abstract boolean validasiPin(String pin); 
}

class BankBCA extends EcommercePayment{
    @Override
    public void prosesPembayaran(double nominal) {
        System.out.println("Memproses pembayaran sebesar: " + nominal + " melalui Bank BCA.");
    }

    @Override
    public boolean validasiPin(String pin) {
        return pin.equals("1234");
    }
}

class Gopay extends EcommercePayment{
    @Override
    public void prosesPembayaran(double nominal){
        System.out.println("Memproses pembayaran sebesar: " + nominal + " melalui Gopay.");
    }
    @Override
    public boolean validasiPin(String pin){
        return pin.equals("5678");
    }
}

class Pembayaran{
    private EcommercePayment metodePembayaran;
    public void setMetodePembayaran(EcommercePayment metodePembayaran){
        this.metodePembayaran = metodePembayaran;
    }
    public void melakukanPembayaran(double nominal, String pin){
        if(metodePembayaran.validasiPin(pin)){
            metodePembayaran.prosesPembayaran(nominal);
            System.out.println("Pembayaran berhasil!");
        }else{
            System.out.println("PIN salah. Pembayaran gagal.");
         }
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Pembayaran pembayaran = new Pembayaran();
        
        pembayaran.setMetodePembayaran(new BankBCA());
        pembayaran.melakukanPembayaran(100000, "1234"); 

        pembayaran.setMetodePembayaran(new Gopay());
        pembayaran.melakukanPembayaran(50000, "5678"); 
    }
}

