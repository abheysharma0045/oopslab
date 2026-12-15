#include <iostream>
#include <string>
using namespace std;

class Book
{
private:
    string title, author;

public:
    Book(string t, string a)
    {
        title = t;
        author = a;
    }

    void display()
    {
        cout << "Book Title: " << title;
        cout << "\nAuthor: " << author;
    }
};

int main()
{
    Book b("The Alchemist", "Paulo Coelho");
    b.display();

    return 0;
}
