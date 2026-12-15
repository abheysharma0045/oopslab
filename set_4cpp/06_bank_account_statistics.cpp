#include <iostream>
#include <string>
using namespace std;

class BankAccount {
private:
    int accountNumber;
    string customerName;
    static int totalAccounts;

public:
    BankAccount(int number, string name) {
        accountNumber = number;
        customerName = name;
        totalAccounts++;
    }

    void display() {
        cout << "Account Number: " << accountNumber << endl;
        cout << "Customer Name: " << customerName << endl;
    }

    static void displayTotalAccounts() {
        cout << "Total Accounts = " << totalAccounts << endl;
    }
};

int BankAccount::totalAccounts = 0;

int main() {
    BankAccount a1(101, "Aman");
    BankAccount a2(102, "Rahul");
    BankAccount a3(103, "Neha");

    a1.display();
    cout << endl;
    a2.display();
    cout << endl;
    a3.display();
    BankAccount::displayTotalAccounts();
    return 0;
}
