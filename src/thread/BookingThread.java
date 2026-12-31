package thread;

import model.Booking;
import service.BookingService;

public class BookingThread extends Thread {

    private Booking booking;

    private double baseFare;

    private double farePerKm;
    private boolean bookingSuccessful;

    public BookingThread(Booking booking,
                         double baseFare,
                         double farePerKm) {

        this.booking = booking;
        this.baseFare = baseFare;
        this.farePerKm = farePerKm;

    }

    public boolean isBookingSuccessful(){

        return bookingSuccessful;

    }

    @Override
    public void run() {

        BookingService service =
                new BookingService();


        bookingSuccessful =
                service.createBooking(
                        booking,
                        baseFare,
                        farePerKm);
        if (bookingSuccessful) {

            System.out.println(
                    getName() +
                            " Booking Successful");

        } else {

            System.out.println(
                    getName() +
                            " Booking Failed");

        }
    }

}