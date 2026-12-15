#include <iostream>
#include <string>
using namespace std;

class Person {
protected:
    string name;
    int age;

public:
    Person(string n = "", int a = 0) {
        name = n;
        age = a;
    }

    void displayPerson() const {
        cout << "Name: " << name << endl;
        cout << "Age: " << age << endl;
    }
};

class Teacher : public Person {
private:
    string subject;

public:
    Teacher(string n, int a, string sub) : Person(n, a) {
        subject = sub;
    }

    void display() const {
        cout << "Teacher Record" << endl;
        displayPerson();
        cout << "Subject: " << subject << endl;
    }
};

class ResearchScholar : public Person {
private:
    string researchTopic;

public:
    ResearchScholar(string n, int a, string topic) : Person(n, a) {
        researchTopic = topic;
    }

    void display() const {
        cout << "Research Scholar Record" << endl;
        displayPerson();
        cout << "Research Topic: " << researchTopic << endl;
    }
};

template <class T>
class RecordManager {
private:
    T record;

public:
    RecordManager(T r) : record(r) {}

    void displayRecord() const {
        record.display();
    }
};

int main() {
    Teacher teacher("Amit", 35, "Computer Science");
    ResearchScholar scholar("Riya", 25, "Artificial Intelligence");

    RecordManager<Teacher> teacherRecord(teacher);
    RecordManager<ResearchScholar> scholarRecord(scholar);

    teacherRecord.displayRecord();
    cout << endl;
    scholarRecord.displayRecord();
    return 0;
}
