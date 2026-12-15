#include <iostream>
using namespace std;

template <class T>
T larger(T a, T b) {
    return (a > b) ? a : b;
}

template <class T>
void swapValues(T &a, T &b) {
    T temp = a;
    a = b;
    b = temp;
}

template <class T>
void demonstrate(T a, T b, string typeName) {
    cout << "\n" << typeName << endl;
    cout << "Larger value = " << larger(a, b) << endl;
    cout << "Before swap: " << a << " and " << b << endl;
    swapValues(a, b);
    cout << "After swap: " << a << " and " << b << endl;
}

int main() {
    demonstrate(10, 20, "Integer");
    demonstrate(2.5f, 4.5f, "Float");
    demonstrate(3.14, 6.28, "Double");
    demonstrate('A', 'Z', "Character");
    return 0;
}
