package menu;

import dao.BookingDAO;
import model.Customer;
import service.FeedbackService;

import java.util.Scanner;

public class FeedbackMenu {

    private Customer customer;

    Scanner sc = new Scanner(System.in);

    public FeedbackMenu(Customer customer) {

        this.customer = customer;

    }

    public void giveFeedback() {

        BookingDAO bookingDAO = new BookingDAO();

        int bookingId = bookingDAO.getLastBookingId();

        if (bookingId == -1) {

            System.out.println("No Completed Ride Found.");

            return;

        }

        System.out.println("\n========== FEEDBACK ==========");

        System.out.print("Rating (1-5): ");

        int rating = sc.nextInt();

        sc.nextLine();

        System.out.print("Comments: ");

        String comment = sc.nextLine();

        FeedbackService service = new FeedbackService();

        boolean success = service.submitFeedback(
                bookingId,
                customer.getCustomerId(),
                rating,
                comment);

        if (success) {

            System.out.println("Feedback Submitted Successfully.");

        } else {

            System.out.println("Failed to Submit Feedback.");

        }

    }

}