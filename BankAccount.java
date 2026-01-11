import java.io.Serializable;

public abstract class BankAccount implements Serializable {
    private String accountNumber;
    private String accountHolder;
    protected double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount +" Rs");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public abstract void withdraw(double amount);

    public void displayBalance() {
        System.out.println("Account: " + accountNumber + " | Holder: " + accountHolder + " | Balance: " + balance +" Rs");
    }

    
    public String getDetails() {
        return accountNumber + "," + accountHolder + "," + balance;
    }
}