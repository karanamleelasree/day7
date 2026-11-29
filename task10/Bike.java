public class Bike extends Vehicle {

    public Bike(int vehicleId, String vehicleName, double rentPerDay, String availability) {
        super(vehicleId, vehicleName, rentPerDay, availability);
    }

    @Override
    public double calculateRent(int days) {
        return getRentPerDay() * days;
    }

    @Override
    public String getVehicleType() {
        return "Bike";
    }
}