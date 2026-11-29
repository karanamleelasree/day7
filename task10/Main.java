public class Main {
    public static void main(String[] args) throws Exception {

        VehicleDAO dao = new VehicleDAO();

        Vehicle v1 = new Car(101, "Toyota", 3000, "Available");
        Vehicle v2 = new Bike(102, "Honda", 1000, "Available");
        Vehicle v3 = new Truck(103, "Tata Truck", 5000, "Available");

        dao.insertVehicle(v1);
        dao.insertVehicle(v2);
        dao.insertVehicle(v3);

        dao.displayAvailableVehicles();

        dao.searchVehicle(102);

        dao.updateAvailability(101, "Rented");

        dao.displayAvailableVehicles();

        Vehicle[] vehicles = {v1, v2, v3};

        System.out.println("\n--- RENTAL CHARGES FOR 3 DAYS ---");

        for (Vehicle v : vehicles) {
            System.out.println("Vehicle: " + v.getVehicleName());
            System.out.println("Type: " + v.getVehicleType());
            System.out.println("Rent: " + v.calculateRent(3));
            System.out.println("-------------------------");
        }
    }
}