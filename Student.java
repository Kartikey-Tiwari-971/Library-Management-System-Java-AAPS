import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String department;
    private List<Book> borrowedBooks;
    private static final int BORROW_LIMIT = 3;

    public Student(int studentId, String studentName, String department) {
        super(studentId, studentName);
        this.department = department;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public boolean canBorrowMoreBooks() {
        return borrowedBooks.size() < BORROW_LIMIT;
    }

    public void borrowBook(Book book) throws LibraryException {
        if (!canBorrowMoreBooks()) {
            throw new LibraryException("Student has reached the maximum borrow limit of 3 books.");
        }

        borrowedBooks.add(book);
    }

    public void returnBook(Book book) throws LibraryException {
        if (!borrowedBooks.contains(book)) {
            throw new LibraryException("This student did not borrow the selected book.");
        }

        borrowedBooks.remove(book);
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + getId());
        System.out.println("Student Name: " + getName());
        System.out.println("Department: " + department);
        System.out.println("Borrowed Books:");

        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed.");
        } else {
            for (Book book : borrowedBooks) {
                System.out.println("- " + book.getBookName() + " by " + book.getAuthorName());
            }
        }

        System.out.println("----------------------------------");
    }
}
