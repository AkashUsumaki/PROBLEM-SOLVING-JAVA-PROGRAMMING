import java.util.Arrays;

public class Q08_ImmutableBooking {

    static class Booking {
        private final String guestName;
        private final int roomNumber;
        private final String[] services;

        Booking(String guestName, int roomNumber, String[] services) {
            this.guestName = guestName;
            this.roomNumber = roomNumber;
            this.services = services.clone(); // Defensive copy.
        }

        Booking(Booking other) {
            this(other.guestName, other.roomNumber, other.services);
        }

        String getGuestName() {
            return guestName;
        }

        int getRoomNumber() {
            return roomNumber;
        }

        String[] getServices() {
            return services.clone(); // Never expose the original array.
        }

        void display() {
            System.out.println("Guest: " + guestName);
            System.out.println("Room: " + roomNumber);
            System.out.println("Services: " + Arrays.toString(services));
        }
    }

    public static void main(String[] args) {
        String[] originalServices = {"Spa", "Breakfast"};
        Booking booking = new Booking("Arun", 205, originalServices);

        // Changing the original array should not change the booking.
        originalServices[0] = "Changed service";

        // Changing the array returned by the getter should not change it either.
        String[] returnedServices = booking.getServices();
        returnedServices[1] = "Changed breakfast";

        Booking copiedBooking = new Booking(booking);

        System.out.println("Original booking:");
        booking.display();

        System.out.println("\nCopied booking:");
        copiedBooking.display();
    }
}
