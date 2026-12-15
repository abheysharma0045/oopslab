#include <iostream>
#include <string>
using namespace std;

class Book {
protected:
    string title, author;

public:
    Book(string t = "", string a = "") {
        title = t;
        author = a;
    }
};

class EBook : public Book {
private:
    double fileSize;
    string fileFormat;

public:
    EBook(string t, string a, double size, string format)
        : Book(t, a) {
        fileSize = size;
        fileFormat = format;
    }

    void display() {
        cout << "Title: " << title << endl;
        cout << "Author: " << author << endl;
        cout << "File Size: " << fileSize << " MB" << endl;
        cout << "File Format: " << fileFormat << endl;
    }
};

int main() {
    EBook books[3] = {
        EBook("C++ Basics", "Bjarne", 5.2, "PDF"),
        EBook("Data Structures", "Mark", 3.8, "EPUB"),
        EBook("Programming", "John", 4.5, "PDF")
    };

    for (int i = 0; i < 3; i++) {
        cout << "\nE-Book " << i + 1 << endl;
        books[i].display();
    }
    return 0;
}
