import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {
    ArrayList<Student> students = new ArrayList<>();

    public void loadStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        students.clear();

        while (rs.next()) {
            Student s = new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("department"),
                rs.getInt("age"),
                rs.getDouble("marks")
            );

            students.add(s);
        }

        con.close();
    }

    public void insertStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO students VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getStudentName());
        ps.setString(3, s.getDepartment());
        ps.setInt(4, s.getAge());
        ps.setDouble(5, s.getMarks());

        ps.executeUpdate();
        students.add(s);

        con.close();
        System.out.println("Student inserted successfully");
    }

    public void displayStudents() {
        System.out.println("\n--- STUDENT DETAILS ---");

        for (Student s : students) {
            s.display();
        }
    }

    public void searchStudent(int id) {
        boolean found = false;

        for (Student s : students) {
            if (s.getStudentId() == id) {
                System.out.println("\nStudent found:");
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }
    }

    public void displayDepartment(String department) {
        System.out.println("\n--- " + department + " STUDENTS ---");

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(department)) {
                s.display();
            }
        }
    }

    public void updateMarks(int id, double marks) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE students SET marks = ? WHERE student_id = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setDouble(1, marks);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            for (Student s : students) {
                if (s.getStudentId() == id) {
                    s.setMarks(marks);
                    break;
                }
            }

            System.out.println("Marks updated successfully");
        } else {
            System.out.println("Student ID not found in database");
        }

        con.close();
    }

    public void deleteStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM students WHERE student_id = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            students.removeIf(s -> s.getStudentId() == id);
            System.out.println("Student deleted successfully");
        } else {
            System.out.println("Student ID not found in database");
        }

        con.close();
    }

    public void displayCount() {
        System.out.println("\nTotal Students: " + students.size());
    }
}