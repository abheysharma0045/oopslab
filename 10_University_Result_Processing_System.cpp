#include <iostream>
using namespace std;

class Result
{
private:
    int rollNumber;
    int marks[5];

public:
    void input()
    {
        cout << "Enter roll number: ";
        cin >> rollNumber;

        cout << "Enter marks of 5 subjects:\n";
        for (int i = 0; i < 5; i++)
        {
            cin >> marks[i];
        }
    }

    int totalMarks()
    {
        int total = 0;
        for (int i = 0; i < 5; i++)
        {
            total += marks[i];
        }
        return total;
    }

    bool hasMoreMarks(Result other)
    {
        return totalMarks() > other.totalMarks();
    }

    void applyGrace()
    {
        int remainingGrace = 20;

        for (int i = 0; i < 5 && remainingGrace > 0; i++)
        {
            int grace = 100 - marks[i];

            if (grace > 5)
                grace = 5;

            if (grace > remainingGrace)
                grace = remainingGrace;

            marks[i] += grace;
            remainingGrace -= grace;
        }
    }

    void display()
    {
        cout << "Roll Number: " << rollNumber;
        cout << "\nMarks: ";

        for (int i = 0; i < 5; i++)
        {
            cout << marks[i] << " ";
        }

        cout << "\nTotal Marks: " << totalMarks() << "/500\n";
    }

    friend Result findTopper(Result r1, Result r2, Result r3);
};

// Non-member function receives three objects and returns the topper
Result findTopper(Result r1, Result r2, Result r3)
{
    Result topper = r1;

    if (r2.totalMarks() > topper.totalMarks())
        topper = r2;

    if (r3.totalMarks() > topper.totalMarks())
        topper = r3;

    return topper;
}

int main()
{
    Result r1, r2, r3;

    cout << "Enter result of student 1:\n";
    r1.input();

    cout << "\nEnter result of student 2:\n";
    r2.input();

    cout << "\nEnter result of student 3:\n";
    r3.input();

    cout << "\nComparing student 1 and student 2:\n";
    if (r1.hasMoreMarks(r2))
        cout << "Student 1 has more marks.\n";
    else if (r2.hasMoreMarks(r1))
        cout << "Student 2 has more marks.\n";
    else
        cout << "Both have equal marks.\n";

    cout << "\nClass topper:\n";
    Result topper = findTopper(r1, r2, r3);
    topper.display();

    cout << "\nApplying grace marks to a copy of student 1 result:\n";
    Result revised = r1;
    revised.applyGrace();
    revised.display();

    return 0;
}
