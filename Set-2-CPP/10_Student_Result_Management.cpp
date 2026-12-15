#include <iostream>
#include <string>
using namespace std;

class Student
{
private:
    string name;
    int rollNo;
    int marks[5];

public:
    Student()
    {
        cout << "Enter student name: ";
        cin >> name;

        cout << "Enter roll number: ";
        cin >> rollNo;

        cout << "Enter marks of 5 subjects:\n";

        for (int i = 0; i < 5; i++)
        {
            cin >> marks[i];
        }
    }

    int calculateTotal()
    {
        int total = 0;

        for (int i = 0; i < 5; i++)
        {
            total = total + marks[i];
        }

        return total;
    }

    float calculatePercentage()
    {
        return calculateTotal() / 5.0;
    }

    char determineGrade()
    {
        float percentage = calculatePercentage();

        if (percentage >= 90)
            return 'A';
        else if (percentage >= 75)
            return 'B';
        else if (percentage >= 60)
            return 'C';
        else if (percentage >= 40)
            return 'D';
        else
            return 'F';
    }

    void displayResult()
    {
        cout << "\n----- Student Result -----";
        cout << "\nName: " << name;
        cout << "\nRoll Number: " << rollNo;
        cout << "\nTotal Marks: " << calculateTotal() << "/500";
        cout << "\nPercentage: " << calculatePercentage() << "%";
        cout << "\nGrade: " << determineGrade();
    }
};

int main()
{
    Student s;
    s.displayResult();

    return 0;
}
