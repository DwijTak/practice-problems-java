/**
 * Level 1 Practice Problem 1
 * Compute Harry's age in 2024
 */

class HarryAge {

    public static void main(String[] args) {

        String name = "Harry";

        int birthYear = 2000;
        int currentYear = 2024;

        int age = currentYear - birthYear;

        System.out.println(name + "'s age in " + currentYear + " is " + age);

    }
}