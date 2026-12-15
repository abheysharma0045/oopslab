#include <iostream>
#include <string>
using namespace std;

class Employee {
protected:
    int employeeID;
    string name;

public:
    Employee(int id, string n) {
        employeeID = id;
        name = n;
    }
};

class Manager : public Employee {
private:
    string department;
    double salary;

public:
    Manager(int id, string n, string dept, double sal)
        : Employee(id, n) {
        department = dept;
        salary = sal;
    }

    void display() {
        cout << "Employee ID: " << employeeID << endl;
        cout << "Name: " << name << endl;
        cout << "Department: " << department << endl;
        cout << "Salary: " << salary << endl;
    }
};

int main() {
    Manager managers[5] = {
        Manager(1, "Aman", "HR", 45000),
        Manager(2, "Riya", "Sales", 50000),
        Manager(3, "Rahul", "IT", 60000),
        Manager(4, "Neha", "Finance", 55000),
        Manager(5, "Karan", "Marketing", 48000)
    };

    for (int i = 0; i < 5; i++) {
        cout << "\nManager " << i + 1 << endl;
        managers[i].display();
    }
    return 0;
}
