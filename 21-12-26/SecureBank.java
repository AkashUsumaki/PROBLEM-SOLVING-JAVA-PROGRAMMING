abstract class BankAccount {
    final String accountNumber;
    protected double balance;

    static final double MIN_BALANCE = 1000.0;

    BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited ₹" + amount + " into " + accountNumber);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public abstract void withdraw(double amount);

  public final void displayBalance() {
        System.out.println("Account [" + accountNumber + "] Balance: ₹" + balance);
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings Withdrawal: ₹" + amount + " successful.");
        } else {
            System.out.println("Savings Withdrawal Failed: Minimum balance of ₹" + MIN_BALANCE + " must be maintained.");
        }
    }
}
class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 5000.0;

    CurrentAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
    }

    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= -OVERDRAFT_LIMIT) {
            balance -= amount;
            System.out.println("Current Withdrawal: ₹" + amount + " successful.");
        } else {
            System.out.println("Current Withdrawal Failed: Exceeds overdraft limit of ₹" + OVERDRAFT_LIMIT + ".");
        }
    }
}

public class SecureBank {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount("SAV-1001", 3000.0);
        BankAccount current = new CurrentAccount("CUR-2001", 2000.0);

        System.out.println("--- Savings Account ---");
        savings.displayBalance();
        savings.deposit(1000.0);
        savings.withdraw(2500.0); 
        savings.withdraw(1000.0); 
        savings.displayBalance();

        System.out.println("\n--- Current Account ---");
        current.displayBalance();
        current.deposit(500.0);
        current.withdraw(6000.0); 
        current.withdraw(2000.0); 
        current.displayBalance();
    }
}