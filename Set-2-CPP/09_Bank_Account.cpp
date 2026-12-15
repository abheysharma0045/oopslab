#include <iostream>
using namespace std;

class BankAccount
{
private:
    int accountNumber;
    float balance;

public:
    BankAccount(int acc, float bal)
    {
        accountNumber = acc;
        balance = bal;
    }

    void deposit(float amount)
    {
        if (amount > 0)
        {
            balance = balance + amount;
            cout << "Amount deposited successfully\n";
        }
        else
        {
            cout << "Invalid amount\n";
        }
    }

    void withdraw(float amount)
    {
        if (amount > 0 && amount <= balance)
        {
            balance = balance - amount;
            cout << "Withdrawal successful\n";
        }
        else
        {
            cout << "Insufficient balance or invalid amount\n";
        }
    }

    void displayBalance()
    {
        cout << "Account Number: " << accountNumber;
        cout << "\nBalance: " << balance;
    }
};

int main()
{
    BankAccount b(12345, 5000);
    b.deposit(2000);
    b.withdraw(1000);
    b.displayBalance();

    return 0;
}
