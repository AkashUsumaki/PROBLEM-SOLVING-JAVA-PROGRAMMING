
class Vehicle {

    // Static variable
    static int totalVehicles = 0;

    // Instance variables
    String registrationNumber;
    String vehicleType;

    // Constructor
    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;

        totalVehicles++;

        System.out.println("Vehicle Registered Successfully!");
    }

    // Static method to compare vehicle categories
    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    // Display vehicle details
    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("-------------------------");
    }

    // Static method to display total vehicles
    static void displayCount() {
        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        // Creating vehicle objects
        Vehicle v1 = new Vehicle("TN38AB1234", "Car");
        Vehicle v2 = new Vehicle("TN38CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN38EF9012", "Car");

        System.out.println("\n===== VEHICLE DETAILS =====");

        v1.display();
        v2.display();
        v3.display();

        // Display total vehicle count
        Vehicle.displayCount();

        // Comparing vehicle categories
        System.out.println("\n===== CATEGORY COMPARISON =====");

        System.out.println("V1 and V2 belong to same category: "
                + Vehicle.compareCategory(v1, v2));

        System.out.println("V1 and V3 belong to same category: "
                + Vehicle.compareCategory(v1, v3));
    }
}
