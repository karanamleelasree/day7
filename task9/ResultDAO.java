import java.sql.*;

public class ResultDAO implements ResultOperations {

    public void insertResult(StudentResult s) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO exam_results VALUES(?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, s.getResultId());
        ps.setInt(2, s.getStudentId());
        ps.setString(3, s.getStudentName());
        ps.setString(4, s.getSubject());
        ps.setInt(5, s.getMarks());
        ps.setString(6, s.getResult());

        ps.executeUpdate();
        con.close();

        System.out.println("Result inserted successfully");
    }

    public void retrieveResults(int studentId) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM exam_results WHERE studentId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n--- STUDENT RESULTS ---");

        boolean found = false;

        while (rs.next()) {
            found = true;
            System.out.println("Result ID: " + rs.getInt("resultId"));
            System.out.println("Student ID: " + rs.getInt("studentId"));
            System.out.println("Name: " + rs.getString("studentName"));
            System.out.println("Subject: " + rs.getString("subject"));
            System.out.println("Marks: " + rs.getInt("marks"));
            System.out.println("Result: " + rs.getString("result"));
            System.out.println("----------------------");
        }

        if (!found) {
            System.out.println("Student results not found");
        }

        con.close();
    }

    public void updateMarks(int resultId, int marks) throws Exception {
        Connection con = DBConnection.getConnection();

        String result = marks >= 35 ? "Pass" : "Fail";

        String query = "UPDATE exam_results SET marks = ?, result = ? WHERE resultId = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, marks);
        ps.setString(2, result);
        ps.setInt(3, resultId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Marks updated successfully");
        } else {
            System.out.println("Result ID not found");
        }

        con.close();
    }

    public void deleteResult(int resultId) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM exam_results WHERE resultId = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, resultId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Result deleted successfully");
        } else {
            System.out.println("Result ID not found");
        }

        con.close();
    }

    public void displayAbove80() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM exam_results WHERE marks > 80";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- STUDENTS ABOVE 80 MARKS ---");

        while (rs.next()) {
            System.out.println(
                rs.getInt("studentId") + " | " +
                rs.getString("studentName") + " | " +
                rs.getString("subject") + " | " +
                rs.getInt("marks")
            );
        }

        con.close();
    }

    public void calculateAverage() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT AVG(marks) AS average_marks FROM exam_results";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        if (rs.next()) {
            System.out.println("\nAverage Marks: " + rs.getDouble("average_marks"));
        }

        con.close();
    }

    public void displayHighestMarks() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT MAX(marks) AS highest_marks FROM exam_results";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        if (rs.next()) {
            System.out.println("Highest Marks: " + rs.getInt("highest_marks"));
        }

        con.close();
    }
}