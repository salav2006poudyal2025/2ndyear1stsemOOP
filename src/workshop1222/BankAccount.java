package workshop1222;

public class BankAccount {

    private double balance = 0.0;

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Withdraw method
    // Returns true if withdrawal succeeds, false if it fails
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }
}
