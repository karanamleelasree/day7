import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;

public class BookDAO {
    ArrayList<Book> books = new ArrayList<Book>();
    HashSet<String> authors = new HashSet<String>();

    public void loadBooks() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM books");

        books.clear();
        authors.clear();

        while (rs.next()) {
            Book b = new Book(
                rs.getInt("book_id"),
                rs.getString("book_name"),
                rs.getString("author"),
                rs.getString("category"),
                rs.getInt("available_copies")
            );

            books.add(b);
            authors.add(b.getAuthor());
        }

        con.close();
    }

    public void displayBooks() {
        System.out.println("\nAll Books:");
        for (Book b : books) {
            b.display();
        }
    }

    public void displayAuthors() {
        System.out.println("\nUnique Authors:");
        for (String author : authors) {
            System.out.println(author);
        }
    }

    public void searchBook(int id) {
        for (Book b : books) {
            if (b.getBookId() == id) {
                System.out.println("\nBook Found:");
                b.display();
                return;
            }
        }

        System.out.println("Book not found");
    }

    public void displayCategory(String category) {
        System.out.println("\nBooks in " + category + " Category:");

        for (Book b : books) {
            if (b.getCategory().equalsIgnoreCase(category)) {
                b.display();
            }
        }
    }

    public void insertBook(Book b) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO books VALUES (?, ?, ?, ?, ?)"
        );

        ps.setInt(1, b.getBookId());
        ps.setString(2, b.getBookName());
        ps.setString(3, b.getAuthor());
        ps.setString(4, b.getCategory());
        ps.setInt(5, b.getAvailableCopies());

        ps.executeUpdate();

        books.add(b);
        authors.add(b.getAuthor());

        con.close();
        System.out.println("Book inserted successfully");
    }

    public void updateCopies(int id, int copies) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE books SET available_copies=? WHERE book_id=?"
        );

        ps.setInt(1, copies);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            for (Book b : books) {
                if (b.getBookId() == id) {
                    b.setAvailableCopies(copies);
                    break;
                }
            }

            System.out.println("Available copies updated successfully");
        } else {
            System.out.println("Book not found");
        }

        con.close();
    }

    public void deleteBook(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM books WHERE book_id=?"
        );

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            for (int i = 0; i < books.size(); i++) {
                if (books.get(i).getBookId() == id) {
                    books.remove(i);
                    break;
                }
            }

            authors.clear();

            for (Book b : books) {
                authors.add(b.getAuthor());
            }

            System.out.println("Book deleted successfully");
        } else {
            System.out.println("Book not found");
        }

        con.close();
    }

    public void displayUniqueAuthors() {
        System.out.println("\nUnique Authors Using HashSet:");
        for (String author : authors) {
            System.out.println(author);
        }
    }
}