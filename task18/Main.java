public class Main {
    public static void main(String[] args) throws Exception {
        BookDAO dao = new BookDAO();

        dao.loadBooks();

        dao.displayBooks();

        dao.displayAuthors();

        dao.searchBook(103);
        dao.searchBook(110);

        dao.displayCategory("Programming");

        dao.updateCopies(101, 10);

        Book b = new Book(107, "Five Point Someone", "Chetan Bhagat", "Novel", 5);
        dao.insertBook(b);

        dao.deleteBook(105);

        dao.displayBooks();

        dao.displayUniqueAuthors();

        System.out.println("\nTotal Books: " + dao.books.size());
        System.out.println("Total Unique Authors: " + dao.authors.size());
    }
}