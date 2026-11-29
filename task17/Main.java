public class Main {
    public static void main(String[] args) throws Exception {
        EmployeeDAO dao = new EmployeeDAO();

        dao.loadEmployees();

        dao.displaySalaries();

        dao.searchSalary(103);
        dao.searchSalary(110);

        dao.displayHighestSalary();
        dao.displayLowestSalary();
        dao.displayAverageSalary();

        dao.displayAbove50000();

        dao.updateSalary(104, 65000);

        dao.displaySalaries();

        dao.displayAllEmployees();
    }
}