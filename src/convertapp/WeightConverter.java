import java.util.Scanner;

public class WeightConverter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask the user to enter weight in kilograms
        System.out.print("Enter weight in KG: ");
        double kg = input.nextDouble();

        // Convert KG to pounds
        double pounds = kg * 2.20462;

        // Display result
        System.out.println("Weight in Pounds: " + pounds);

        input.close();
    }
}