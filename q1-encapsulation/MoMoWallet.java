// Name: Walter Oliver Qaurshie
// Student ID: 22488525
// Question 1: Encapsulation

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.00;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // "0\\d{9}" means 0 followed by exactly 9 digits.
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phone number format. Phone number must start with '0' and be followed by exactly 9 digits.");
        }
        if(!isValidPin(pin)) {
            throw new IllegalArgumentException("Invalid PIN format. PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        // balance, withdrawnToday, and transactionCount start by default.
    }
    
    private static boolean isValidPin(String value) {
        return value != null && value.matches("\\d{4}");
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false; // Incorrect PIN
        }
        if (!Double.isFinite(amount) || amount <= 0 || amount > balance || (withdrawnToday + amount) > DAILY_LIMIT) {
            return false; // Invalid withdrawal conditions
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this || !this.pin.equals(pin)) {
            return false; // Invalid recipient or incorrect PIN
        }
        if (!withdraw(amount, pin)) {
            return false; // Withdrawal failed
        }
        return to.deposit(amount); // Deposit to recipient
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin) || !isValidPin(newPin)) {
            return false; // Incorrect old PIN or invalid new PIN
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
