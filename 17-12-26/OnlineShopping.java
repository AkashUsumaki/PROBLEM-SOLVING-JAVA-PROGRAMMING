
class ShoppingCart {

    // Instance variables
    String customerName;
    int cartCount = 0;

    // Static variable
    static int totalProducts = 0;

    // Constructor
    ShoppingCart(String customerName) {
        this.customerName = customerName;
    }

    // Add products to individual cart
    void addProducts(int quantity) {

        cartCount += quantity;

        totalProducts += quantity;

        System.out.println(quantity + " products added to " + customerName + "'s cart.");
    }

    // Display individual cart details
    void displayCart() {

        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartCount);    }

    static void displayTotalProducts() {

        System.out.println("Total Products Added: " + totalProducts);
    }
}

public class OnlineShopping {

    public static void main(String[] args) {

        // Creating customer objects
        ShoppingCart c1 = new ShoppingCart("Akash");
        ShoppingCart c2 = new ShoppingCart("Arun");
        ShoppingCart c3 = new ShoppingCart("Rahul");

        // Adding products
        c1.addProducts(3);
                c2.addProducts(2);
        c3.addProducts(4);

        System.out.println("\nIndividual Cart Details");

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        // Display overall product count
        ShoppingCart.displayTotalProducts();
    }
}
