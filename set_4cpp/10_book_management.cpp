#include <iostream>
#include <string>
using namespace std;

class Book {
private:
    int bookID;
    string bookName;
    double price;
    static int totalBooks;

public:
    Book(int id, string name, double p) {
        bookID = id;
        bookName = name;
        price = p;
        totalBooks++;
    }

    inline double discountPrice() {
        return price * 0.90; // 10% discount
    }

    bool operator>(const Book& other) {
        return price > other.price;
    }

    friend void displayCostlierBook(Book b1, Book b2);

    static void displayTotalBooks() {
        cout << "Total Books = " << totalBooks << endl;
    }
};

int Book::totalBooks = 0;

void displayCostlierBook(Book b1, Book b2) {
    Book costlier = (b1 > b2) ? b1 : b2;
    cout << "Costlier Book:" << endl;
    cout << "ID: " << costlier.bookID << endl;
    cout << "Name: " << costlier.bookName << endl;
    cout << "Price: " << costlier.price << endl;
    cout << "Discounted Price = " << costlier.discountPrice() << endl;
}

int main() {
    Book b1(101, "OOP_Basics", 500);
    Book b2(102, "CPP_Programming", 700);

    cout << "Book 1 Price = 500" << endl;
    cout << "Book 2 Price = 700" << endl << endl;

    displayCostlierBook(b1, b2);
    Book::displayTotalBooks();
    return 0;
}
