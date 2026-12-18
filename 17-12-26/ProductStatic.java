
class Inventory {

    // Static variable
    static double taxPercentage;

    // Static block
    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Loaded!");
        System.out.println("Initial Tax: " + taxPercentage + "%");
        System.out.println("--------------------------------");
    }

    // Static method to update tax
    static void updateTax(double newTax) {
        taxPercentage = newTax;
        System.out.println("\nTax Updated Successfully!");
        System.out.println("New Tax Percentage: " + taxPercentage + "%");
    }

    // Static method to calculate final price
    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }
}

class Product {

    // Instance variables
    int productID;
    String productName;
    double price;

    // Constructor
    Product(int productID, String productName, double price) {
        this.productID = productID;
        this.productName = productName;
        this.price = price;
    }

    // Display product details
    void display() {
        System.out.println("Product ID: " + productID);
        System.out.println("Product Name: " + productName);
        System.out.println("Original Price: Rs." + price);
        System.out.println("Tax Percentage: "
                + Inventory.taxPercentage + "%");

        System.out.printf("Final Price: Rs.%.2f%n",
                Inventory.calculateFinalPrice(price));

        System.out.println("-------------------------");
    }
}

public class ProductStatic {
    public static void main(String[] args) {

        // Creating multiple product objects
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 3000);

        System.out.println("\n===== INITIAL PRODUCT PRICES =====");

        p1.display();
        p2.display();
        p3.display();

        // Updating common tax percentage
        Inventory.updateTax(12.0);

        System.out.println("\n===== UPDATED PRODUCT PRICES =====");

        p1.display();
        p2.display();
        p3.display();

        // Direct calculation without creating object
        System.out.println("\n===== DIRECT PRICE CALCULATION =====");

        double finalPrice = Inventory.calculateFinalPrice(10000);

        System.out.printf("Original Price: Rs.10000%n");
        System.out.printf("Final Price: Rs.%.2f%n", finalPrice);
    }
}
