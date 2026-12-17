class Account {
    int accNo;
    double initialBalance;
    double currentBalance;
    static int interestRate = 6; // Common annual interest rate (%)

    Account(int accNo, double initialBalance) {
        this.accNo = accNo;
        this.initialBalance = initialBalance;
        this.currentBalance = initialBalance;
    }

    // Revise the common interest rate (e.g., pass -2 to change 6% -> 4%)
    static void adjustInterestRate(int rateChange) {
        interestRate = interestRate + rateChange;
    }

    // Calculate interest on the initial balance without needing an extra Account object
    static double calculateInterestOnInitial(Account account) {
        return (account.initialBalance * interestRate) / 100.0;
    }

    void showInterestSummary() {
        double interestAmount = calculateInterestOnInitial(this);
        System.out.println(
            "Acc No: " + accNo +
            " | Initial Balance: " + initialBalance +
            " | Current Balance: " + currentBalance +
            " | Rate: " + interestRate + "%" +
            " | Interest (on initial): " + interestAmount
        );
    }

    void applyInterestToCurrentBalance() {
        double interestAmount = calculateInterestOnInitial(this);
        currentBalance += interestAmount;
        System.out.println("Applied " + interestAmount + " to Acc No " + accNo + ". New Balance: " + currentBalance);
    }
}

public class BankInterest {
    public static void main(String[] args) {
        Account a1 = new Account(1, 1000);
        Account a2 = new Account(2, 2000);

        // 1. Initial interest calculation at 6%
        a1.showInterestSummary(); // Interest = 60.0
        a2.showInterestSummary(); // Interest = 120.0

        // 2. Revise interest rate by -2 (6% -> 4%)
        Account.adjustInterestRate(-2);
        System.out.println("\n--- After changing interest rate by -2 (now 4%) ---");

        // Still calculates on initialBalance (1000 and 2000)
        a1.showInterestSummary(); // Interest = 40.0
        a2.showInterestSummary(); // Interest = 80.0

        // Direct static call without creating an extra Account object
        System.out.println("Direct static interest for Account 1: " + Account.calculateInterestOnInitial(a1));
    }
}