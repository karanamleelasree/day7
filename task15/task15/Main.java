public class Main {
    public static void main(String[] args) throws Exception {
        StudentDAO dao = new StudentDAO();

        dao.loadStudents();

        dao.displayStudents();

        dao.searchStudent("Priya");
        dao.searchStudent("Arun");

        dao.addStudent("Arjun");
        dao.addStudent("Ravi");

        dao.removeStudent("Kiran");

        dao.displayStudents();

        dao.displayCount();
    }
}