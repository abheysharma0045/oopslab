#include <iostream>
#include <string>
using namespace std;

class Vehicle {
protected:
    string registrationNumber;
    string companyName;

public:
    Vehicle(string reg, string company) {
        registrationNumber = reg;
        companyName = company;
    }
};

class Car : public Vehicle {
private:
    string fuelType;

public:
    Car(string reg, string company, string fuel)
        : Vehicle(reg, company) {
        fuelType = fuel;
    }

    void display() {
        cout << "Car Registration: " << registrationNumber << endl;
        cout << "Company: " << companyName << endl;
        cout << "Fuel Type: " << fuelType << endl;
    }
};

class Bike : public Vehicle {
private:
    int engineCapacity;

public:
    Bike(string reg, string company, int capacity)
        : Vehicle(reg, company) {
        engineCapacity = capacity;
    }

    void display() {
        cout << "Bike Registration: " << registrationNumber << endl;
        cout << "Company: " << companyName << endl;
        cout << "Engine Capacity: " << engineCapacity << " cc" << endl;
    }
};

int main() {
    Car c1("JK02AB1234", "Hyundai", "Petrol");
    Car c2("JK02CD5678", "Tata", "Electric");
    Bike b1("JK14EF9012", "Honda", 150);
    Bike b2("JK14GH3456", "Bajaj", 200);

    cout << "Car Details 1" << endl;
    c1.display();
    cout << "\nCar Details 2" << endl;
    c2.display();
    cout << "\nBike Details 1" << endl;
    b1.display();
    cout << "\nBike Details 2" << endl;
    b2.display();
    return 0;
}
