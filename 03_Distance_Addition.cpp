#include <iostream>
using namespace std;

class Distance
{
private:
    int feet;
    int inches;

public:
    void input()
    {
        cout << "Enter feet: ";
        cin >> feet;

        cout << "Enter inches: ";
        cin >> inches;
    }

    Distance add(Distance d)
    {
        Distance result;

        int totalInches = (feet * 12 + inches) +
                          (d.feet * 12 + d.inches);

        result.feet = totalInches / 12;
        result.inches = totalInches % 12;

        return result;
    }

    void display()
    {
        cout << feet << " feet " << inches << " inches";
    }
};

int main()
{
    Distance d1, d2, total;

    cout << "Enter first distance:\n";
    d1.input();

    cout << "\nEnter second distance:\n";
    d2.input();

    total = d1.add(d2);

    cout << "\nTotal distance: ";
    total.display();

    return 0;
}
