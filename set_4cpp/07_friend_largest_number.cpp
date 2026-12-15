#include <iostream>
using namespace std;

class Numbers {
private:
    int first, second;

public:
    Numbers(int a, int b) {
        first = a;
        second = b;
    }

    friend void findLargest(Numbers n);
};

void findLargest(Numbers n) {
    if (n.first > n.second)
        cout << "Largest = " << n.first << endl;
    else
        cout << "Largest = " << n.second << endl;
}

int main() {
    Numbers n(25, 40);
    findLargest(n);
    return 0;
}
