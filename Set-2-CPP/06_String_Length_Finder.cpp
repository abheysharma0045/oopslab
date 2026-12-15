#include <iostream>
#include <string>
using namespace std;

class Text
{
private:
    string str;

public:
    Text(string s)
    {
        str = s;
    }

    int calculateLength()
    {
        int count = 0;

        while (str[count] != '\0')
        {
            count++;
        }

        return count;
    }

    void display()
    {
        cout << "String: " << str;
        cout << "\nLength: " << calculateLength();
    }
};

int main()
{
    Text t("Hello");
    t.display();

    return 0;
}
