public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {

    }

    public void deposit(double amount) {
        setBalance(this.balance + amount);

    }

    public void withdraw(double amount) {
        setBalance(this.balance + amount);

    }

    public double getBalance() {
        return balance;
    }

    private void setBalance(double balance) {
        if (balance < 0) {
            throw new InsufficientFundsException("Balance cannot be negative");
        }
        this.balance = balance;
    }
}
