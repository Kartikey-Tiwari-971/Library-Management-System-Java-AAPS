public interface LibraryOperations {
    void issueBook(int bookId, int studentId) throws LibraryException;

    void returnBook(int bookId, int studentId) throws LibraryException;
}
