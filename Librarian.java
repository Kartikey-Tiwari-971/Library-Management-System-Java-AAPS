public class Librarian extends Person {
    public Librarian(int librarianId, String librarianName) {
        super(librarianId, librarianName);
    }

    public void addBook(Library library, Book book) {
        library.addBook(book);
    }

    public void viewAllBooks(Library library) {
        library.displayAllBooks();
    }

    public void issueBook(Library library, int bookId, int studentId) throws LibraryException {
        library.issueBook(bookId, studentId);
    }

    public void acceptReturnedBook(Library library, int bookId, int studentId) throws LibraryException {
        library.returnBook(bookId, studentId);
    }

    @Override
    public void displayDetails() {
        System.out.println("Librarian ID: " + getId());
        System.out.println("Librarian Name: " + getName());
        System.out.println("----------------------------------");
    }
}
