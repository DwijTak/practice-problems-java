/**
 * Level 3 Practice Problem 1
 * Convert Celsius to Fahrenheit
 */

import java.util.Scanner;

class TemperatureConversion {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Take input
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // Convert
        double fahrenheitResult = (celsius * 9 / 5) + 32;

        // Output
        System.out.println("The " + celsius +
                " celsius is " + fahrenheitResult + " fahrenheit");

        input.close();
    }
}