package report;

import dao.BookingDAO;
import model.Booking;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;

public class CustomerReportGenerator {

    public void generateReport(int customerId) {

        BookingDAO dao = new BookingDAO();

        ArrayList<Booking> bookings =
                dao.getBookingsByCustomer(customerId);

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter("CustomerReport.txt"));

            writer.write("========================================");
            writer.newLine();
            writer.write("      CUSTOMER RIDE REPORT");
            writer.newLine();
            writer.write("========================================");
            writer.newLine();
            writer.newLine();

            double totalFare = 0;

            for (Booking booking : bookings) {

                writer.write("Booking ID : "
                        + booking.getBookingId());
                writer.newLine();

                writer.write("Pickup : "
                        + booking.getPickupLocation());
                writer.newLine();

                writer.write("Destination : "
                        + booking.getDropLocation());
                writer.newLine();

                writer.write("Passengers : "
                        + booking.getPassengerCount());
                writer.newLine();

                writer.write("Fare : "
                        + booking.getEstimatedFare());
                writer.newLine();

                writer.write("Status : "
                        + booking.getBookingStatus());
                writer.newLine();

                writer.write("--------------------------------------");
                writer.newLine();

                totalFare += booking.getEstimatedFare();

            }

            writer.newLine();
            writer.write("Total Rides : " + bookings.size());
            writer.newLine();
            writer.write("Total Fare : " + totalFare);
            writer.newLine();

            writer.write("========================================");

            writer.close();

            System.out.println("\nCustomerReport.txt Generated Successfully.");

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

}