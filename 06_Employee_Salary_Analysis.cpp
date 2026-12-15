#include <iostream>
#include <string>
using namespace std;

class Employee
{
private:
    string name;
    double salary;

public:
    void input()
    {
        cout << "Enter employee name: ";
        cin >> name;

        cout << "Enter salary: ";
        cin >> salary;
    }

    double getSalary()
    {
        return salary;
    }

    Employee increment()
    {
        Employee revised;
        revised.name = name;
        revised.salary = salary * 1.10;
        return revised;
    }

    void display()
    {
        cout << "Name: " << name;
        cout << "\nSalary: " << salary << endl;
    }
};

Employee highestSalary(Employee employees[], int size)
{
    int highestIndex = 0;

    for (int i = 1; i < size; i++)
    {
        if (employees[i].getSalary() >
            employees[highestIndex].getSalary())
        {
            highestIndex = i;
        }
    }

    return employees[highestIndex];
}

int main()
{
    const int SIZE = 3;
    Employee employees[SIZE];

    for (int i = 0; i < SIZE; i++)
    {
        cout << "\nEnter details of employee " << i + 1 << ":\n";
        employees[i].input();
    }

    Employee highest = highestSalary(employees, SIZE);

    cout << "\nEmployee with highest salary:\n";
    highest.display();

    cout << "\nSalary after 10% increment for the first employee:\n";
    Employee revised = employees[0].increment();
    revised.display();

    return 0;
}
