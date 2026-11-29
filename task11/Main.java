public class Main {
    public static void main(String[] args) throws Exception {
        StudentDAO dao = new StudentDAO();

        dao.loadStudents();

        Student s6 = new Student(106, "Arun", "CSE", 20, 81.5);
        dao.insertStudent(s6);

        dao.displayStudents();

        dao.searchStudent(102);

        dao.displayDepartment("CSE");

        dao.updateMarks(103, 95.0);

        dao.displayStudents();

        dao.deleteStudent(105);

        dao.displayStudents();

        dao.displayCount();
    }
}