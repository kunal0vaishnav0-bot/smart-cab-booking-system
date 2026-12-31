package menu;

import dao.BookingDAO;
import model.Booking;
import model.Customer;

import java.util.ArrayList;

public class RideHistoryMenu {

    private Customer customer;

    public RideHistoryMenu(Customer customer) {

        this.customer = customer;

    }

    public void showRideHistory() {

        BookingDAO dao = new BookingDAO();

        ArrayList<Booking> bookings =
                dao.getBookingsByCustomer(customer.getCustomerId());

        if (bookings.isEmpty()) {

            System.out.println("\nNo Ride History Found.");

            return;

        }

        System.out.println("\n========== RIDE HISTORY ==========");

        for (Booking booking : bookings) {

            System.out.println("------------------------------");

            System.out.println("Booking ID : " + booking.getBookingId());

            System.out.println("Pickup : " + booking.getPickupLocation());

            System.out.println("Drop : " + booking.getDropLocation());

            System.out.println("Fare : ₹" + booking.getEstimatedFare());

            System.out.println("Status : " + booking.getBookingStatus());

        }

    }

}