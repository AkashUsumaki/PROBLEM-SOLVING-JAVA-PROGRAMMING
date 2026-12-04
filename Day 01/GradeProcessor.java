
import java.util.Scanner;

public class GradeProcessor {

    // Check whether at least two subjects have marks >= 35
    static boolean checkSubjects(int m1, int m2, int m3) {

        System.out.println("Checking individual subject marks...");

        return (m1 >= 35 && m2 >= 35) ||
               (m1 >= 35 && m3 >= 35) ||
               (m2 >= 35 && m3 >= 35);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 4; i++) {

            System.out.println("\nStudent " + i);

            // Read three subject marks
            System.out.print("Enter Java mark: ");
            int m1 = sc.nextInt();

            System.out.print("Enter Python mark: ");
            int m2 = sc.nextInt();

            System.out.print("Enter C mark: ");
            int m3 = sc.nextInt();

            // Read three subject weights
            System.out.print("Enter Java weight: ");
            double w1 = sc.nextDouble();

            System.out.print("Enter Python weight: ");
            double w2 = sc.nextDouble();

            System.out.print("Enter C weight: ");
            double w3 = sc.nextDouble();

            // Calculate weighted average
            double totalWeight = w1 + w2 + w3;

            if (totalWeight <= 0) {
                System.out.println("Invalid weights!");
                continue;
            }

            double average =
                (m1 * w1 + m2 * w2 + m3 * w3) / totalWeight;

            // Grade using ternary operator only
            String grade = (average >= 90) ? "A" :
                           (average >= 75) ? "B" :
                           (average >= 60) ? "C" : "F";

            // Pass check using && and ||
            boolean pass = (average >= 40) &&
                           checkSubjects(m1, m2, m3);

            // Display results
            System.out.println("\n--- Student Result ---");

            System.out.printf("Weighted Average: %.2f%n", average);
            System.out.println("Grade: " + grade);
            System.out.println("Pass Status: " +
                               (pass ? "PASS" : "FAIL"));
        }

        sc.close();
    }
}
