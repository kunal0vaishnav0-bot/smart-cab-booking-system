package dao;

import database.DBConnection;
import model.Booking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class BookingDAO {

    private Connection connection;

    public BookingDAO() {
        connection = DBConnection.getConnection();
    }

    // Save Booking
    public boolean addBooking(Booking booking) {

        String query = "INSERT INTO Booking(booking_code,customer_id,driver_id,cab_id,"
                + "pickup_location,drop_location,passenger_count,luggage_count,"
                + "estimated_distance,estimated_fare,booking_status)"
                + " VALUES(?,?,?,?,?,?,?,?,?,?,?)";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, booking.getBookingCode());
            ps.setInt(2, booking.getCustomerId());
            ps.setInt(3, booking.getDriverId());
            ps.setInt(4, booking.getCabId());
            ps.setString(5, booking.getPickupLocation());
            ps.setString(6, booking.getDropLocation());
            ps.setInt(7, booking.getPassengerCount());
            ps.setInt(8, booking.getLuggageCount());
            ps.setDouble(9, booking.getEstimatedDistance());
            ps.setDouble(10, booking.getEstimatedFare());
            ps.setString(11, booking.getBookingStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    // Get Last Booking ID

    public int getLastBookingId() {

        try {

            String query = "SELECT MAX(booking_id) AS id FROM Booking";

            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt("id");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return -1;

    }


    // Complete Ride

    public boolean completeRide(int bookingId){

        String query =
                "UPDATE Booking SET booking_status='COMPLETED' WHERE booking_id=?";

        try{

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, bookingId);

            return ps.executeUpdate()>0;

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }

// Get Driver ID from Booking

    public int getDriverId(int bookingId){

        String query =
                "SELECT driver_id FROM Booking WHERE booking_id=?";

        try{

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, bookingId);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                return rs.getInt("driver_id");

            }

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return -1;

    }

    public ArrayList<Booking> getBookingsByDriver(int driverId) {

        ArrayList<Booking> list = new ArrayList<>();

        String query =
                "SELECT " +
                        "b.booking_id, " +
                        "b.booking_code, " +
                        "b.pickup_location, " +
                        "b.drop_location, " +
                        "b.booking_date, " +
                        "b.passenger_count, " +
                        "b.luggage_count, " +
                        "b.estimated_distance, " +
                        "b.estimated_fare, " +
                        "b.booking_status, " +
                        "CONCAT(c.first_name,' ',c.last_name) AS customer_name, " +
                        "c.mobile " +
                        "FROM Booking b " +
                        "JOIN Customer c ON b.customer_id=c.customer_id " +
                        "WHERE b.driver_id=? " +
                        "ORDER BY b.booking_date DESC";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, driverId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Booking booking = new Booking();

                booking.setBookingId(rs.getInt("booking_id"));
                booking.setBookingCode(rs.getString("booking_code"));
                booking.setCustomerName(rs.getString("customer_name"));
                booking.setCustomerMobile(rs.getString("mobile"));

                booking.setPickupLocation(rs.getString("pickup_location"));
                booking.setDropLocation(rs.getString("drop_location"));

                booking.setPassengerCount(rs.getInt("passenger_count"));
                booking.setLuggageCount(rs.getInt("luggage_count"));

                booking.setEstimatedDistance(rs.getDouble("estimated_distance"));
                booking.setEstimatedFare(rs.getDouble("estimated_fare"));

                booking.setBookingDate(rs.getTimestamp("booking_date"));

                booking.setBookingStatus(rs.getString("booking_status"));

                list.add(booking);

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }


    public ArrayList<Booking> getBookingsByCustomer(int customerId) {

        ArrayList<Booking> list = new ArrayList<>();

        String query =
                "SELECT " +
                        "b.booking_id, " +
                        "b.booking_code, " +
                        "b.pickup_location, " +
                        "b.drop_location, " +
                        "b.booking_date, " +
                        "b.estimated_distance, " +
                        "b.estimated_fare, " +
                        "b.booking_status, " +
                        "CONCAT(d.first_name,' ',d.last_name) AS driver_name, " +
                        "c.vehicle_number " +
                        "FROM Booking b " +
                        "LEFT JOIN Driver d ON b.driver_id=d.driver_id " +
                        "LEFT JOIN Cab c ON b.cab_id=c.cab_id " +
                        "WHERE b.customer_id=? " +
                        "ORDER BY b.booking_date DESC";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, customerId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Booking booking = new Booking();

                booking.setBookingId(rs.getInt("booking_id"));
                booking.setBookingCode(rs.getString("booking_code"));

                booking.setPickupLocation(rs.getString("pickup_location"));
                booking.setDropLocation(rs.getString("drop_location"));

                booking.setBookingDate(rs.getTimestamp("booking_date"));

                booking.setEstimatedDistance(rs.getDouble("estimated_distance"));

                booking.setEstimatedFare(rs.getDouble("estimated_fare"));

                booking.setBookingStatus(rs.getString("booking_status"));

                booking.setDriverName(rs.getString("driver_name"));

                booking.setCabNumber(rs.getString("vehicle_number"));

                list.add(booking);

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }


    public Booking getBookingByCode(String bookingCode) {

        String query =
                "SELECT " +
                        "b.*, " +
                        "CONCAT(c.first_name,' ',c.last_name) customer_name, " +
                        "CONCAT(d.first_name,' ',d.last_name) driver_name, " +
                        "cb.vehicle_number, " +
                        "ct.cab_type_name " +
                        "FROM Booking b " +
                        "JOIN Customer c ON b.customer_id=c.customer_id " +
                        "JOIN Driver d ON b.driver_id=d.driver_id " +
                        "JOIN Cab cb ON b.cab_id=cb.cab_id " +
                        "JOIN CabType ct ON cb.cab_type_id=ct.cab_type_id " +
                        "WHERE booking_code=?";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, bookingCode);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Booking booking = new Booking();

                booking.setBookingCode(rs.getString("booking_code"));

                booking.setCustomerName(rs.getString("customer_name"));

                booking.setDriverName(rs.getString("driver_name"));

                booking.setCabNumber(rs.getString("vehicle_number"));

                booking.setCabType(rs.getString("cab_type_name"));

                booking.setPickupLocation(rs.getString("pickup_location"));

                booking.setDropLocation(rs.getString("drop_location"));

                booking.setPassengerCount(rs.getInt("passenger_count"));

                booking.setLuggageCount(rs.getInt("luggage_count"));

                booking.setEstimatedDistance(
                        rs.getDouble("estimated_distance"));

                booking.setEstimatedFare(
                        rs.getDouble("estimated_fare"));

                booking.setBookingDate(
                        rs.getTimestamp("booking_date"));

                booking.setBookingStatus(
                        rs.getString("booking_status"));

                return booking;

            }

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return null;

    }
}