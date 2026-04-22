class BankAccount {
    String name;
    double balance;

    BankAccount(String n, double b) {
        name = n;
        balance = b;
    }

    void deposit(double amt) {
        balance += amt;
    }

    void withdraw(double amt) {
        balance -= amt;
    }

    void display() {
        System.out.println(name + " Balance: " + balance);
    }
}

class SavingAccount extends BankAccount {
    SavingAccount(String n, double b) {
        super(n, b);
    }

    void calculateInterest() {
        System.out.println("Interest: " + (balance * 0.05));
    }
}

class FixedDepositAccount extends BankAccount {
    FixedDepositAccount(String n, double b) {
        super(n, b);
    }

    void maturityAmount() {
        System.out.println("Maturity: " + (balance * 1.1));
    }
}

class Main14 {
    public static void main(String[] args) {
        SavingAccount s = new SavingAccount("Krishn", 10000);
        s.calculateInterest();

        FixedDepositAccount f = new FixedDepositAccount("Krishn", 10000);
        f.maturityAmount();
    }
}