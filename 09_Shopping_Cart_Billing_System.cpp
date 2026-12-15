#include <iostream>
#include <string>
using namespace std;

class Product
{
private:
    string productName;
    double price;
    int quantity;

public:
    void input()
    {
        cout << "Enter product name (one word): ";
        cin >> productName;

        cout << "Enter price: ";
        cin >> price;

        cout << "Enter quantity: ";
        cin >> quantity;
    }

    double totalValue()
    {
        return price * quantity;
    }

    Product combine(Product p)
    {
        Product result;
        result.productName = productName + "+" + p.productName;
        result.price = price;
        result.quantity = quantity + p.quantity;
        return result;
    }

    void display()
    {
        cout << "Product: " << productName;
        cout << "\nPrice: " << price;
        cout << "\nQuantity: " << quantity;
        cout << "\nTotal Value: " << totalValue() << endl;
    }

    friend Product higherValue(Product p1, Product p2);
};

Product higherValue(Product p1, Product p2)
{
    if (p1.totalValue() >= p2.totalValue())
        return p1;
    else
        return p2;
}

int main()
{
    Product p1, p2;

    cout << "Enter first product details:\n";
    p1.input();

    cout << "\nEnter second product details:\n";
    p2.input();

    cout << "\nProduct with higher total value:\n";
    Product higher = higherValue(p1, p2);
    higher.display();

    cout << "\nCombined inventory:\n";
    Product combined = p1.combine(p2);
    combined.display();

    return 0;
}
