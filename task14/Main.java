public class Main {
    public static void main(String[] args) throws Exception {
        CustomerDAO dao = new CustomerDAO();

        dao.loadCustomers();

        dao.displayCustomers();

        dao.searchCustomer(103);

        dao.displayFirstCustomer();

        dao.displayLastCustomer();

        dao.updatePhone(103, "8888888888");

        dao.displayUsingEntrySet();

        dao.displayCount();
    }
}