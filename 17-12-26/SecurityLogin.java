
class LoginSecurity {

    // Common maximum attempts
    static int maxAttempts;

    // Static block
    static {
        maxAttempts = 3;
        System.out.println("Login Security System Initialized!");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
        System.out.println("--------------------------------");
    }

    // Static method to check eligibility
    static boolean isEligible(User user) {
        return user.attempts < maxAttempts && !user.isLocked;
    }
}

class User {

    // Instance variables
    String username;
    String password;
    int attempts = 0;
    boolean isLocked = false;

    // Constructor
    User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Login method
    void login(String enteredPassword) {

        System.out.println("\nUser: " + username);

        if (!LoginSecurity.isEligible(this)) {
            System.out.println("Account is Locked!");
            return;
        }

        if (password.equals(enteredPassword)) {
            System.out.println("Login Successful!");
            attempts = 0;
        } else {
            attempts++;

            System.out.println("Incorrect Password!");
            System.out.println("Attempts Used: " + attempts);

            if (attempts >= LoginSecurity.maxAttempts) {
                isLocked = true;
                System.out.println("Account Locked!");
            } else {
                System.out.println("Remaining Attempts: "
                        + (LoginSecurity.maxAttempts - attempts));
            }
        }
    }
}

public class SecurityLogin {
    public static void main(String[] args) {

        // Creating three user accounts
        User u1 = new User("Akash", "java123");
        User u2 = new User("Rahul", "python123");
        User u3 = new User("Arun", "admin123");

        System.out.println("\n===== USER LOGIN PROCESS =====");

        // User 1: Successful login
        u1.login("java123");

        // User 2: Incorrect password
        u2.login("wrong");
        u2.login("wrong");

        // User 3: Account locking
        u3.login("wrong");
        u3.login("wrong");
        u3.login("wrong");

        // Trying again after account locking
        u3.login("admin123");

        System.out.println("\n===== ACCOUNT STATUS =====");

        System.out.println("Akash Eligible: "
                + LoginSecurity.isEligible(u1));

        System.out.println("Rahul Eligible: "
                + LoginSecurity.isEligible(u2));

        System.out.println("Arun Eligible: "
                + LoginSecurity.isEligible(u3));
    }
}
