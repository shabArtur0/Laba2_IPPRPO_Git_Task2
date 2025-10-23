import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите сумму в рублях: ");
        double rubles = scanner.nextDouble();

        double dollars = CurrencyConverter.convertRubToUsd(rubles);
        double euros = CurrencyConverter.convertRubToEur(rubles);

        System.out.printf("Сумма в долларах: %.2f%n", dollars);
        System.out.printf("Сумма в евро: %.2f%n", euros);

        scanner.close();
    }
}