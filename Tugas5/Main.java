public class Main {
    public static void main(String[] args) {
        DompetDigital dompet = new DompetDigital("Budi");

        dompet.topUp(100000);       // OK → saldo: 100.000
        dompet.bayar(30000);        // OK → saldo: 70.000
        dompet.bayar(200000);       // GAGAL → saldo tidak cukup
        dompet.topUp(-500);         // GAGAL → nominal tidak valid

        // dompet.saldo = 999999;   // ERROR saat compile! Field private.
        
        System.out.println(dompet.getSaldo()); // Cara aman baca saldo
    }
}