public class Main {
    public static void main(String[] args) throws Exception {

        EmployeeDAO dao = new EmployeeDAO();

        Department d1 = new Department(1, "Development");
        Department d2 = new Department(2, "Testing");
        Department d3 = new Department(3, "Management");

        Employee e1 = new Developer(101, "Ravi", 50000, d1);
        Employee e2 = new Tester(102, "Sita", 40000, d2);
        Employee e3 = new Manager(103, "Rahul", 80000, d3);
        Employee e4 = new Developer(104, "Kiran", 60000, d1);

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);
        dao.insertEmployee(e3);
        dao.insertEmployee(e4);

        dao.displayEmployeesDepartmentWise();

        dao.searchEmployee(102);

        dao.displayEmployeeDepartmentNames();

        Employee[] employees = {e1, e2, e3, e4};

        System.out.println("\n--- EMPLOYEE BONUSES ---");

        for (Employee e : employees) {
            System.out.println("Name: " + e.getEmployeeName());
            System.out.println("Designation: " + e.getDesignation());
            System.out.println("Bonus: " + e.calculateBonus());
            System.out.println("-------------------------");
        }
    }
}