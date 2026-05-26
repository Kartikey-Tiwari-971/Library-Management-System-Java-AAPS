import java.util.ArrayList;
import java.util.List;

public class Library implements LibraryOperations {
    private List<Book> books;
    private List<Student> students;

    public Library() {
        this.books = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    public void addBook(Book book) {
        addBook(book, true);
    }

    public void addBook(Book book, boolean showMessage) {
        books.add(book);
        if (showMessage) {
            System.out.println("Book added successfully.");
        }
    }

    public void addStudent(Student student) {
        addStudent(student, true);
    }

    public void addStudent(Student student, boolean showMessage) {
        students.add(student);
        if (showMessage) {
            System.out.println("Student added successfully.");
        }
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        for (Book book : books) {
            book.displayDetails();
        }
    }

    public void displayStudentDetails(int studentId) throws LibraryException {
        Student student = findStudentById(studentId);
        student.displayDetails();
    }

    public Book findBookById(int bookId) throws LibraryException {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }

        throw new LibraryException("Book not found.");
    }

    public Student findStudentById(int studentId) throws LibraryException {
        for (Student student : students) {
            if (student.getId() == studentId) {
                return student;
            }
        }

        throw new LibraryException("Student not found.");
    }

    @Override
    public void issueBook(int bookId, int studentId) throws LibraryException {
        Book book = findBookById(bookId);
        Student student = findStudentById(studentId);

        if (!book.isAvailable()) {
            throw new LibraryException("Book is already issued.");
        }

        student.borrowBook(book);
        book.setAvailable(false);
        System.out.println("Book issued successfully.");
    }

    @Override
    public void returnBook(int bookId, int studentId) throws LibraryException {
        Book book = findBookById(bookId);
        Student student = findStudentById(studentId);

        student.returnBook(book);
        book.setAvailable(true);
        System.out.println("Book returned successfully.");
    }
}
