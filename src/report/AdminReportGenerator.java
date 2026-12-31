package report;

import dao.AdminDAO;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class AdminReportGenerator {

    public void generateReport() {

        AdminDAO dao = new AdminDAO();

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter("AdminReport.txt"));

            writer.write("========================================");
            writer.newLine();
            writer.write("        ADMIN SYSTEM REPORT");
            writer.newLine();
            writer.write("========================================");
            writer.newLine();
            writer.newLine();

            writer.write("Total Customers : "
                    + dao.getCustomerCount());
            writer.newLine();

            writer.write("Total Drivers : "
                    + dao.getDriverCount());
            writer.newLine();

            writer.write("Total Bookings : "
                    + dao.getBookingCount());
            writer.newLine();

            writer.write("Completed Rides : "
                    + dao.getCompletedRideCount());
            writer.newLine();

            writer.write("Total Revenue : ₹"
                    + dao.getTotalRevenue());
            writer.newLine();

            writer.write("Total Complaints : "
                    + dao.getComplaintCount());
            writer.newLine();

            writer.write("Average Driver Rating : "
                    + dao.getAverageRating());
            writer.newLine();

            writer.write("========================================");

            writer.close();

            System.out.println("\nAdminReport.txt Generated Successfully.");

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

}