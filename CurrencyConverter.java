public class CurrencyConverter {

    private static final double USD_RATE = 0.335;
    private static final double EUR_RATE = 0.288;

    public static double convertRubToUsd(double rubles) {
        return rubles * USD_RATE;
    }

    public static double convertRubToEur(double rubles) {
        return rubles * EUR_RATE;
    }

}