import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        EmployeeDAO dao = new EmployeeDAO();

        dao.loadEmployees();

        Employee e6 = new Employee(106, "Arun", "Development", 55000);
        dao.insertEmployee(e6);

        dao.displayEmployees();

        dao.searchEmployee(102);

        dao.checkEmployee(103);
        dao.checkEmployee(110);

        dao.updateSalary(101, 65000);

        dao.displayEmployees();

        dao.displayDepartment("Testing");

        dao.deleteEmployee(105);

        dao.displayEmployees();

        System.out.println("\nTotal Employees: " + dao.employees.size());
    }
}
