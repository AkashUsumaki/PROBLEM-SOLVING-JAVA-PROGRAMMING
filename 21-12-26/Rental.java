// Abstract Base Class
abstract class Vehicle {
    // Registration number cannot be changed after registration
    final String registrationNumber;
    protected double rentalRate; // Rate per day

    // Constructor
    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    // Abstract method: Charge calculation differs for each vehicle category
    public abstract double calculateCategoryCharge(int days);

    // Common method to calculate the final rental amount (final to keep billing consistent)
    public final double calculateRentalAmount(int days) {
        double baseAmount = calculateCategoryCharge(days);
        double tax = baseAmount * 0.10; // 10% standard service tax
        return baseAmount + tax;
    }

    // Common display method
    public void displayDetails(int days) {
        System.out.println("----------------------------------------");
        System.out.println("Registration No : " + registrationNumber);
        System.out.println("Rate per Day    : ₹" + rentalRate);
        System.out.println("Rental Days     : " + days);
        System.out.println("Total Amount    : ₹" + calculateRentalAmount(days) + " (incl. 10% tax)");
    }
}

// Subclass 1: Car
class Car extends Vehicle {
    private boolean hasAC;
    private static final double AC_CHARGE_PER_DAY = 300.0;

    Car(String registrationNumber, double rentalRate, boolean hasAC) {
        super(registrationNumber, rentalRate);
        this.hasAC = hasAC;
    }

    // Car rule: Base rate + optional AC charge per day
    @Override
    public double calculateCategoryCharge(int days) {
        double charge = rentalRate * days;
        if (hasAC) {
            charge += AC_CHARGE_PER_DAY * days;
        }
        return charge;
    }
}

// Subclass 2: Bike
class Bike extends Vehicle {
    private static final double HELMET_FEE = 50.0;

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    // Bike rule: Base rate + flat helmet fee (10% discount if rented for 5+ days)
    @Override
    public double calculateCategoryCharge(int days) {
        double charge = (rentalRate * days) + HELMET_FEE;
        if (days >= 5) {
            charge *= 0.90; // 10% long-rental discount
        }
        return charge;
    }
}

// Driver Class
public class Rental {
    public static void main(String[] args) {
        // Parent references demonstrating runtime polymorphism
        Vehicle car = new Car("TN-37-AB-1234", 1500.0, true);
        Vehicle bike = new Bike("TN-37-XY-9876", 400.0);

        System.out.println("=== Car Rental Summary ===");
        car.displayDetails(3);

        System.out.println("\n=== Bike Rental Summary ===");
        bike.displayDetails(5);
    }
}