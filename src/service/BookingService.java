package service;

import dao.BookingDAO;
import dao.DriverDAO;
import model.Booking;
import model.Driver;
import Fare.FareCalculator;
import dao.CabDAO;
import model.Cab;
import utility.BookingCodeGenerator;
import java.sql.Timestamp;
import java.util.Random;

public class BookingService {
    public boolean createBooking(Booking booking,
                                 double baseFare,
                                 double farePerKm) {


        DriverAllocationService allocation =
                new DriverAllocationService();

        Driver driver =
                allocation.allocateDriver(
                        booking.getPassengerCount(),
                        booking.getLuggageCount());

        if (driver == null) {

            Random random = new Random();

            int waitingTime = random.nextInt(10) + 1;

            System.out.println();
            System.out.println("======================================");
            System.out.println("No Driver Available Right Now");
            System.out.println("Estimated Waiting Time : " + waitingTime + " Minutes");
            System.out.println("Please Try Again Later.");
            System.out.println("======================================");

            return false;

        }

        // Assign selected driver to booking
        booking.setDriverId(driver.getDriverId());

        booking.setBookingCode(
                BookingCodeGenerator.generateBookingCode()
        );

        booking.setBookingDate(
                new Timestamp(System.currentTimeMillis())
        );

        CabDAO cabDAO = new CabDAO();

        Cab cab = cabDAO.getCabByDriverId(driver.getDriverId());

        if (cab != null) {

            booking.setCabId(cab.getCabId());

        }
        // Update driver's status to BUSY
        DriverDAO driverDAO = new DriverDAO();
        driverDAO.updateDriverStatus(driver.getDriverId(), "BUSY");

        // Calculate fare
        double fare = FareCalculator.calculateFare(
                booking.getEstimatedDistance(),
                baseFare,
                farePerKm);

        booking.setEstimatedFare(fare);

        booking.setBookingStatus("BOOKED");

        BookingDAO dao = new BookingDAO();

        boolean success = dao.addBooking(booking);




                if (success) {

                    System.out.println();

                    System.out.println("========================================");
                    System.out.println("         BOOKING CONFIRMED");
                    System.out.println("========================================");

                    System.out.println("Booking Code      : " + booking.getBookingCode());

                    System.out.println("Customer ID       : " + booking.getCustomerId());

                    System.out.println("Driver            : " + driver.getFirstName()
                            + " " + driver.getLastName());

                    System.out.println("Pickup Location   : " + booking.getPickupLocation());

                    System.out.println("Destination       : " + booking.getDropLocation());

                    System.out.println("Distance          : "
                            + booking.getEstimatedDistance() + " KM");

                    System.out.println("Estimated Fare    : ₹"
                            + booking.getEstimatedFare());

                    System.out.println("Ride Status       : "
                            + booking.getBookingStatus());

                    System.out.println("========================================");

                    Booking receiptBooking =
                            dao.getBookingByCode(
                                    booking.getBookingCode());

                    report.ReceiptGenerator receipt =
                            new report.ReceiptGenerator();

                    receipt.printReceipt(receiptBooking);

                }

                return success;

            }




}