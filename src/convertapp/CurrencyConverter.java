package convertapp;

import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask user to enter amount in USD
        System.out.print("Enter amount in USD: ");
        double usd = input.nextDouble();

        // Exchange rate from USD to SEK
        double exchangeRate = 10.5;

        // Convert USD to Swedish Krona
        double sek = usd * exchangeRate;

        // Display the result
        System.out.println("Amount in SEK: " + sek);

        input.close();
    }
}