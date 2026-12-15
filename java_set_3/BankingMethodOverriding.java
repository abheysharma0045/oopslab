class Account {
    protected int accountNumber;
    protected double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        deposit(amount, "Cash deposit");
    }

    void deposit(double amount, String description) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
            return;
        }
        balance += amount;
        System.out.println(description + ": deposited " + amount);
    }

    boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal rejected for account " + accountNumber);
            return false;
        }
        balance -= amount;
        return true;
    }

    double calculateInterest() {
        return 0.0;
    }

    void display() {
        System.out.println("Account " + accountNumber + " balance: " + balance);
    }
}

class SavingsAccount extends Account {
    private double interestRate;

    SavingsAccount(int number, double balance, double rate) {
        super(number, balance);
        interestRate = rate;
    }

    @Override
    boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance - 500) {
            System.out.println("Savings withdrawal rejected (minimum balance 500).");
            return false;
        }
        balance -= amount;
        return true;
    }

    @Override
    double calculateInterest() {
        return balance * interestRate / 100.0;
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit;

    CurrentAccount(int number, double balance, double limit) {
        super(number, balance);
        overdraftLimit = limit;
    }

    @Override
    boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance + overdraftLimit) {
            System.out.println("Current account withdrawal rejected.");
            return false;
        }
        balance -= amount;
        return true;
    }
}

public class BankingMethodOverriding {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount(1001, 5000, 4),
            new CurrentAccount(1002, 2000, 3000)
        };

        accounts[0].deposit(1000, "Salary transfer");
        accounts[1].deposit(500);

        for (Account account : accounts) {
            account.withdraw(2500);
            account.display();
            System.out.println("Interest: " + account.calculateInterest());
            System.out.println();
        }
    }
}
