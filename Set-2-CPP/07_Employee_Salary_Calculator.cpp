#include <iostream>
#include <string>
using namespace std;

class Employee
{
private:
    string employeeName;
    float basicSalary;

public:
    Employee(string name, float salary)
    {
        employeeName = name;
        basicSalary = salary;
    }

    float calculateHRA()
    {
        return basicSalary * 0.20;
    }

    float calculateDA()
    {
        return basicSalary * 0.10;
    }

    void display()
    {
        float grossSalary = basicSalary + calculateHRA() + calculateDA();

        cout << "Employee Name: " << employeeName;
        cout << "\nBasic Salary: " << basicSalary;
        cout << "\nHRA: " << calculateHRA();
        cout << "\nDA: " << calculateDA();
        cout << "\nGross Salary: " << grossSalary;
    }
};

int main()
{
    Employee e("Abhey", 20000);
    e.display();

    return 0;
}
