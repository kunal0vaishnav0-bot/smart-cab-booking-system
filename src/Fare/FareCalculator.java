package Fare;

public class FareCalculator {

    public static double calculateFare(double distance,double baseFare,double perKm){

        return baseFare + (distance * perKm);

    }

}