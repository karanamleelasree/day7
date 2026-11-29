public class Main {
    public static void main(String[] args) throws Exception {
        ProductDAO dao = new ProductDAO();

        dao.loadProducts();

        dao.displayProducts();

        dao.searchPrice(101);
        dao.searchPrice(110);

        dao.displayExpensiveProducts();

        dao.updatePrice(103, 4500);

        dao.displayProducts();
    }
}