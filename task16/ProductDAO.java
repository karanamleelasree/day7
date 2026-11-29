import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

public class ProductDAO {
    ArrayList<Product> products = new ArrayList<Product>();
    HashMap<Integer, Double> priceMap = new HashMap<Integer, Double>();

    public void loadProducts() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        products.clear();
        priceMap.clear();

        while (rs.next()) {
            Product p = new Product(
                rs.getInt("product_id"),
                rs.getString("product_name"),
                rs.getDouble("price"),
                rs.getInt("stock_quantity")
            );

            products.add(p);
            priceMap.put(p.getProductId(), p.getPrice());
        }

        con.close();
    }

    public void displayProducts() {
        System.out.println("\nAll Products:");
        for (Product p : products) {
            p.display();
        }
    }

    public void searchPrice(int id) {
        if (priceMap.containsKey(id)) {
            System.out.println("Product ID: " + id);
            System.out.println("Price: " + priceMap.get(id));
        } else {
            System.out.println("Product not found");
        }
    }

    public void displayExpensiveProducts() {
        System.out.println("\nProducts Above 5000:");

        for (Product p : products) {
            if (p.getPrice() > 5000) {
                p.display();
            }
        }
    }

    public void updatePrice(int id, double newPrice) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE products SET price=? WHERE product_id=?"
        );

        ps.setDouble(1, newPrice);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            for (Product p : products) {
                if (p.getProductId() == id) {
                    p.setPrice(newPrice);
                    break;
                }
            }

            priceMap.put(id, newPrice);
            System.out.println("Price updated successfully");
        } else {
            System.out.println("Product not found");
        }

        con.close();
    }
}