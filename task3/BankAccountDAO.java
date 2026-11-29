import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BankAccountDAO {

    public void insertAccount(BankAccount a) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, a.getAccountId());
        ps.setString(2, a.getCustomerName());
        ps.setString(3, a.getAccountType());
        ps.setDouble(4, a.getBalance());

        ps.executeUpdate();

        System.out.println("Account created successfully");

        ps.close();
        con.close();
    }

    public void searchAccount(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM bank_accounts WHERE accountId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            display(rs);
        } else {
            System.out.println("Account not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void deposit(int id, double amount) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE bank_accounts SET balance = balance + ? WHERE accountId = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, amount);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Amount deposited successfully");
        else
            System.out.println("Account not found");

        ps.close();
        con.close();
    }

    public void withdraw(int id, double amount) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT balance FROM bank_accounts WHERE accountId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            double balance = rs.getDouble("balance");

            if (amount > 0 && balance >= amount) {
                String update = "UPDATE bank_accounts SET balance = balance - ? WHERE accountId = ?";
                PreparedStatement ps2 = con.prepareStatement(update);

                ps2.setDouble(1, amount);
                ps2.setInt(2, id);
                ps2.executeUpdate();

                System.out.println("Amount withdrawn successfully");
                ps2.close();
            } else {
                System.out.println("Insufficient balance or invalid amount");
            }
        } else {
            System.out.println("Account not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void display(ResultSet rs) throws Exception {
        System.out.println("Account ID: " + rs.getInt("accountId"));
        System.out.println("Customer Name: " + rs.getString("customerName"));
        System.out.println("Account Type: " + rs.getString("accountType"));
        System.out.println("Balance: " + rs.getDouble("balance"));
        System.out.println("----------------------");
    }
}
