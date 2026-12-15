#include <iostream>
using namespace std;

class Account {
protected:
    int accountNumber;
    double balance;

public:
    Account(int number, double amount) {
        accountNumber = number;
        balance = amount;
    }

    virtual void display() {
        cout << "Account Number: " << accountNumber << endl;
        cout << "Balance: " << balance << endl;
    }

    virtual ~Account() {}
};

class SavingsAccount : public Account {
private:
    double interestRate;

public:
    SavingsAccount(int number, double amount, double rate)
        : Account(number, amount) {
        interestRate = rate;
    }

    void display() override {
        cout << "Savings Account" << endl;
        cout << "Account Number: " << accountNumber << endl;
        cout << "Balance: " << balance << endl;
        cout << "Interest Rate: " << interestRate << "%" << endl;
    }
};

class CurrentAccount : public Account {
private:
    double overdraftLimit;

public:
    CurrentAccount(int number, double amount, double limit)
        : Account(number, amount) {
        overdraftLimit = limit;
    }

    void display() override {
        cout << "Current Account" << endl;
        cout << "Account Number: " << accountNumber << endl;
        cout << "Balance: " << balance << endl;
        cout << "Overdraft Limit: " << overdraftLimit << endl;
    }
};

int main() {
    SavingsAccount savings(1001, 25000, 4.5);
    CurrentAccount current(1002, 40000, 10000);

    Account* accounts[2] = {&savings, &current};
    for (int i = 0; i < 2; i++) {
        accounts[i]->display();
        cout << endl;
    }
    return 0;
}
