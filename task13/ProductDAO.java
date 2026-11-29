import java.sql.*;
import java.util.HashSet;

public class ProductDAO {
    HashSet<String> categories = new HashSet<String>();

    public void loadCategories() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM products");

        while (rs.next()) {
            Product p = new Product(
                rs.getInt("product_id"),
                rs.getString("product_name"),
                rs.getString("category"),
                rs.getDouble("price")
            );

            p.display();
            categories.add(p.getCategory());
        }

        con.close();
    }

    public void displayCategories() {
        System.out.println("\nUnique Categories:");
        for (String category : categories) {
            System.out.println(category);
        }
    }

    public void searchCategory(String category) {
        if (categories.contains(category)) {
            System.out.println(category + " category exists");
        } else {
            System.out.println(category + " category does not exist");
        }
    }

    public void addCategory(String category) {
        if (categories.add(category)) {
            System.out.println(category + " category added");
        } else {
            System.out.println(category + " category already exists");
        }
    }

    public void removeCategory(String category) {
        if (categories.remove(category)) {
            System.out.println(category + " category removed");
        } else {
            System.out.println(category + " category not found");
        }
    }

    public void displayCount() {
        System.out.println("Total Unique Categories: " + categories.size());
    }
}