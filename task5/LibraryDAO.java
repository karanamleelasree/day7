import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LibraryDAO {

    public void addBook(Book b) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO books VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, b.getBookId());
        ps.setString(2, b.getBookName());
        ps.setString(3, b.getAuthor());
        ps.setInt(4, b.getAvailableCopies());

        ps.executeUpdate();
        System.out.println("Book added successfully");

        ps.close();
        con.close();
    }

    public void displayBooks() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM books";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            display(rs);
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void searchBook(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM books WHERE bookId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            display(rs);
        } else {
            System.out.println("Book not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void registerMember(LibraryMember m) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO members VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, m.getMemberId());
        ps.setString(2, m.getMemberName());
        ps.setString(3, m.getMemberType());

        ps.executeUpdate();

        System.out.println(m.getMemberType() + " registered successfully");
        System.out.println("Borrow Limit: " + m.calculateBorrowLimit());

        ps.close();
        con.close();
    }

    public void issueBook(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId = ? AND availableCopies > 0";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Book issued successfully");
        else
            System.out.println("Book not available");

        ps.close();
        con.close();
    }

    public void returnBook(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Book returned successfully");
        else
            System.out.println("Book not found");

        ps.close();
        con.close();
    }

    public void displayAvailableBooks() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM books WHERE availableCopies > 0";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        System.out.println("Available Books:");

        while (rs.next()) {
            display(rs);
        }

        rs.close();
        ps.close();
        con.close();
    }

    private void display(ResultSet rs) throws Exception {
        System.out.println("Book ID: " + rs.getInt("bookId"));
        System.out.println("Book Name: " + rs.getString("bookName"));
        System.out.println("Author: " + rs.getString("author"));
        System.out.println("Available Copies: " + rs.getInt("availableCopies"));
        System.out.println("----------------------");
    }
}
