package Reflection;

import java.util.Scanner;

class GeopoliticalZone {
    public static void main(String[] args) {

        String[] northCentral = {"Benue", "FCT", "Kogi", "Kwara", "Nasarawa", "Niger", "Plateau"};
        String[] northEast = {"Adamawa", "Bauchi", "Borno", "Gombe", "Taraba", "Yobe"};
        String[] northWest = {"Kaduna", "Katsina", "Kano", "Kebbi", "Sokoto", "Jigawa", "Zamfara"};
        String[] southEast = {"Abia", "Anambra", "Ebonyi", "Enugu", "Imo"};
        String[] southSouth = {"Bayelsa", "Rivers", "Cross-River", "Edo", "Delta", "Akwa-Ibom"};
        String[] southWest = {"Lagos", "Oyo", "Ondo", "Ogun", "Ekiti", "Osun"};

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a state: ");
        String state = input.nextLine();

        Zone result = null;

        for (String value : northCentral) {
            if (value.equalsIgnoreCase(state)) {
                result = Zone.NORTHCENTRAL;
            }
        }
        for (String value : northEast) {
            if (value.equalsIgnoreCase(state)) {
                result = Zone.NORTHEAST;
            }
        }
        for (String value : northWest) {
            if (value.equalsIgnoreCase(state)) {
                result = Zone.NORTHWEST;
            }
        }
        for (String value : southEast) {
            if (value.equalsIgnoreCase(state)) {
                result = Zone.SOUTHEAST;
            }
        }
        for (String value : southSouth) {
            if (value.equalsIgnoreCase(state)) {
                result = Zone.SOUTHSOUTH;
            }
        }
        for (String value : southWest) {
            if (value.equalsIgnoreCase(state)) {
                result = Zone.SOUTHWEST;
            }
        }

        if (result != null) {
            System.out.println(state + " belongs to: " + result);
        } else {
            System.out.println("State not found!");
        }

    }
}
