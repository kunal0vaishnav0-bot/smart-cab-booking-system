package thread;

import model.Booking;

public class BookingStimulation {

    public static void simulate() {

        for(int i=1;i<=5;i++){

            Booking booking =
                    new Booking();

            booking.setCustomerId(i);

            booking.setPickupLocation(
                    "Location "+i);

            booking.setDropLocation(
                    "Destination "+i);

            booking.setPassengerCount(2);

            booking.setLuggageCount(1);

            booking.setEstimatedDistance(15);

            BookingThread thread =
                    new BookingThread(
                            booking,
                            50,
                            12);

            thread.setName(
                    "Customer-"+i);

            thread.start();

        }

    }

}