import java.sql.*;

public class VehicleDAO {

    public void insertVehicle(Vehicle v) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO vehicles VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, v.getVehicleId());
        ps.setString(2, v.getVehicleName());
        ps.setString(3, v.getVehicleType());
        ps.setDouble(4, v.getRentPerDay());
        ps.setString(5, v.getAvailability());

        ps.executeUpdate();
        con.close();

        System.out.println("Vehicle inserted successfully");
    }

    public void displayAvailableVehicles() throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM vehicles WHERE availability = 'Available'";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        System.out.println("\n--- AVAILABLE VEHICLES ---");

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("vehicleId"));
            System.out.println("Name: " + rs.getString("vehicleName"));
            System.out.println("Type: " + rs.getString("vehicleType"));
            System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
            System.out.println("Availability: " + rs.getString("availability"));
            System.out.println("-------------------------");
        }

        con.close();
    }

    public void searchVehicle(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM vehicles WHERE vehicleId = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("\n--- VEHICLE DETAILS ---");
            System.out.println("ID: " + rs.getInt("vehicleId"));
            System.out.println("Name: " + rs.getString("vehicleName"));
            System.out.println("Type: " + rs.getString("vehicleType"));
            System.out.println("Rent Per Day: " + rs.getDouble("rentPerDay"));
            System.out.println("Availability: " + rs.getString("availability"));
        } else {
            System.out.println("Vehicle not found");
        }

        con.close();
    }

    public void updateAvailability(int id, String availability) throws Exception {
        Connection con = DBConnection.getConnection();

        String query = "UPDATE vehicles SET availability = ? WHERE vehicleId = ?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, availability);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Vehicle availability updated successfully");
        } else {
            System.out.println("Vehicle ID not found");
        }

        con.close();
    }
}