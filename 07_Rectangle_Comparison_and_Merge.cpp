#include <iostream>
using namespace std;

class Rectangle
{
private:
    float length;
    float width;

public:
    void input()
    {
        cout << "Enter length: ";
        cin >> length;

        cout << "Enter width: ";
        cin >> width;
    }

    float area()
    {
        return length * width;
    }

    bool hasEqualArea(Rectangle r)
    {
        return area() == r.area();
    }

    void setDimensions(float l, float w)
    {
        length = l;
        width = w;
    }

    void display()
    {
        cout << "Length: " << length;
        cout << "\nWidth: " << width;
        cout << "\nArea: " << area() << endl;
    }

    friend Rectangle merge(Rectangle r1, Rectangle r2);
};

// Non-member function returns a new rectangle
Rectangle merge(Rectangle r1, Rectangle r2)
{
    Rectangle result;
    result.setDimensions(r1.length + r2.length,
                         r1.width + r2.width);
    return result;
}

int main()
{
    Rectangle r1, r2, combined;

    cout << "Enter first rectangle:\n";
    r1.input();

    cout << "\nEnter second rectangle:\n";
    r2.input();

    if (r1.hasEqualArea(r2))
        cout << "\nBoth rectangles have equal area.\n";
    else
        cout << "\nThe rectangles have different areas.\n";

    combined = merge(r1, r2);

    cout << "\nMerged rectangle:\n";
    combined.display();

    return 0;
}
