package dao;

import database.DBConnection;
import model.Complaint;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ComplaintDAO {

    private Connection connection;

    public ComplaintDAO() {
        connection = DBConnection.getConnection();
    }

    public boolean addComplaint(Complaint complaint) {

        String query = "INSERT INTO Complaint(booking_id,customer_id,driver_id,complaint_text,complaint_date,complaint_status) VALUES(?,?,?,?,NOW(),'PENDING')";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, complaint.getBookingId());
            ps.setInt(2, complaint.getCustomerId());
            ps.setInt(3, complaint.getDriverId());
            ps.setString(4, complaint.getComplaintText());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

}