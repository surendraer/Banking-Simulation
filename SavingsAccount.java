public class SavingsAccount extends BankAccount {
    private double interestRate = 0.05;

    public SavingsAccount(String accNum, String holder, double bal) {
        super(accNum, holder, bal);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= 500) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount +" Rs");
        } else {
            System.out.println("Insufficient funds! Minimum balance of 500 Rs required.");
        }
    }
    
    public void addInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest added: " + interest +" Rs");
    }
}