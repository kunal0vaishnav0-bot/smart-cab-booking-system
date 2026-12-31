package menu;

import model.Booking;
import model.Customer;
import service.BookingService;
import thread.BookingThread;
import utility.AhmedabadDistance;
import utility.AhmedabadLocations;
import utility.IdGenerator;
import validation.BookingValidator;

import java.util.Scanner;

public class BookingMenu {

    private Customer customer;
    private Scanner sc;

    public BookingMenu(Customer customer) {

        this.customer = customer;
        sc = new Scanner(System.in);

    }

    public void bookRide() {

        Booking booking = new Booking();
        booking.setBookingCode(
                IdGenerator.bookingId()
        );

        booking.setCustomerId(customer.getCustomerId());

        System.out.println("\n==================================");
        System.out.println("         BOOK YOUR RIDE");
        System.out.println("==================================");


        // Select Pickup
        booking.setPickupLocation(
                AhmedabadLocations.selectPickup(sc)
        );

        // Select Destination
        booking.setDropLocation(
                AhmedabadLocations.selectDestination(
                        sc,
                        booking.getPickupLocation()
                )
        );

        System.out.print("Number of Passengers : ");
        int passengers = sc.nextInt();

        System.out.print("Number of Luggage : ");
        int luggage = sc.nextInt();

        // Calculate Distance Automatically
        double distance = AhmedabadDistance.getDistance(
                booking.getPickupLocation(),
                booking.getDropLocation()
        );

        booking.setEstimatedDistance(distance);

        System.out.println("Estimated Distance : " + distance + " KM");

        try {

            BookingValidator.validate(
                    passengers,
                    luggage,
                    distance
            );

        } catch (Exception e) {

            System.out.println(e.getMessage());
            return;

        }

        booking.setPassengerCount(passengers);
        booking.setLuggageCount(luggage);

        double baseFare = 0;
        double farePerKm = 0;

        // Smart Cab Recommendation

        if (passengers <= 4 && luggage <= 2) {

            System.out.println("\nRecommended Cab : MINI");

            baseFare = 50;
            farePerKm = 12;

        } else if (passengers <= 4 && luggage <= 3) {

            System.out.println("\nRecommended Cab : SEDAN");

            baseFare = 70;
            farePerKm = 15;

        } else if (passengers <= 7 && luggage <= 6) {

            System.out.println("\nRecommended Cab : SUV");

            baseFare = 120;
            farePerKm = 20;

        } else {

            System.out.println("\nRecommended Cab : LUXURY");

            baseFare = 250;
            farePerKm = 35;

        }

        BookingThread thread =
                new BookingThread(
                        booking,
                        baseFare,
                        farePerKm);

        thread.start();

        try {

            thread.join();

        } catch (Exception e) {

            e.printStackTrace();

        }

        boolean booked = thread.isBookingSuccessful();

        if (booked) {

            PaymentMenu payment =
                    new PaymentMenu(
                            booking.getEstimatedFare());

            payment.paymentMenu();

        } else {

            System.out.println();

            System.out.println("Ride was not booked.");

        }
    }
}