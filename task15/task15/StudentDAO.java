import java.sql.*;
import java.util.LinkedHashSet;

public class StudentDAO {
    LinkedHashSet<String> students = new LinkedHashSet<String>();

    public void loadStudents() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");

        students.clear();

        while (rs.next()) {
            students.add(rs.getString("student_name"));
        }

        con.close();
    }

    public void displayStudents() {
        System.out.println("\nUnique Student Names:");
        for (String name : students) {
            System.out.println(name);
        }
    }

    public void searchStudent(String name) {
        if (students.contains(name)) {
            System.out.println(name + " exists");
        } else {
            System.out.println(name + " does not exist");
        }
    }

    public void addStudent(String name) {
        if (students.add(name)) {
            System.out.println(name + " added successfully");
        } else {
            System.out.println(name + " already exists");
        }
    }

    public void removeStudent(String name) {
        if (students.remove(name)) {
            System.out.println(name + " removed successfully");
        } else {
            System.out.println(name + " not found");
        }
    }

    public void displayCount() {
        System.out.println("\nTotal Unique Students: " + students.size());
    }
}