#include <iostream>
#include <string>
using namespace std;

class Library
{
private:
    string title;
    string author;

public:
    Library()
    {
        title = "";
        author = "";
    }

    void input()
    {
        cout << "Enter book title: ";
        cin >> title;

        cout << "Enter author name: ";
        cin >> author;
    }

    void display()
    {
        cout << "\nBook Title: " << title;
        cout << "\nAuthor: " << author << endl;
    }

    bool search(string name)
    {
        return title == name;
    }
};

int main()
{
    Library books[10];

    cout << "Enter details of 10 books:\n";

    for (int i = 0; i < 10; i++)
    {
        cout << "\nBook " << i + 1 << endl;
        books[i].input();
    }

    string searchTitle;
    cout << "\nEnter title to search: ";
    cin >> searchTitle;

    bool found = false;

    for (int i = 0; i < 10; i++)
    {
        if (books[i].search(searchTitle))
        {
            books[i].display();
            found = true;
        }
    }

    if (!found)
    {
        cout << "Book not found!";
    }

    return 0;
}
