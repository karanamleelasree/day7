public class Main {
    public static void main(String[] args) throws Exception {

        LibraryDAO dao = new LibraryDAO();

        Book b1 = new Book(101, "Java Programming", "James Gosling", 5);
        Book b2 = new Book(102, "Python Basics", "Guido van Rossum", 3);
        Book b3 = new Book(103, "Database Systems", "Korth", 2);

        dao.addBook(b1);
        dao.addBook(b2);
        dao.addBook(b3);

        LibraryMember m1 = new StudentMember(1, "Ravi");
        LibraryMember m2 = new FacultyMember(2, "Priya");

        dao.registerMember(m1);
        dao.registerMember(m2);

        System.out.println("\nAll Books:");
        dao.displayBooks();

        System.out.println("\nSearch Book:");
        dao.searchBook(101);

        System.out.println("\nIssue Book:");
        dao.issueBook(101);

        System.out.println("\nReturn Book:");
        dao.returnBook(102);

        System.out.println("\nAvailable Books:");
        dao.displayAvailableBooks();
    }
}