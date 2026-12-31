package report;

import model.Booking;

public class ReceiptGenerator {

    public void printReceipt(Booking booking) {

        System.out.println();

        System.out.println("====================================================");
        System.out.println("              CAB BOOKING RECEIPT");
        System.out.println("====================================================");

        System.out.println("Booking Code   : " + booking.getBookingCode());

        System.out.println("Customer       : " + booking.getCustomerName());

        System.out.println("Driver         : " + booking.getDriverName());

        System.out.println("Cab Number     : " + booking.getCabNumber());

        System.out.println("Cab Type       : " + booking.getCabType());

        System.out.println("-----------------------------------------------");

        System.out.println("Pickup         : " + booking.getPickupLocation());

        System.out.println("Destination    : " + booking.getDropLocation());

        System.out.println("Passengers     : " + booking.getPassengerCount());

        System.out.println("Luggage        : " + booking.getLuggageCount());

        System.out.println("Distance       : " +
                booking.getEstimatedDistance() + " KM");

        System.out.println("Fare           : ₹" +
                booking.getEstimatedFare());

        System.out.println("Booking Time   : " +
                booking.getBookingDate());

        System.out.println("Ride Status    : " +
                booking.getBookingStatus());

        System.out.println("====================================================");

    }

}