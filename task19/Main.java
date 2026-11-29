public class Main {
    public static void main(String[] args) throws Exception {
        OrderDAO dao = new OrderDAO();

        dao.loadOrders();

        dao.displayAllOrders();

        dao.displayPendingOrders();

        dao.processFirstOrder();

        dao.displayPendingOrders();

        dao.displayAllOrders();
    }
}