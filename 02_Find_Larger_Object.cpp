#include <iostream>
using namespace std;

class Student
{
private:
    int rollNo;
    float marks;

public:
    void input()
    {
        cout << "Enter roll number: ";
        cin >> rollNo;

        cout << "Enter marks: ";
        cin >> marks;
    }

    float getMarks()
    {
        return marks;
    }

    void display()
    {
        cout << "Roll Number: " << rollNo;
        cout << "\nMarks: " << marks << endl;
    }
};

Student findTop(Student s1, Student s2)
{
    if (s1.getMarks() >= s2.getMarks())
        return s1;
    else
        return s2;
}

int main()
{
    Student s1, s2, topper;

    cout << "Enter details of first student:\n";
    s1.input();

    cout << "\nEnter details of second student:\n";
    s2.input();

    topper = findTop(s1, s2);

    cout << "\nStudent with higher marks:\n";
    topper.display();

    return 0;
}
