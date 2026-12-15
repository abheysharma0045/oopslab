#include <iostream>
using namespace std;

class Distance {
private:
    int feet, inches;

public:
    Distance(int f = 0, int i = 0) {
        feet = f + i / 12;
        inches = i % 12;
    }

    Distance operator+(const Distance& other) {
        int totalInches = inches + other.inches;
        int totalFeet = feet + other.feet + totalInches / 12;
        totalInches %= 12;
        return Distance(totalFeet, totalInches);
    }

    void display() {
        cout << feet << " ft " << inches << " in" << endl;
    }
};

int main() {
    Distance d1(5, 8), d2(3, 9);
    Distance total = d1 + d2;

    cout << "Total distance = ";
    total.display();
    return 0;
}
