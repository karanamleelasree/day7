import dao.StudentDAO;

public class Main {
    public static void main(String[] args) throws Exception {
        StudentDAO dao = new StudentDAO();

        dao.loadData();

        dao.displayStudents();

        dao.searchStudent(103);
        dao.searchStudent(110);

        dao.displayDepartments();

        dao.displayUniqueMarks();

        dao.calculateAverage();

        dao.displayAbove80();

        dao.updateMarks(1, 95);

        dao.deleteStudent(104);

        dao.displayStudents();

        dao.displayDepartments();

        dao.displayUniqueMarks();

        dao.displayAcademicReport();

        dao.displayCollectionSizes();
    }
}