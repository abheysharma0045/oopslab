#include <iostream>
using namespace std;

class BankAccount
{
private:
    int accountNumber;
    double balance;

public:
    void input()
    {
        cout << "Enter account number: ";
        cin >> accountNumber;

        cout << "Enter balance: ";
        cin >> balance;
    }

    void transfer(BankAccount &receiver, double amount)
    {
        if (amount > 0 && amount <= balance)
        {
            balance = balance - amount;
            receiver.balance = receiver.balance + amount;
            cout << "Transfer successful.\n";
        }
        else
        {
            cout << "Invalid amount or insufficient balance.\n";
        }
    }

    void display()
    {
        cout << "Account Number: " << accountNumber;
        cout << "\nBalance: " << balance << endl;
    }
};

int main()
{
    BankAccount sender, receiver;
    double amount;

    cout << "Enter sender account details:\n";
    sender.input();

    cout << "\nEnter receiver account details:\n";
    receiver.input();

    cout << "\nEnter amount to transfer: ";
    cin >> amount;

    sender.transfer(receiver, amount);

    cout << "\nSender account:\n";
    sender.display();

    cout << "\nReceiver account:\n";
    receiver.display();

    return 0;
}
