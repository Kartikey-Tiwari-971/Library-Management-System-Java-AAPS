import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Library library = new Library();
    private static Librarian librarian = new Librarian(1, "College Librarian");

    public static void main(String[] args) {
        System.out.println("Welcome to College Library Management System");
        librarian.displayDetails();

        boolean running = true;
        while (running) {
            displayMenu();

            try {
                int choice = readInt("Enter your choice: ");
                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        librarian.viewAllBooks(library);
                        break;
                    case 3:
                        addStudent();
                        break;
                    case 4:
                        issueBook();
                        break;
                    case 5:
                        returnBook();
                        break;
                    case 6:
                        viewStudentDetails();
                        break;
                    case 7:
                        running = false;
                        System.out.println("Thank you for using the Library Management System.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please choose between 1 and 7.");
                }
            } catch (LibraryException exception) {
                System.out.println("Error: " + exception.getMessage());
            } catch (InputMismatchException exception) {
                System.out.println("Invalid input. Please enter numbers where required.");
                scanner.nextLine();
            }

            System.out.println();
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.println("3. Add Student");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. View Student Details");
        System.out.println("7. Exit");
    }

    private static void addBook() {
        int bookId = readInt("Enter Book ID: ");
        scanner.nextLine();
        System.out.print("Enter Book Name: ");
        String bookName = scanner.nextLine();
        System.out.print("Enter Author Name: ");
        String authorName = scanner.nextLine();

        Book book = new Book(bookId, bookName, authorName);
        librarian.addBook(library, book);
    }

    private static void addStudent() {
        int studentId = readInt("Enter Student ID: ");
        scanner.nextLine();
        System.out.print("Enter Student Name: ");
        String studentName = scanner.nextLine();
        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        Student student = new Student(studentId, studentName, department);
        library.addStudent(student);
    }

    private static void issueBook() throws LibraryException {
        int bookId = readInt("Enter Book ID to issue: ");
        int studentId = readInt("Enter Student ID: ");
        librarian.issueBook(library, bookId, studentId);
    }

    private static void returnBook() throws LibraryException {
        int bookId = readInt("Enter Book ID to return: ");
        int studentId = readInt("Enter Student ID: ");
        librarian.acceptReturnedBook(library, bookId, studentId);
    }

    private static void viewStudentDetails() throws LibraryException {
        int studentId = readInt("Enter Student ID: ");
        library.displayStudentDetails(studentId);
    }

    private static int readInt(String message) {
        System.out.print(message);
        return scanner.nextInt();
    }

}
