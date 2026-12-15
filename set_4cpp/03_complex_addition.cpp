#include <iostream>
using namespace std;

class Complex {
private:
    int real, imaginary;

public:
    Complex(int r = 0, int i = 0) {
        real = r;
        imaginary = i;
    }

    Complex operator+(const Complex& other) {
        return Complex(real + other.real, imaginary + other.imaginary);
    }

    void display() {
        cout << real << " + " << imaginary << "i" << endl;
    }
};

int main() {
    Complex c1(3, 4), c2(2, 5);
    Complex sum = c1 + c2;

    cout << "Sum = ";
    sum.display();
    return 0;
}
