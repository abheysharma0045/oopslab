#include <iostream>
#include <string>
using namespace std;

class Student {
protected:
    string name;
    int rollNumber, age;

public:
    Student(string n, int roll, int a) {
        name = n;
        rollNumber = roll;
        age = a;
    }
};

class EngineeringStudent : public Student {
private:
    string branch;
    int semester;

public:
    EngineeringStudent(string n, int roll, int a, string b, int sem)
        : Student(n, roll, a) {
        branch = b;
        semester = sem;
    }

    void display() {
        cout << "Name: " << name << endl;
        cout << "Roll Number: " << rollNumber << endl;
        cout << "Age: " << age << endl;
        cout << "Branch: " << branch << endl;
        cout << "Semester: " << semester << endl;
    }
};

int main() {
    EngineeringStudent s("Aman", 101, 19, "CSE", 3);
    s.display();
    return 0;
}
