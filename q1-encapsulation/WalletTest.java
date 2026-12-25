// Name: Walter Oliver Qaurshie
// Student ID: 22488525
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        // Create two MoMoWallet objects
        MoMoWallet wallet1 = new MoMoWallet("Quarshie Bernard", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Asamoah Elizabeth", "0559876543", "5678");

        //Display initial wallet information
        System.out.println("INITIAL WALLET INFORMATION:");
        System.out.println(wallet1);
        System.out.println(wallet2);

        // Test deposits
        System.out.println("\nDEPOSIT TESTS:");
        System.out.println("Valid deposit to wallet1: " + wallet1.deposit(1000.00));
        System.out.println("Invalid deposit to wallet2: " + wallet2.deposit(-1000.00));
        System.out.println("Wallet1 balance after deposit: " + wallet1.getBalance());

        // Test withdrawals
        System.out.println("\nWITHDRAWAL TESTS:");
        System.out.println("Withdrawal with incorrect PIN: " + wallet1.withdraw(200.00, "9999"));
        System.out.println("Valid withdrawal: " + wallet1.withdraw(300.00, "1234"));
        System.out.println("Withdrawal exceeding balance: " + wallet1.withdraw(5000.00, "1234"));
        System.out.println("Wallet1 balance after withdrawals: " + wallet1.getBalance());

        // Test transfers
        System.out.println("\nTRANSFER TESTS:");
        System.out.println("Transfer with incorrect PIN: " + wallet1.transfer(wallet2, 100.00, "9999"));
        System.out.println("Valid transfer: " + wallet1.transfer(wallet2, 200.00, "1234"));
        System.out.println("Wallet1 balance after transfer: " + wallet1.getBalance());
        System.out.println("Wallet2 balance after transfer: " + wallet2.getBalance());

        // Test Daily Withdrawal Limit
        System.out.println("\nDAILY WITHDRAWAL LIMIT TESTS:");
        System.out.println("Deposit GHS 6000: " + wallet1.deposit(6000.00));
        System.out.println("Withdrawal exceeding daily limit: " + wallet1.withdraw(4600.00, "1234"));
        System.out.println("Wallet1 balance: " + wallet1.getBalance());

        // Test PIN changes
        System.out.println("\nPIN CHANGE TESTS:");
        System.out.println("Change PIN with incorrect old PIN: " + wallet1.changePin("9999", "4321"));
        System.out.println("Change PIN with correct old PIN: " + wallet1.changePin("1234", "4321"));
        System.out.println("Withdrawal using old PIN: " + wallet1.withdraw(100.00, "1234"));
        System.out.println("Withdrawal using new PIN: " + wallet1.withdraw(100.00, "4321"));

        // Test invalid phone number
        System.out.println("\nINVALID PHONE NUMBER TEST:");
        try {
            MoMoWallet wallet3 = new MoMoWallet("John Mensah", "1234567890", "1234");
            System.out.println(wallet3);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number rejected: " + e.getMessage());
        }

        // Test transaction counts
        System.out.println("\nTRANSACTION COUNT TESTS:");
        System.out.println("Wallet1 transactions: " + wallet1.getTransactionCount());
        System.out.println("Wallet2 transactions: " + wallet2.getTransactionCount());

        // Test invalid PIN format
        System.out.println("\nINVALID PIN TEST:");
        try {
            MoMoWallet wallet4 = new MoMoWallet("Mary Mensah", "0201234567", "12A4");
            System.out.println(wallet4);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN rejected: " + e.getMessage());
        }

        // Test invalid transfers
        System.out.println("\nINVALID TRANSFER TESTS:");
        System.out.println("Transfer to the same wallet: " + wallet1.transfer(wallet1, 50.00, "4321"));
        System.out.println("Transfer to a null wallet: " + wallet1.transfer(null, 50.00, "4321"));

        // Test zero deposit
        System.out.println("\nZERO DEPOSIT TEST:");
        System.out.println("Deposit of zero: " + wallet2.deposit(0.00));

        // Print both wallets at the end
        System.out.println("\nFINAL WALLET INFORMATION:");
        System.out.println(wallet1);
        System.out.println(wallet2);

    }
}
