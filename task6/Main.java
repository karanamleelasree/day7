public class Main {
    public static void main(String[] args) throws Exception {

        PatientDAO dao = new PatientDAO();

        Patient p1 = new Patient(101, "Ravi", 20, "Fever", "Dr. Kumar", 500);
        Patient p2 = new Patient(102, "Priya", 22, "Headache", "Dr. Suresh", 600);
        Patient p3 = new Patient(103, "Rahul", 25, "Cold", "Dr. Kumar", 400);

        dao.registerPatient(p1);
        dao.registerPatient(p2);
        dao.registerPatient(p3);

        System.out.println("\nAll Patients:");
        dao.displayPatients();

        System.out.println("\nSearch Patient:");
        dao.searchPatient(101);

        System.out.println("\nUpdate Doctor Assignment:");
        dao.updateDoctor(101, "Dr. Ramesh");

        System.out.println("\nUpdated Patient Details:");
        dao.searchPatient(101);

        System.out.println("\nDelete Patient:");
        dao.deletePatient(103);

        System.out.println("\nFinal Patient List:");
        dao.displayPatients();

        System.out.println("\nDoctor Details:");
        Doctor d1 = new Doctor("Dr. Kumar", 45, "General Physician");
        d1.displayDetails();
    }
}