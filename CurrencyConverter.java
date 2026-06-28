import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Currency Converter");

        System.out.print("Enter amount in INR: ");
        double inr = sc.nextDouble();

        double usd = inr / 83.20;

        System.out.printf("USD = %.2f", usd);

        sc.close();
    }
}