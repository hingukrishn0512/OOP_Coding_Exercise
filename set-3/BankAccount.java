class BankAccount {
    String accountHolderName;
    double balance;
    static double interestRate = 5; // same for all

    BankAccount(String name, double bal) {
        accountHolderName = name;
        balance = bal;
    }

    void calculateInterest() {
        double interest = balance * interestRate / 100;
        System.out.println("Interest for " + accountHolderName + ": " + interest);
    }

    // Static method to update interest rate
    static void updateInterestRate(double newRate) {
        interestRate = newRate;
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Krishn", 10000);

        acc1.calculateInterest();

        // Update interest rate
        BankAccount.updateInterestRate(10);

        acc1.calculateInterest();
    }
}