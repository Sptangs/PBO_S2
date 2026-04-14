import java.util.Scanner;

class DigitalWallet {

    private double balance;

    public DigitalWallet(double saldoAwal) {
        balance = saldoAwal;
    }

    public void deposit(double jumlah) {
        balance = balance + jumlah;
        System.out.println("Deposit berhasil: " + jumlah);
    }

    public void withdraw(double jumlah) {
        if (jumlah > balance) {
            System.out.println("Saldo tidak cukup");
        } else {
            balance = balance - jumlah;
            System.out.println("Withdraw berhasil: " + jumlah);
        }
    }

    public void showBalance() {
        System.out.println("Saldo sekarang: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        DigitalWallet wallet = new DigitalWallet(1000);

        int pilihan = 0;

        while (pilihan != 4) {

            System.out.println("\n=== DIGITAL WALLET ===");
            System.out.println("1. Lihat Saldo");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();

            if (pilihan == 1) {
                wallet.showBalance();
            } 
            else if (pilihan == 2) {
                System.out.print("Masukkan jumlah deposit: ");
                double uang = input.nextDouble();
                wallet.deposit(uang);
            } 
            else if (pilihan == 3) {
                System.out.print("Masukkan jumlah withdraw: ");
                double uang = input.nextDouble();
                wallet.withdraw(uang);
            } 
            else if (pilihan == 4) {
                System.out.println("Terima kasih telah menggunakan Digital Wallet.");
            } 
            else {
                System.out.println("Pilihan tidak ada.");
            }
        }

        input.close();
    }
}