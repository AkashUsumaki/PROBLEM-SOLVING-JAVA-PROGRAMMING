
import java.util.Arrays;
import java.util.List;

class resetShift {

    static List<String> resetShiftRoster(
            String[] roster,
            String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {
            "Manager",
            "Developer",
            "Tester"
        };

        List<String> list =
                resetShiftRoster(roster, "OPEN");

        System.out.println(list);

        // Modify an existing element
        list.set(0, "Admin");

        System.out.println(Arrays.toString(roster));

        // Structural modification is not allowed
        try {
            list.add("Designer");
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Cannot add new elements");
        }
    }
}
