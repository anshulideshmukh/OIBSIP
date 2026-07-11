public class Account {

    private String userId;
    private String pin;
    private double balance;

    // Constructor
    public Account(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    // Getter for User ID
    public String getUserId() {
        return userId;
    }

    // Check PIN
    public boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    // Get Balance
    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Withdraw
    public boolean withdraw(double amount) {

        if (amount <= balance && amount > 0) {

            balance -= amount;

            return true;
        }

        return false;
    }

    // Transfer
    public boolean transfer(Account receiver, double amount) {

        if (withdraw(amount)) {

            receiver.deposit(amount);

            return true;
        }

        return false;
    }
}