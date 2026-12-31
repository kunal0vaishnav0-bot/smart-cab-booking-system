package dao;

import database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDAO {

    Connection connection;

    public AdminDAO() {

        connection = DBConnection.getConnection();

    }

    // ===========================
    // VIEW CUSTOMERS
    // ===========================

    public void viewCustomers() {

        String query =
                "SELECT * FROM Customer ORDER BY customer_id";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println();

            System.out.println("==============================================================================================================");

            System.out.printf("%-10s %-12s %-20s %-8s %-15s %-28s %-20s\n",
                    "Code",
                    "ID",
                    "Customer Name",
                    "Gender",
                    "Mobile",
                    "Email",
                    "Address");

            System.out.println("==============================================================================================================");

            while (rs.next()) {

                String name =
                        rs.getString("first_name")
                                + " "
                                + rs.getString("last_name");

                System.out.printf("%-10s %-12d %-20s %-8s %-15s %-28s %-20s\n",

                        rs.getString("customer_code"),

                        rs.getInt("customer_id"),

                        name,

                        rs.getString("gender"),

                        rs.getString("mobile"),

                        rs.getString("email"),

                        rs.getString("address"));

            }

            System.out.println("==============================================================================================================");

        } catch (Exception e) {

            e.printStackTrace();

        }


    }

    // ===========================
// VIEW DRIVERS
// ===========================

    public void viewDrivers() {

        String query =
                "SELECT d.driver_code," +
                        "d.driver_id," +
                        "d.first_name," +
                        "d.last_name," +
                        "d.mobile," +
                        "d.license_number," +
                        "d.experience," +
                        "d.rating," +
                        "d.completed_rides," +
                        "d.driver_status," +
                        "c.vehicle_number," +
                        "ct.cab_type_name " +
                        "FROM Driver d " +
                        "LEFT JOIN Cab c ON d.driver_id = c.driver_id " +
                        "LEFT JOIN CabType ct ON c.cab_type_id = ct.cab_type_id " +
                        "ORDER BY d.driver_id";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println();

            System.out.println("====================================================================================================================================================================");

            System.out.printf("%-10s %-4s %-18s %-12s %-18s %-5s %-6s %-7s %-12s %-15s %-10s\n",
                    "Code",
                    "ID",
                    "Driver Name",
                    "Mobile",
                    "License",
                    "Exp",
                    "Rating",
                    "Rides",
                    "Status",
                    "Vehicle No",
                    "Cab Type");

            System.out.println("====================================================================================================================================================================");

            while (rs.next()) {

                String driverName =
                        rs.getString("first_name") + " " +
                                rs.getString("last_name");

                System.out.printf("%-10s %-4d %-18s %-12s %-18s %-5d %-6.1f %-7d %-12s %-15s %-10s\n",

                        rs.getString("driver_code"),

                        rs.getInt("driver_id"),

                        driverName,

                        rs.getString("mobile"),

                        rs.getString("license_number"),

                        rs.getInt("experience"),

                        rs.getDouble("rating"),

                        rs.getInt("completed_rides"),

                        rs.getString("driver_status"),

                        rs.getString("vehicle_number"),

                        rs.getString("cab_type_name"));

            }

            System.out.println("====================================================================================================================================================================");

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }



    // ===========================
// VIEW BOOKINGS
// ===========================

    public void viewBookings() {

        String query =
                "SELECT " +
                        "b.booking_code, " +
                        "CONCAT(c.first_name,' ',c.last_name) AS customer_name, " +
                        "CONCAT(d.first_name,' ',d.last_name) AS driver_name, " +
                        "cb.vehicle_number, " +
                        "ct.cab_type_name, " +
                        "b.pickup_location, " +
                        "b.drop_location, " +
                        "b.booking_date, " +
                        "b.passenger_count, " +
                        "b.luggage_count, " +
                        "b.estimated_distance, " +
                        "b.estimated_fare, " +
                        "b.booking_status " +
                        "FROM Booking b " +
                        "LEFT JOIN Customer c ON b.customer_id=c.customer_id " +
                        "LEFT JOIN Driver d ON b.driver_id=d.driver_id " +
                        "LEFT JOIN Cab cb ON b.cab_id=cb.cab_id " +
                        "LEFT JOIN CabType ct ON cb.cab_type_id=ct.cab_type_id " +
                        "ORDER BY b.booking_date DESC";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println();

            System.out.println("========================================================================================================================================================================================================");

            System.out.printf("%-15s %-20s %-20s %-12s %-10s %-15s %-15s %-18s %-5s %-5s %-8s %-10s %-12s\n",
                    "Booking Code",
                    "Customer",
                    "Driver",
                    "Vehicle",
                    "Cab",
                    "Pickup",
                    "Destination",
                    "Booking Time",
                    "P",
                    "L",
                    "KM",
                    "Fare",
                    "Status");

            System.out.println("========================================================================================================================================================================================================");

            while (rs.next()) {

                System.out.printf("%-15s %-20s %-20s %-12s %-10s %-15s %-15s %-18s %-5d %-5d %-8.1f ₹%-9.2f %-12s\n",

                        rs.getString("booking_code"),

                        rs.getString("customer_name"),

                        rs.getString("driver_name"),

                        rs.getString("vehicle_number"),

                        rs.getString("cab_type_name"),

                        rs.getString("pickup_location"),

                        rs.getString("drop_location"),

                        rs.getTimestamp("booking_date"),

                        rs.getInt("passenger_count"),

                        rs.getInt("luggage_count"),

                        rs.getDouble("estimated_distance"),

                        rs.getDouble("estimated_fare"),

                        rs.getString("booking_status"));

            }

            System.out.println("========================================================================================================================================================================================================");

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

    // ===========================
// ADMIN DASHBOARD STATISTICS
// ===========================

    public void showStatistics() {

        try {

            int totalCustomers = getCount("SELECT COUNT(*) FROM Customer");

            int totalDrivers = getCount("SELECT COUNT(*) FROM Driver");

            int availableDrivers = getCount(
                    "SELECT COUNT(*) FROM Driver WHERE driver_status='AVAILABLE'");

            int busyDrivers = getCount(
                    "SELECT COUNT(*) FROM Driver WHERE driver_status='BUSY'");

            int totalBookings = getCount(
                    "SELECT COUNT(*) FROM Booking");

            int completedRides = getCount(
                    "SELECT COUNT(*) FROM Booking WHERE booking_status='COMPLETED'");

            int waitingRides = getCount(
                    "SELECT COUNT(*) FROM Booking WHERE booking_status='BOOKED'");

            double totalRevenue = getRevenue();

            System.out.println();
            System.out.println("==========================================");
            System.out.println("         SYSTEM STATISTICS");
            System.out.println("==========================================");

            System.out.printf("%-25s : %d\n",
                    "Total Customers", totalCustomers);

            System.out.printf("%-25s : %d\n",
                    "Total Drivers", totalDrivers);

            System.out.printf("%-25s : %d\n",
                    "Available Drivers", availableDrivers);

            System.out.printf("%-25s : %d\n",
                    "Busy Drivers", busyDrivers);

            System.out.printf("%-25s : %d\n",
                    "Total Bookings", totalBookings);

            System.out.printf("%-25s : %d\n",
                    "Completed Rides", completedRides);

            System.out.printf("%-25s : %d\n",
                    "Waiting Rides", waitingRides);

            System.out.printf("%-25s : ₹%.2f\n",
                    "Total Revenue", totalRevenue);

            System.out.println("==========================================");

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }


    // ===========================
// GET COUNT
// ===========================

    private int getCount(String query) {

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

// ===========================
// TOTAL REVENUE
// ===========================

    private double getRevenue() {

        try {

            String query =
                    "SELECT SUM(estimated_fare) FROM Booking WHERE booking_status='COMPLETED'";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getDouble(1);

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }


    // ===========================
// REPORT METHODS
// ===========================

    public int getCustomerCount() {

        return getCount("SELECT COUNT(*) FROM Customer");

    }

    public int getDriverCount() {

        return getCount("SELECT COUNT(*) FROM Driver");

    }

    public int getBookingCount() {

        return getCount("SELECT COUNT(*) FROM Booking");

    }

    public int getCompletedRideCount() {

        return getCount(
                "SELECT COUNT(*) FROM Booking WHERE booking_status='COMPLETED'");

    }

    public double getTotalRevenue() {

        return getRevenue();

    }

    public int getComplaintCount() {

        return getCount("SELECT COUNT(*) FROM Complaint");

    }

    public double getAverageRating() {

        try {

            String query =
                    "SELECT AVG(rating) FROM Driver";

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getDouble(1);

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }
    }