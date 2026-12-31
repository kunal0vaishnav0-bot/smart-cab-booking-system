package utility;

import java.util.HashMap;
import java.util.Map;

public class AhmedabadDistance {

    private static final Map<String, int[]> locations = new HashMap<>();

    static {

        locations.put("Gota", new int[]{2,18});
        locations.put("Chandkheda", new int[]{3,20});
        locations.put("Motera", new int[]{5,19});
        locations.put("Sabarmati", new int[]{6,17});
        locations.put("Ranip", new int[]{5,16});
        locations.put("Naranpura", new int[]{8,15});
        locations.put("Navrangpura", new int[]{10,14});
        locations.put("CG Road", new int[]{11,13});
        locations.put("Ashram Road", new int[]{10,12});
        locations.put("Usmanpura", new int[]{9,13});
        locations.put("Vastrapur", new int[]{15,15});
        locations.put("Satellite", new int[]{16,14});
        locations.put("Bodakdev", new int[]{17,16});
        locations.put("Thaltej", new int[]{18,18});
        locations.put("Science City", new int[]{20,20});
        locations.put("SG Highway", new int[]{21,18});
        locations.put("Prahlad Nagar", new int[]{18,11});
        locations.put("Makarba", new int[]{19,10});
        locations.put("Sarkhej", new int[]{20,8});
        locations.put("Bopal", new int[]{24,7});
        locations.put("South Bopal", new int[]{25,5});
        locations.put("Iskcon Cross Road", new int[]{17,13});
        locations.put("Paldi", new int[]{12,10});
        locations.put("Ellis Bridge", new int[]{11,11});
        locations.put("Ambawadi", new int[]{13,12});
        locations.put("Law Garden", new int[]{12,13});
        locations.put("Nehrunagar", new int[]{15,12});
        locations.put("Maninagar", new int[]{14,5});
        locations.put("Kankaria", new int[]{13,4});
        locations.put("Airport", new int[]{8,24});
        locations.put("Kalupur Railway Station", new int[]{10,7});
        locations.put("Naroda", new int[]{18,25});
        locations.put("Nikol", new int[]{22,22});
        locations.put("Odhav", new int[]{22,18});
        locations.put("Vatva", new int[]{20,2});
        locations.put("CTM", new int[]{18,4});
        locations.put("Vasna", new int[]{11,7});
        locations.put("Juhapura", new int[]{16,9});
        locations.put("Ghodasar", new int[]{16,3});
        locations.put("Memnagar", new int[]{14,17});

    }

    public static double getDistance(String pickup, String destination) {

        if (pickup.equalsIgnoreCase(destination)) {
            return 1.0;
        }

        int[] p1 = locations.get(pickup);
        int[] p2 = locations.get(destination);

        if (p1 == null || p2 == null) {
            return 10.0;
        }

        double distance = Math.sqrt(
                Math.pow(p1[0] - p2[0], 2)
                        + Math.pow(p1[1] - p2[1], 2)
        );

        return Math.round(distance * 1.8 * 10.0) / 10.0;

    }

}