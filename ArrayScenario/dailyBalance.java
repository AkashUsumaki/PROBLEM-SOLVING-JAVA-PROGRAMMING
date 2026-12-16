import java.util.Arrays;
class dailyBalance {
    static double[] computeDailyBalances(
        double initialCapital, double[] factors) {
        double[] balances = factors.clone();
        Arrays.parallelPrefix(
            balances,
            (a, b) -> a * b
        );
        Arrays.setAll(
            balances,
            i -> balances[i] * initialCapital
        );
        boolean valid = Arrays.stream(balances)
                              .allMatch(Double::isFinite);
        if (!valid) {
            throw new IllegalArgumentException("Invalid balance");
        }
        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result =
                computeDailyBalances(initialCapital, factors);

        System.out.println(Arrays.toString(result));
    }
}
