public class Main {
    public static void main(String[] args) throws Exception {

        EmployeeDAO dao = new EmployeeDAO();

        Employee e1 = new Employee(101, "Ravi", "Developer", 30000, "CSE");
        Employee e2 = new Employee(102, "Priya", "Tester", 25000, "IT");

        dao.insertEmployee(e1);
        dao.insertEmployee(e2);

        System.out.println("\nSearch Employee:");
        dao.searchEmployee(101);

        System.out.println("\nUpdate Salary:");
        dao.updateSalary(101, 35000);

        System.out.println("\nSalary Increment:");
        dao.updateSalary(102, 10, true);

        System.out.println("\nUpdated Employee Details:");
        dao.displayAllEmployees();
    }
}
