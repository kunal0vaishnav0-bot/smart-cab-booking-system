package menu;

import dao.BookingDAO;
import dao.DriverDAO;
import model.Booking;
import model.Driver;

import java.util.ArrayList;
import java.util.Scanner;

public class DriverDashboard {

    private Driver driver;

    private Scanner sc;

    public DriverDashboard(Driver driver) {

        this.driver = driver;
        sc = new Scanner(System.in);

    }

    public void showDashboard() {

        while (true) {

            System.out.println("\n======================================");
            System.out.println("        DRIVER DASHBOARD");
            System.out.println("======================================");

            System.out.println("Welcome : " + driver.getFirstName());

            System.out.println("1. View Profile");
            System.out.println("2. View Assigned Rides");
            System.out.println("3. Complete Ride");
            System.out.println("4. Set Available");
            System.out.println("5. Set Busy");
            System.out.println("6. Logout");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n========== DRIVER PROFILE ==========");

                    System.out.println("Driver Code      : " + driver.getDriverCode());
                    System.out.println("Driver ID        : " + driver.getDriverId());
                    System.out.println("Name             : "
                            + driver.getFirstName() + " "
                            + driver.getLastName());
                    System.out.println("Mobile           : " + driver.getMobile());
                    System.out.println("License Number   : " + driver.getLicenseNumber());
                    System.out.println("Experience       : "
                            + driver.getExperience() + " Years");
                    System.out.println("Rating           : " + driver.getRating());
                    System.out.println("Completed Rides  : "
                            + driver.getCompletedRides());
                    System.out.println("Status           : "
                            + driver.getDriverStatus());

                    break;

                case 2:

                    BookingDAO bookingDAO = new BookingDAO();

                    ArrayList<Booking> bookings =
                            bookingDAO.getBookingsByDriver(
                                    driver.getDriverId());

                    if (bookings.isEmpty()) {

                        System.out.println("\nNo Assigned Rides.");

                        break;

                    }

                    System.out.println();

                    System.out.println("============= ASSIGNED RIDES =============");

                    for (Booking booking : bookings) {

                        System.out.println("------------------------------------------");

                        System.out.println("Booking Code : "
                                + booking.getBookingCode());

                        System.out.println("Customer : "
                                + booking.getCustomerName());

                        System.out.println("Mobile : "
                                + booking.getCustomerMobile());

                        System.out.println("Pickup : "
                                + booking.getPickupLocation());

                        System.out.println("Destination : "
                                + booking.getDropLocation());

                        System.out.println("Passengers : "
                                + booking.getPassengerCount());

                        System.out.println("Luggage : "
                                + booking.getLuggageCount());

                        System.out.println("Distance : "
                                + booking.getEstimatedDistance() + " KM");

                        System.out.println("Estimated Fare : ₹"
                                + booking.getEstimatedFare());

                        System.out.println("Booking Time : "
                                + booking.getBookingDate());

                        System.out.println("Status : "
                                + booking.getBookingStatus());

                    }

                    System.out.println("------------------------------------------");

                    break;

                case 3:

                    BookingDAO dao = new BookingDAO();

                    ArrayList<Booking> rideList =
                            dao.getBookingsByDriver(
                                    driver.getDriverId());

                    if (rideList.isEmpty()) {

                        System.out.println("\nNo Active Ride.");

                        break;

                    }

                    System.out.println("\nActive Bookings");

                    for (Booking booking : rideList) {

                        if (booking.getBookingStatus()
                                .equalsIgnoreCase("BOOKED")) {

                            System.out.println("--------------------------------");

                            System.out.println("Booking ID : "
                                    + booking.getBookingId());

                            System.out.println("Booking Code : "
                                    + booking.getBookingCode());

                            System.out.println("Customer : "
                                    + booking.getCustomerName());

                            System.out.println("Pickup : "
                                    + booking.getPickupLocation());

                            System.out.println("Destination : "
                                    + booking.getDropLocation());

                        }

                    }

                    System.out.print("\nEnter Booking ID : ");

                    int bookingId = sc.nextInt();

                    if (dao.completeRide(bookingId)) {

                        DriverDAO driverDAO = new DriverDAO();

                        driverDAO.increaseCompletedRide(
                                driver.getDriverId());

                        driverDAO.updateDriverStatus(
                                driver.getDriverId(),
                                "AVAILABLE");

                        driver.setCompletedRides(
                                driver.getCompletedRides() + 1);

                        driver.setDriverStatus("AVAILABLE");

                        System.out.println();

                        System.out.println("Ride Completed Successfully.");

                    } else {

                        System.out.println("Ride Completion Failed.");

                    }

                    break;

                case 4:

                    DriverDAO dao1 = new DriverDAO();

                    if (dao1.updateDriverStatus(
                            driver.getDriverId(),
                            "AVAILABLE")) {

                        driver.setDriverStatus("AVAILABLE");

                        System.out.println("Status Updated.");

                    }

                    break;

                case 5:

                    DriverDAO dao2 = new DriverDAO();

                    if (dao2.updateDriverStatus(
                            driver.getDriverId(),
                            "BUSY")) {

                        driver.setDriverStatus("BUSY");

                        System.out.println("Status Updated.");

                    }

                    break;

                case 6:

                    System.out.println("\nLogged Out Successfully.");

                    return;

                default:

                    System.out.println("Invalid Choice.");

            }

        }

    }

}