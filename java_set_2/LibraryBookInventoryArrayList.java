import java.util.ArrayList;

class Book {
    private String isbn;
    private String title;
    private String author;
    private double price;

    public Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getIsbn() {
        return isbn;
    }

    public void display() {
        System.out.println("ISBN: " + isbn + ", Title: " + title
                + ", Author: " + author + ", Price: " + price);
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (searchBook(book.getIsbn()) != null) {
            System.out.println("A book with this ISBN already exists.");
        } else {
            books.add(book);
            System.out.println("Book added.");
        }
    }

    public Book searchBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) return book;
        }
        return null;
    }

    public void removeBook(String isbn) {
        Book book = searchBook(isbn);
        if (book == null) {
            System.out.println("Book not found.");
        } else {
            books.remove(book);
            System.out.println("Book removed.");
        }
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        for (Book book : books) book.display();
    }
}

public class LibraryBookInventoryArrayList {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("B101", "Java Basics", "James", 450));
        library.addBook(new Book("B102", "Data Structures", "Mark", 550));
        library.addBook(new Book("B102", "Duplicate Book", "Unknown", 300));

        System.out.println("\\nSearch ISBN B102:");
        Book found = library.searchBook("B102");
        if (found != null) found.display();

        library.removeBook("B101");
        System.out.println("\\nRemaining Books:");
        library.displayAllBooks();
    }
}
