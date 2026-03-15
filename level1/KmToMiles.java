/**
 * Level 1 Practice Problem 3
 * Convert distance from kilometers to miles
 */

class KmToMiles {

    public static void main(String[] args) {

        double distanceKm = 10.8;

        double kmToMilesFactor = 1.6;

        double distanceMiles = distanceKm / kmToMilesFactor;

        System.out.println("The distance " + distanceKm +
                " km in miles is " + distanceMiles);

    }
}