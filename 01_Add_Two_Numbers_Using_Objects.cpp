#include <iostream>
using namespace std;

class Number
{
private:
    int value;

public:
    void input()
    {
        cout << "Enter a number: ";
        cin >> value;
    }

    int getValue()
    {
        return value;
    }

    void setValue(int v)
    {
        value = v;
    }

    void display()
    {
        cout << value;
    }
};

// Non-member function that takes objects by value
Number add(Number n1, Number n2)
{
    Number result;
    // Use a public setter to store the sum.
    // The setter is defined in the class below.
    result.setValue(n1.getValue() + n2.getValue());
    return result;
}

int main()
{
    Number n1, n2, sum;

    cout << "First number\n";
    n1.input();

    cout << "Second number\n";
    n2.input();

    sum = add(n1, n2);

    cout << "Sum = ";
    sum.display();

    return 0;
}
