package dao;

import database.DBConnection;
import model.Feedback;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FeedbackDAO {

    private Connection connection;

    public FeedbackDAO() {

        connection = DBConnection.getConnection();

    }

    // Add Feedback
    public boolean addFeedback(Feedback feedback) {

        String query = "INSERT INTO Feedback(booking_id,customer_id,rating,comments) VALUES(?,?,?,?)";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, feedback.getBookingId());
            ps.setInt(2, feedback.getCustomerId());
            ps.setInt(3, feedback.getRating());
            ps.setString(4, feedback.getComments());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // Check Feedback Exists
    public boolean feedbackExists(int bookingId) {

        String query = "SELECT * FROM Feedback WHERE booking_id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, bookingId);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}