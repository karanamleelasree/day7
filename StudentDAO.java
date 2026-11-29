import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public void insertStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getStudentName());
        ps.setInt(3, s.getAge());
        ps.setString(4, s.getDepartment());
        ps.setString(5, s.getEmail());

        ps.executeUpdate();

        System.out.println("Student inserted successfully");

        ps.close();
        con.close();
    }

    public void displayStudents() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM students";

        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("Student ID: " + rs.getInt("studentId"));
            System.out.println("Name: " + rs.getString("studentName"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Email: " + rs.getString("email"));
            System.out.println("----------------------");
        }

        rs.close();
        ps.close();
        con.close();
    }
}
