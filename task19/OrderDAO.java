import java.sql.*;
import java.util.LinkedHashMap;
import java.util.LinkedList;

public class OrderDAO {
    LinkedHashMap<Integer, Order> orders = new LinkedHashMap<Integer, Order>();
    LinkedList<Order> pendingOrders = new LinkedList<Order>();

    public void loadOrders() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM orders");

        orders.clear();
        pendingOrders.clear();

        while (rs.next()) {
            Order o = new Order(
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status")
            );

            orders.put(o.getOrderId(), o);

            if (o.getOrderStatus().equalsIgnoreCase("Pending")) {
                pendingOrders.add(o);
            }
        }

        con.close();
    }

    public void displayAllOrders() {
        System.out.println("\nAll Orders:");
        for (Order o : orders.values()) {
            o.display();
        }
    }

    public void displayPendingOrders() {
        System.out.println("\nPending Orders:");
        for (Order o : pendingOrders) {
            o.display();
        }
    }

    public void processFirstOrder() throws Exception {
        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders");
            return;
        }

        Order o = pendingOrders.removeFirst();

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "UPDATE orders SET order_status=? WHERE order_id=?"
        );

        ps.setString(1, "Completed");
        ps.setInt(2, o.getOrderId());

        ps.executeUpdate();
        con.close();

        o.setOrderStatus("Completed");

        System.out.println("\nProcessed Order:");
        o.display();
    }

    public void insertOrder(Order o) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO orders VALUES (?, ?, ?, ?, ?)"
        );

        ps.setInt(1, o.getOrderId());
        ps.setString(2, o.getCustomerName());
        ps.setString(3, o.getProductName());
        ps.setDouble(4, o.getTotalAmount());
        ps.setString(5, o.getOrderStatus());

        ps.executeUpdate();

        orders.put(o.getOrderId(), o);

        if (o.getOrderStatus().equalsIgnoreCase("Pending")) {
            pendingOrders.add(o);
        }

        con.close();
        System.out.println("Order inserted successfully");
    }

    public void deleteOrder(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM orders WHERE order_id=?"
        );

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            Order o = orders.remove(id);
            pendingOrders.remove(o);
            System.out.println("Order deleted successfully");
        } else {
            System.out.println("Order not found");
        }

        con.close();
    }
}