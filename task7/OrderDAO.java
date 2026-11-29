import java.sql.*;

public class OrderDAO {

    public void insertCustomer(Customer c) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO customers VALUES(?,?,?)"
        );

        ps.setInt(1, c.getCustomerId());
        ps.setString(2, c.getCustomerName());
        ps.setString(3, c.getEmail());

        ps.executeUpdate();
        con.close();
    }

    public void insertProduct(Product p) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO products VALUES(?,?,?)"
        );

        ps.setInt(1, p.getProductId());
        ps.setString(2, p.getProductName());
        ps.setDouble(3, p.getPrice());

        ps.executeUpdate();
        con.close();
    }

    public void insertOrder(Order o) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO orders VALUES(?,?,?,?,?)"
        );

        ps.setInt(1, o.getOrderId());
        ps.setInt(2, o.getCustomer().getCustomerId());
        ps.setInt(3, o.getProduct().getProductId());
        ps.setInt(4, o.getQuantity());
        ps.setDouble(5, o.getTotalAmount());

        ps.executeUpdate();
        con.close();
    }

    public void displayOrders() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT c.customer_name, p.product_name, " +
                       "o.quantity, o.total_amount " +
                       "FROM orders o " +
                       "JOIN customers c ON o.customer_id = c.customer_id " +
                       "JOIN products p ON o.product_id = p.product_id";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- ORDER DETAILS ---");

        while (rs.next()) {
            System.out.println("Customer Name: " + rs.getString("customer_name"));
            System.out.println("Product Name: " + rs.getString("product_name"));
            System.out.println("Quantity: " + rs.getInt("quantity"));
            System.out.println("Total Amount: " + rs.getDouble("total_amount"));
            System.out.println("-------------------------");
        }

        con.close();
    }
}