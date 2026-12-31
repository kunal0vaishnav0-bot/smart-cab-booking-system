package service;

import dao.BookingDAO;
import dao.ComplaintDAO;
import model.Complaint;

public class ComplaintService {

    public boolean registerComplaint(int bookingId,
                                     int customerId,
                                     String complaintText) {

        BookingDAO bookingDAO = new BookingDAO();

        int driverId = bookingDAO.getDriverId(bookingId);

        if(driverId==-1){

            return false;

        }

        Complaint complaint = new Complaint();

        complaint.setBookingId(bookingId);
        complaint.setCustomerId(customerId);
        complaint.setDriverId(driverId);
        complaint.setComplaintText(complaintText);

        ComplaintDAO dao = new ComplaintDAO();

        return dao.addComplaint(complaint);

    }

}