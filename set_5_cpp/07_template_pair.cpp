#include <iostream>
using namespace std;

template <class T>
class Pair {
private:
    T first, second;

public:
    Pair(T a, T b) {
        first = a;
        second = b;
    }

    void displayMaximumMinimum() {
        cout << "Maximum = " << ((first > second) ? first : second) << endl;
        cout << "Minimum = " << ((first < second) ? first : second) << endl;
    }
};

int main() {
    Pair<int> p1(10, 20);
    cout << "Integer Pair:" << endl;
    p1.displayMaximumMinimum();

    Pair<double> p2(4.5, 2.3);
    cout << "\nFloating-point Pair:" << endl;
    p2.displayMaximumMinimum();
    return 0;
}
