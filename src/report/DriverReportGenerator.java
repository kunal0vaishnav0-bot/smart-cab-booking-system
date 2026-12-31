package report;

import dao.BookingDAO;
import model.Booking;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;

public class DriverReportGenerator {

    public void generateDriverReport(int driverId) {

        BookingDAO dao =
                new BookingDAO();

        ArrayList<Booking> list =
                dao.getBookingsByDriver(driverId);

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter("DriverReport.txt"));

            writer.write("=========== DRIVER REPORT ==========");
            writer.newLine();

            for (Booking booking : list) {

                writer.write("Booking : "
                        + booking.getBookingId());

                writer.newLine();

                writer.write("Pickup : "
                        + booking.getPickupLocation());

                writer.newLine();

                writer.write("Destination : "
                        + booking.getDropLocation());

                writer.newLine();

                writer.write("Fare : "
                        + booking.getEstimatedFare());

                writer.newLine();

                writer.write("-----------------------------");

                writer.newLine();

            }

            writer.close();

            System.out.println("DriverReport.txt Generated");

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

}