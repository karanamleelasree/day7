import java.sql.*;

public class EmployeeDAO {

    public void insertEmployee(Employee e) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO employees VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setDouble(3, e.getSalary());
        ps.setInt(4, e.getDepartment().getDepartmentId());
        ps.setString(5, e.getDesignation());

        ps.executeUpdate();
        con.close();
    }

    public void displayEmployeesDepartmentWise() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT e.employee_id, e.employee_name, e.salary, " +
                       "e.designation, d.department_name " +
                       "FROM employees e JOIN departments d " +
                       "ON e.department_id = d.department_id " +
                       "ORDER BY d.department_name";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- EMPLOYEES DEPARTMENT WISE ---");

        while (rs.next()) {
            System.out.println("Employee ID: " + rs.getInt("employee_id"));
            System.out.println("Name: " + rs.getString("employee_name"));
            System.out.println("Salary: " + rs.getDouble("salary"));
            System.out.println("Designation: " + rs.getString("designation"));
            System.out.println("Department: " + rs.getString("department_name"));
            System.out.println("-------------------------");
        }

        con.close();
    }

    public void searchEmployee(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT e.employee_id, e.employee_name, e.salary, " +
                       "e.designation, d.department_name " +
                       "FROM employees e JOIN departments d " +
                       "ON e.department_id = d.department_id " +
                       "WHERE e.employee_id = ?";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("\n--- EMPLOYEE DETAILS ---");
            System.out.println("Employee ID: " + rs.getInt("employee_id"));
            System.out.println("Name: " + rs.getString("employee_name"));
            System.out.println("Salary: " + rs.getDouble("salary"));
            System.out.println("Designation: " + rs.getString("designation"));
            System.out.println("Department: " + rs.getString("department_name"));
        } else {
            System.out.println("Employee not found.");
        }

        con.close();
    }

    public void displayEmployeeDepartmentNames() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT e.employee_name, d.department_name " +
                       "FROM employees e JOIN departments d " +
                       "ON e.department_id = d.department_id";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- EMPLOYEE AND DEPARTMENT NAMES ---");

        while (rs.next()) {
            System.out.println(rs.getString("employee_name") + " - " +
                               rs.getString("department_name"));
        }

        con.close();
    }
}