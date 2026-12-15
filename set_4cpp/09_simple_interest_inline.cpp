#include <iostream>
using namespace std;

class Interest {
private:
    double principal, rate, time;

public:
    Interest(double p, double r, double t) {
        principal = p;
        rate = r;
        time = t;
    }

    inline double calculateSI() {
        return (principal * rate * time) / 100;
    }
};

int main() {
    Interest i(10000, 5, 2);
    cout << "Simple Interest = " << i.calculateSI() << endl;
    return 0;
}
