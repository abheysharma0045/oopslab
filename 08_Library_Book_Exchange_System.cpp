#include <iostream>
#include <string>
using namespace std;

class Book
{
private:
    int bookID;
    string title;
    int copies;

public:
    void input()
    {
        cout << "Enter book ID: ";
        cin >> bookID;

        cout << "Enter book title (one word): ";
        cin >> title;

        cout << "Enter number of copies: ";
        cin >> copies;
    }

    void exchange(Book &other)
    {
        int tempID = bookID;
        bookID = other.bookID;
        other.bookID = tempID;

        string tempTitle = title;
        title = other.title;
        other.title = tempTitle;

        int tempCopies = copies;
        copies = other.copies;
        other.copies = tempCopies;
    }

    int getCopies()
    {
        return copies;
    }

    void display()
    {
        cout << "Book ID: " << bookID;
        cout << "\nTitle: " << title;
        cout << "\nCopies: " << copies << endl;
    }
};

Book moreCopies(Book b1, Book b2)
{
    if (b1.getCopies() >= b2.getCopies())
        return b1;
    else
        return b2;
}

int main()
{
    Book b1, b2;

    cout << "Enter first book details:\n";
    b1.input();

    cout << "\nEnter second book details:\n";
    b2.input();

    cout << "\nBook with more copies:\n";
    Book result = moreCopies(b1, b2);
    result.display();

    b1.exchange(b2);

    cout << "\nAfter exchanging book information:\n";
    cout << "\nFirst book object:\n";
    b1.display();

    cout << "\nSecond book object:\n";
    b2.display();

    return 0;
}
