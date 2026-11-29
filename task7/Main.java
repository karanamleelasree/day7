public class Main {
    public static void main(String[] args) throws Exception {
        OrderDAO dao = new OrderDAO();

        Customer c1 = new Customer(101, "Ravi", "ravi@gmail.com");
        Customer c2 = new Customer(102, "Sita", "sita@gmail.com");

        Product p1 = new Product(201, "Laptop", 50000);
        Product p2 = new Product(202, "Headphones", 1500);
        Product p3 = new Product(203, "Keyboard", 2000);

        dao.insertCustomer(c1);
        dao.insertCustomer(c2);

        dao.insertProduct(p1);
        dao.insertProduct(p2);
        dao.insertProduct(p3);

        Order o1 = new Order(301, c1, p1, 1);
        Order o2 = new Order(302, c2, p2, 2);
        Order o3 = new Order(303, c1, p3, 3);

        dao.insertOrder(o1);
        dao.insertOrder(o2);
        dao.insertOrder(o3);

        dao.displayOrders();
    }
}