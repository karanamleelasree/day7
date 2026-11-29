public class Main {
    public static void main(String[] args) throws Exception {

        ProductDAO dao = new ProductDAO();

        Product p1 = new Product(101, "Laptop", "Electronics", 50000, 5);
        Product p2 = new Product(102, "Mouse", "Electronics", 500, 25);
        Product p3 = new Product(103, "Keyboard", "Electronics", 1000, 8);

        dao.addProduct(p1);
        dao.addProduct(p2);
        dao.addProduct(p3);

        System.out.println("\nAll Products:");
        dao.viewProducts();

        System.out.println("\nSearch Product:");
        dao.searchProduct(101);

        System.out.println("\nUpdate Product:");
        dao.updateProduct(101, 55000, 15);

        System.out.println("\nLow Stock Products:");
        dao.displayLowStock();

        System.out.println("\nDelete Product:");
        dao.deleteProduct(102);

        System.out.println("\nFinal Product List:");
        dao.viewProducts();
    }
}