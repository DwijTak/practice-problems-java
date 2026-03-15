/**
 * Level 2 Practice Problem 1
 * Compute area of a triangle in square cm and square inches
 */

import java.util.Scanner;

class TriangleArea {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Taking base and height input
        System.out.print("Enter base in cm: ");
        double base = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = input.nextDouble();

        // Area in square cm
        double areaCm = 0.5 * base * height;

        // Conversion factor
        double inchToCm = 2.54;

        // Convert square cm to square inches
        double areaInches = areaCm / (inchToCm * inchToCm);

        // Display result
        System.out.println("The Area of the triangle in sq in is " + areaInches +
                " and sq cm is " + areaCm);

        input.close();
    }
}