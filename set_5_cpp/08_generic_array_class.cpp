#include <iostream>
using namespace std;

template <class T>
class Array {
private:
    T values[5];

public:
    void input() {
        cout << "Enter 5 elements: ";
        for (int i = 0; i < 5; i++)
            cin >> values[i];
    }

    void display() {
        cout << "Array elements: ";
        for (int i = 0; i < 5; i++)
            cout << values[i] << " ";
        cout << endl;
    }

    T largest() {
        T result = values[0];
        for (int i = 1; i < 5; i++)
            if (values[i] > result)
                result = values[i];
        return result;
    }

    T smallest() {
        T result = values[0];
        for (int i = 1; i < 5; i++)
            if (values[i] < result)
                result = values[i];
        return result;
    }
};

int main() {
    cout << "Integer Array" << endl;
    Array<int> integers;
    integers.input();
    integers.display();
    cout << "Largest = " << integers.largest() << endl;
    cout << "Smallest = " << integers.smallest() << endl;

    cout << "\nFloating-point Array" << endl;
    Array<float> decimals;
    decimals.input();
    decimals.display();
    cout << "Largest = " << decimals.largest() << endl;
    cout << "Smallest = " << decimals.smallest() << endl;
    return 0;
}
