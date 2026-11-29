import java.sql.*;
import java.util.Map;
import java.util.TreeMap;

public class CustomerDAO {
    TreeMap<Integer, Customer> customers = new TreeMap<Integer, Customer>();

    public void loadCustomers() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM customers");

        customers.clear();

        while (rs.next()) {
            Customer c = new Customer(
                rs.getInt("customer_id"),
                rs.getString("customer_name"),
                rs.getString("phone_number"),
                rs.getString("city")
            );

            customers.put(c.getCustomerId(), c);
        }

        con.close();
    }

    public void displayCustomers() {
        System.out.println("\nCustomers in Ascending Order:");
        for (Map.Entry<Integer, Customer> entry : customers.entrySet()) {
            entry.getValue().display();
        }
    }

    public void searchCustomer(int id) {
        Customer c = customers.get(id);

        if (c != null) {
            System.out.println("\nCustomer Found:");
            c.display();
        } else {
            System.out.println("Customer not found");
        }
    }

    public void displayFirstCustomer() {
        if (!customers.isEmpty()) {
            System.out.println("\nFirst Customer ID: " + customers.firstKey());
            customers.get(customers.firstKey()).display();
        }
    }

    public void displayLastCustomer() {
        if (!customers.isEmpty()) {
            System.out.println("\nLast Customer ID: " + customers.lastKey());
            customers.get(customers.lastKey()).display();
        }
    }

    public void updatePhone(int id, String phone) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE customers SET phone_number=? WHERE customer_id=?"
        );

        ps.setString(1, phone);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            Customer c = customers.get(id);

            if (c != null) {
                c.setPhoneNumber(phone);
            }

            System.out.println("Phone number updated successfully");
        } else {
            System.out.println("Customer not found");
        }

        con.close();
    }

    public void displayUsingEntrySet() {
        System.out.println("\nDisplaying Customers Using entrySet():");

        for (Map.Entry<Integer, Customer> entry : customers.entrySet()) {
            System.out.println("Key: " + entry.getKey());
            entry.getValue().display();
        }
    }

    public void displayCount() {
        System.out.println("\nTotal Customers: " + customers.size());
    }
}