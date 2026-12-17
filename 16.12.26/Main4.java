import java.util.Arrays;

class Main4 {

    static double[] computeDailyBalances(double initialCapital, double[] factors) {

        double[] balances = Arrays.copyOf(factors, factors.length);

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] = balances[i] * initialCapital;
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        Arrays.stream(result).forEach(System.out::println);
    }
}