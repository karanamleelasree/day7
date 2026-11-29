import java.sql.*;
import java.util.HashMap;

public class EmployeeDAO {
    HashMap<Integer, Employee> employees = new HashMap<>();

    public void loadEmployees() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");

        employees.clear();

        while (rs.next()) {
            Employee e = new Employee(
                rs.getInt("employee_id"),
                rs.getString("employee_name"),
                rs.getString("department"),
                rs.getDouble("salary")
            );

            employees.put(e.getEmployeeId(), e);
        }

        con.close();
    }

    public void insertEmployee(Employee e) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO employees VALUES(?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setString(3, e.getDepartment());
        ps.setDouble(4, e.getSalary());

        ps.executeUpdate();
        employees.put(e.getEmployeeId(), e);

        con.close();
        System.out.println("Employee inserted successfully");
    }

    public void displayEmployees() {
        System.out.println("\n--- EMPLOYEE DETAILS ---");

        for (var entry : employees.entrySet()) {
            entry.getValue().display();
        }
    }

    public void searchEmployee(int id) {
        Employee e = employees.get(id);

        if (e != null) {
            System.out.println("\nEmployee found:");
            e.display();
        } else {
            System.out.println("Employee not found");
        }
    }

    public void checkEmployee(int id) {
        if (employees.containsKey(id)) {
            System.out.println("Employee ID exists");
        } else {
            System.out.println("Employee ID does not exist");
        }
    }

    public void updateSalary(int id, double salary) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            Employee e = employees.get(id);

            if (e != null) {
                e.setSalary(salary);
            }

            System.out.println("Salary updated successfully");
        } else {
            System.out.println("Employee ID not found");
        }

        con.close();
    }

    public void deleteEmployee(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM employees WHERE employee_id = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            employees.remove(id);
            System.out.println("Employee deleted successfully");
        } else {
            System.out.println("Employee ID not found");
        }

        con.close();
    }

    public void displayDepartment(String department) {
        System.out.println("\n--- " + department + " EMPLOYEES ---");

        for (var entry : employees.entrySet()) {
            Employee e = entry.getValue();

            if (e.getDepartment().equalsIgnoreCase(department)) {
                e.display();
            }
        }
    }
}