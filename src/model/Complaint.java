package model;

import java.sql.Date;

public class Complaint {

    private int complaintId;
    private int bookingId;
    private int customerId;
    private int driverId;

    private String complaintText;

    private Date complaintDate;

    private String complaintStatus;

    public Complaint() {
    }

    public Complaint(int complaintId,
                     int bookingId,
                     int customerId,
                     int driverId,
                     String complaintText,
                     Date complaintDate,
                     String complaintStatus) {

        this.complaintId = complaintId;
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.driverId = driverId;
        this.complaintText = complaintText;
        this.complaintDate = complaintDate;
        this.complaintStatus = complaintStatus;
    }

    public int getComplaintId() { return complaintId; }
    public void setComplaintId(int complaintId) { this.complaintId = complaintId; }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getDriverId() { return driverId; }
    public void setDriverId(int driverId) { this.driverId = driverId; }

    public String getComplaintText() { return complaintText; }
    public void setComplaintText(String complaintText) { this.complaintText = complaintText; }

    public Date getComplaintDate() { return complaintDate; }
    public void setComplaintDate(Date complaintDate) { this.complaintDate = complaintDate; }

    public String getComplaintStatus() { return complaintStatus; }
    public void setComplaintStatus(String complaintStatus) { this.complaintStatus = complaintStatus; }
}