import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {

    public void insertEmployee(Employee e) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setString(3, e.getDesignation());
        ps.setDouble(4, e.getSalary());
        ps.setString(5, e.getDepartment());

        ps.executeUpdate();

        System.out.println("Employee inserted successfully");

        ps.close();
        con.close();
    }

    public void searchEmployee(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM employees WHERE employeeId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            display(rs);
        } else {
            System.out.println("Employee not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void updateSalary(int id, double newSalary) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE employees SET salary = ? WHERE employeeId = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, newSalary);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Salary updated successfully");
        else
            System.out.println("Employee not found");

        ps.close();
        con.close();
    }

    public void updateSalary(int id, double percentage, boolean increment) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE employeeId = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, percentage);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Salary incremented by " + percentage + "%");
        else
            System.out.println("Employee not found");

        ps.close();
        con.close();
    }

    public void displayAllEmployees() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM employees";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            display(rs);
        }

        rs.close();
        ps.close();
        con.close();
    }

    private void display(ResultSet rs) throws Exception {
        System.out.println("Employee ID: " + rs.getInt("employeeId"));
        System.out.println("Name: " + rs.getString("employeeName"));
        System.out.println("Designation: " + rs.getString("designation"));
        System.out.println("Salary: " + rs.getDouble("salary"));
        System.out.println("Department: " + rs.getString("department"));
        System.out.println("----------------------");
    }
}
