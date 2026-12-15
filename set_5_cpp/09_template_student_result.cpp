#include <iostream>
using namespace std;

template <class T>
class Result {
private:
    T marks[5];

public:
    void input() {
        cout << "Enter marks of 5 subjects: ";
        for (int i = 0; i < 5; i++)
            cin >> marks[i];
    }

    T totalMarks() {
        T total = 0;
        for (int i = 0; i < 5; i++)
            total += marks[i];
        return total;
    }

    double averageMarks() {
        return static_cast<double>(totalMarks()) / 5;
    }

    T highestMarks() {
        T highest = marks[0];
        for (int i = 1; i < 5; i++)
            if (marks[i] > highest)
                highest = marks[i];
        return highest;
    }

    T lowestMarks() {
        T lowest = marks[0];
        for (int i = 1; i < 5; i++)
            if (marks[i] < lowest)
                lowest = marks[i];
        return lowest;
    }

    void displayResult() {
        cout << "Total Marks = " << totalMarks() << endl;
        cout << "Average Marks = " << averageMarks() << endl;
        cout << "Highest Marks = " << highestMarks() << endl;
        cout << "Lowest Marks = " << lowestMarks() << endl;
    }
};

int main() {
    cout << "Integer Marks Result" << endl;
    Result<int> r1;
    r1.input();
    r1.displayResult();

    cout << "\nFloating-point Marks Result" << endl;
    Result<float> r2;
    r2.input();
    r2.displayResult();
    return 0;
}
