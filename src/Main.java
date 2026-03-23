public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("Java Basics", "John");
        Book b2 = new Book("OOP Concepts", "Smith");

        library.addBook(b1);
        library.addBook(b2);

        library.showBooks();
    }
}