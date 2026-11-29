import java.sql.*;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.Collections;

public class EmployeeDAO {
    TreeMap<Integer, Double> salaryMap = new TreeMap<Integer, Double>();
    ArrayList<Employee> employees = new ArrayList<Employee>();

    public void loadEmployees() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");

        salaryMap.clear();
        employees.clear();

        while (rs.next()) {
            Employee e = new Employee(
                rs.getInt("employee_id"),
                rs.getString("employee_name"),
                rs.getString("department"),
                rs.getDouble("salary")
            );

            employees.add(e);
            salaryMap.put(e.getEmployeeId(), e.getSalary());
        }

        con.close();
    }

    public void displaySalaries() {
        System.out.println("\nEmployee Salaries in ID Order:");

        for (Integer id : salaryMap.keySet()) {
            System.out.println(id + " : " + salaryMap.get(id));
        }
    }

    public void searchSalary(int id) {
        if (salaryMap.containsKey(id)) {
            System.out.println("Employee ID: " + id);
            System.out.println("Salary: " + salaryMap.get(id));
        } else {
            System.out.println("Employee not found");
        }
    }

    public void displayHighestSalary() {
        if (!salaryMap.isEmpty()) {
            System.out.println("\nHighest Salary: " +
                Collections.max(salaryMap.values()));
        }
    }

    public void displayLowestSalary() {
        if (!salaryMap.isEmpty()) {
            System.out.println("Lowest Salary: " +
                Collections.min(salaryMap.values()));
        }
    }

    public void displayAverageSalary() {
        if (!salaryMap.isEmpty()) {
            double total = 0;

            for (Double salary : salaryMap.values()) {
                total += salary;
            }

            System.out.println("Average Salary: " +
                (total / salaryMap.size()));
        }
    }

    public void displayAbove50000() {
        System.out.println("\nEmployees Earning Above 50000:");

        for (Employee e : employees) {
            if (e.getSalary() > 50000) {
                e.display();
            }
        }
    }

    public void updateSalary(int id, double newSalary) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE employees SET salary=? WHERE employee_id=?"
        );

        ps.setDouble(1, newSalary);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            salaryMap.put(id, newSalary);

            for (Employee e : employees) {
                if (e.getEmployeeId() == id) {
                    e.setSalary(newSalary);
                    break;
                }
            }

            System.out.println("Salary updated successfully");
        } else {
            System.out.println("Employee not found");
        }

        con.close();
    }

    public void displayAllEmployees() {
        System.out.println("\nAll Employee Records:");

        for (Employee e : employees) {
            e.display();
        }
    }
}