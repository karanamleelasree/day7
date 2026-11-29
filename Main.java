public class Main {
    public static void main(String[] args) throws Exception {

        Student s1 = new Student(101, "Ravi", 20, "CSE", "ravi@gmail.com");
        Student s2 = new Student(102, "Priya", 19, "ECE", "priya@gmail.com");
        Student s3 = new Student(103, "Rahul", 21, "IT", "rahul@gmail.com");

        StudentDAO dao = new StudentDAO();

        dao.insertStudent(s1);
        dao.insertStudent(s2);
        dao.insertStudent(s3);

        System.out.println("\nAll Student Details:");

        dao.displayStudents();
    }
}
