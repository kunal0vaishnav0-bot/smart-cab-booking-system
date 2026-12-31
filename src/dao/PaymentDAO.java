package dao;

import database.DBConnection;
import model.Payment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PaymentDAO {

    private Connection connection;

    public PaymentDAO() {
        connection = DBConnection.getConnection();
    }

    // Add Payment
    public boolean addPayment(Payment payment) {

        String query = "INSERT INTO Payment(booking_id,amount,payment_mode,payment_status,payment_date) VALUES(?,?,?,?,NOW())";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, payment.getBookingId());
            ps.setDouble(2, payment.getAmount());
            ps.setString(3, payment.getPaymentMode());
            ps.setString(4, payment.getPaymentStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Get Payment by Booking ID
    public Payment getPayment(int bookingId) {

        String query = "SELECT * FROM Payment WHERE booking_id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, bookingId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Payment payment = new Payment();

                payment.setPaymentId(rs.getInt("payment_id"));
                payment.setBookingId(rs.getInt("booking_id"));
                payment.setAmount(rs.getDouble("amount"));
                payment.setPaymentMode(rs.getString("payment_mode"));
                payment.setPaymentStatus(rs.getString("payment_status"));
                payment.setPaymentDate(rs.getTimestamp("payment_date"));

                return payment;

            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}