import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductDAO implements ProductOperations {

    public void addProduct(Product p) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, p.getProductId());
        ps.setString(2, p.getProductName());
        ps.setString(3, p.getCategory());
        ps.setDouble(4, p.getPrice());
        ps.setInt(5, p.getStockQuantity());

        ps.executeUpdate();

        System.out.println("Product added successfully");

        ps.close();
        con.close();
    }

    public void viewProducts() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM products";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            display(rs);
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void searchProduct(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM products WHERE productId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            display(rs);
        } else {
            System.out.println("Product not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void updateProduct(int id, double price, int quantity) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE products SET price = ?, stockQuantity = ? WHERE productId = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, price);
        ps.setInt(2, quantity);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Product updated successfully");
        else
            System.out.println("Product not found");

        ps.close();
        con.close();
    }

    public void deleteProduct(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM products WHERE productId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Product deleted successfully");
        else
            System.out.println("Product not found");

        ps.close();
        con.close();
    }

    public void displayLowStock() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM products WHERE stockQuantity < 10";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        System.out.println("Low Stock Products:");

        while (rs.next()) {
            display(rs);
        }

        rs.close();
        ps.close();
        con.close();
    }

    private void display(ResultSet rs) throws Exception {
        System.out.println("Product ID: " + rs.getInt("productId"));
        System.out.println("Name: " + rs.getString("productName"));
        System.out.println("Category: " + rs.getString("category"));
        System.out.println("Price: " + rs.getDouble("price"));
        System.out.println("Stock: " + rs.getInt("stockQuantity"));
        System.out.println("----------------------");
    }
}