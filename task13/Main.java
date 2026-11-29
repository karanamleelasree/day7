public class Main {
    public static void main(String[] args) throws Exception {
        ProductDAO dao = new ProductDAO();

        System.out.println("All Product Records:");
        dao.loadCategories();

        dao.displayCategories();

        dao.searchCategory("Clothing");
        dao.searchCategory("Furniture");

        dao.addCategory("Books");
        dao.addCategory("Electronics");

        dao.removeCategory("Footwear");

        dao.displayCategories();

        dao.displayCount();
    }
}