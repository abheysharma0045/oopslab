#include <iostream>
using namespace std;

class Area {
public:
    int calculate(int side) {
        return side * side;
    }

    int calculate(int length, int breadth) {
        return length * breadth;
    }

    double calculate(double radius) {
        const double PI = 3.14159;
        return PI * radius * radius;
    }
};

int main() {
    Area a;
    cout << "Area of square = " << a.calculate(5) << endl;
    cout << "Area of rectangle = " << a.calculate(4, 6) << endl;
    cout << "Area of circle = " << a.calculate(3.5) << endl;
    return 0;
}
