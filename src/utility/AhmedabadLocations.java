package utility;

import java.util.Scanner;

public class AhmedabadLocations {

    private static final String[] locations = {

            "Gota",
            "Chandkheda",
            "Motera",
            "Sabarmati",
            "Ranip",
            "Naranpura",
            "Navrangpura",
            "CG Road",
            "Ashram Road",
            "Usmanpura",
            "Vastrapur",
            "Satellite",
            "Bodakdev",
            "Thaltej",
            "Science City",
            "SG Highway",
            "Prahlad Nagar",
            "Makarba",
            "Sarkhej",
            "Bopal",
            "South Bopal",
            "Iskcon Cross Road",
            "Paldi",
            "Ellis Bridge",
            "Ambawadi",
            "Law Garden",
            "Nehrunagar",
            "Maninagar",
            "Kankaria",
            "Airport",
            "Kalupur Railway Station",
            "Naroda",
            "Nikol",
            "Odhav",
            "Vatva",
            "CTM",
            "Vasna",
            "Juhapura",
            "Ghodasar",
            "Memnagar"

    };

    public static String selectPickup(Scanner sc) {

        System.out.println("\nSelect Pickup Location");

        for (int i = 0; i < locations.length; i++) {

            System.out.println((i + 1) + ". " + locations[i]);

        }

        System.out.print("Enter Choice : ");

        int choice = sc.nextInt();

        return locations[choice - 1];

    }

    public static String selectDestination(Scanner sc, String pickup) {

        while (true) {

            System.out.println("\nSelect Destination");

            for (int i = 0; i < locations.length; i++) {

                System.out.println((i + 1) + ". " + locations[i]);

            }

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            String destination = locations[choice - 1];

            if (destination.equalsIgnoreCase(pickup)) {

                System.out.println("Pickup and Destination cannot be the same.");

            } else {

                return destination;

            }

        }

    }

}