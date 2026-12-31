package menu;

import model.Customer;

import java.util.Scanner;
import dao.BookingDAO;
import model.Booking;
import java.util.ArrayList;

public class CustomerDashboard {

    private Customer customer;

    Scanner sc = new Scanner(System.in);

    public CustomerDashboard(Customer customer) {

        this.customer = customer;

    }

    public void showDashboard() {

        while (true) {

            System.out.println("\n========= CUSTOMER DASHBOARD =========");

            System.out.println("Welcome : " + customer.getFirstName());

            System.out.println("1. Book Ride");

            System.out.println("2. Ride History");

            System.out.println("3. Download PDF Report");

            System.out.println("4. Feedback");

            System.out.println("5. Complaint");

            System.out.println("6. Emergency Contact");

            System.out.println("7. Logout");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    BookingMenu bookingMenu =
                            new BookingMenu(customer);

                    bookingMenu.bookRide();

                    break;


                case 2:

                    BookingDAO bookingDAO = new BookingDAO();

                    ArrayList<Booking> bookings =
                            bookingDAO.getBookingsByCustomer(
                                    customer.getCustomerId());

                    if (bookings.isEmpty()) {

                        System.out.println("\nNo Ride History Found.");

                        break;

                    }

                    System.out.println();
                    System.out.println("==============================================================");
                    System.out.println("                     YOUR RIDE HISTORY");
                    System.out.println("==============================================================");

                    for (Booking booking : bookings) {

                        System.out.println("Booking Code : " + booking.getBookingCode());

                        System.out.println("Driver Name  : " + booking.getDriverName());

                        System.out.println("Cab Number   : " + booking.getCabNumber());

                        System.out.println("Cab Type     : " + booking.getCabType());

                        System.out.println("Pickup       : " + booking.getPickupLocation());

                        System.out.println("Destination  : " + booking.getDropLocation());

                        System.out.println("Passengers   : " + booking.getPassengerCount());

                        System.out.println("Luggage      : " + booking.getLuggageCount());

                        System.out.println("Distance     : " +
                                booking.getEstimatedDistance() + " KM");

                        System.out.println("Fare         : ₹" +
                                booking.getEstimatedFare());

                        System.out.println("Booking Time : " +
                                booking.getBookingDate());

                        System.out.println("Status       : " +
                                booking.getBookingStatus());

                        System.out.println("--------------------------------------------------------------");

                    }

                    break;
                case 3:

                    report.CustomerReportGenerator generator =
                            new report.CustomerReportGenerator();

                    generator.generateReport(
                            customer.getCustomerId());

                    break;

                case 4:


                    FeedbackMenu feedbackMenu =
                            new FeedbackMenu(customer);

                    feedbackMenu.giveFeedback();

                    break;



                case 5:

                    ComplaintMenu complaintMenu =
                            new ComplaintMenu(customer);

                    complaintMenu.complaintMenu();

                    break;

                case 6:

                    EmergencyContactMenu emergencyMenu =
                            new EmergencyContactMenu(customer);

                    emergencyMenu.addEmergencyContact();

                    break;

                case 7:

                    return;

                default:

                    System.out.println("Invalid Choice");

            }

        }

    }

}