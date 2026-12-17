class BankAccount2 {
    long accountNumber;
    String holderName;
    double balance;

    BankAccount2(long number, String name, double balance) {
        accountNumber = number;
        holderName = name;
        this.balance = balance;
    }
}

class SavingsAccount2 extends BankAccount2 {
    double interestRate;
    double minimumBalance;

    SavingsAccount2(BankAccount2 b, double rate, double minimum) {
        super(b.accountNumber, b.holderName, b.balance);
        interestRate = rate;
        minimumBalance = minimum;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest: " + interest);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class Main2 {
    public static void main(String[] args) {
        BankAccount2 b = new BankAccount2(12345, "Kavi", 10000);

        SavingsAccount2 s = new SavingsAccount2(b, 5, 5000);

        s.withdraw(2000);
        s.withdraw(4000);

        s.creditInterest();
        s.display();
    }
}