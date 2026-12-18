
class ElectricityBoard {

    // Common electricity rate for all consumers
    static double pricePerUnit = 5.50;

    // Static method to update electricity rate
    static void updateRate(double newRate) {
        pricePerUnit = newRate;
        System.out.println("\nElectricity rate updated to Rs." + pricePerUnit);
    }

    // Static method to calculate bill without object
    static double calculateBill(double units) {
        return units * pricePerUnit;
    }
}

class Consumer {

    // Instance variables
    int consumerNumber;
    double unitsConsumed;

    // Constructor
    Consumer(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    // Display consumer bill
    void displayBill() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Price Per Unit: Rs." + ElectricityBoard.pricePerUnit);
        System.out.println("Total Bill: Rs." +
                           ElectricityBoard.calculateBill(unitsConsumed));
        System.out.println("-----------------------------");
    }
}

public class ElectricBill {
    public static void main(String[] args) {

        // Creating multiple consumer objects
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);
        Consumer c3 = new Consumer(103, 150);

        System.out.println("===== INITIAL ELECTRICITY BILLS =====");

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Updating common electricity rate
        ElectricityBoard.updateRate(7.00);

        System.out.println("\n===== UPDATED ELECTRICITY BILLS =====");

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Calculating bill without creating consumer object
        double bill = ElectricityBoard.calculateBill(250);

        System.out.println("===== DIRECT BILL CALCULATION =====");
        System.out.println("Units Consumed: 250");
        System.out.println("Bill Amount: Rs." + bill);
    }
}
