public class Main {
    public static void main(String[] args) throws Exception {

        BankAccountDAO dao = new BankAccountDAO();

        BankAccount a1 = new SavingsAccount(101, "Ravi", 10000);
        BankAccount a2 = new CurrentAccount(102, "Priya", 20000);

        dao.insertAccount(a1);
        dao.insertAccount(a2);

        System.out.println("\nSearch Account:");
        dao.searchAccount(101);

        System.out.println("\nDeposit:");
        dao.deposit(101, 5000);

        System.out.println("\nWithdraw:");
        dao.withdraw(102, 3000);

        System.out.println("\nUpdated Account Details:");
        dao.searchAccount(101);
        dao.searchAccount(102);

        System.out.println("\nInterest:");
        System.out.println("Savings Interest: " + a1.calculateInterest());
        System.out.println("Current Interest: " + a2.calculateInterest());
    }
}
