package datastructure;

import model.Driver;

public class SuitabilityCalculator {

    /*
        Suitability Score

        Rating × 10
      + Experience × 2
      + Capacity Match Bonus
      + Luggage Match Bonus

    */

    public static double calculateScore(Driver driver,
                                        boolean capacityMatched,
                                        boolean luggageMatched) {

        double score = 0;

        score += driver.getRating() * 10;

        score += driver.getExperience() * 2;

        if (capacityMatched)
            score += 30;

        if (luggageMatched)
            score += 20;

        return score;
    }

}