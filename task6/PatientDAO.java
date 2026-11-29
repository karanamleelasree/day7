import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {

    public void registerPatient(Patient p) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, p.getPatientId());
        ps.setString(2, p.getName());
        ps.setInt(3, p.getAge());
        ps.setString(4, p.getDisease());
        ps.setString(5, p.getDoctorName());
        ps.setDouble(6, p.getConsultationFee());

        ps.executeUpdate();

        System.out.println("Patient registered successfully");

        ps.close();
        con.close();
    }

    public void displayPatients() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM patients";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            display(rs);
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void searchPatient(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM patients WHERE patientId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            display(rs);
        } else {
            System.out.println("Patient not found");
        }

        rs.close();
        ps.close();
        con.close();
    }

    public void updateDoctor(int id, String doctorName) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE patients SET doctorName = ? WHERE patientId = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, doctorName);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Doctor assignment updated successfully");
        else
            System.out.println("Patient not found");

        ps.close();
        con.close();
    }

    public void deletePatient(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM patients WHERE patientId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Patient deleted successfully");
        else
            System.out.println("Patient not found");

        ps.close();
        con.close();
    }

    private void display(ResultSet rs) throws Exception {
        System.out.println("Patient ID: " + rs.getInt("patientId"));
        System.out.println("Patient Name: " + rs.getString("patientName"));
        System.out.println("Age: " + rs.getInt("age"));
        System.out.println("Disease: " + rs.getString("disease"));
        System.out.println("Doctor Name: " + rs.getString("doctorName"));
        System.out.println("Consultation Fee: " + rs.getDouble("consultationFee"));
        System.out.println("----------------------");
    }
}