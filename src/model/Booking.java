package model;

import java.sql.Timestamp;

public class Booking {

    private int bookingId;
    private int customerId;
    private int driverId;
    private int cabId;

    private String pickupLocation;
    private String dropLocation;

    private Timestamp bookingDate;

    private int passengerCount;
    private int luggageCount;

    private double estimatedDistance;
    private double estimatedFare;

    private String bookingCode;

    private String customerName;

    private String driverName;

    private String cabNumber;

    private String cabType;

    private String bookingStatus;

    public Booking() {
    }

    public Booking(int bookingId, int customerId, int driverId, int cabId,
                   String pickupLocation, String dropLocation,
                   Timestamp bookingDate,
                   int passengerCount, int luggageCount,
                   double estimatedDistance,
                   double estimatedFare,
                   String bookingStatus) {

        this.bookingId = bookingId;
        this.customerId = customerId;
        this.driverId = driverId;
        this.cabId = cabId;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.bookingDate = bookingDate;
        this.passengerCount = passengerCount;
        this.luggageCount = luggageCount;
        this.estimatedDistance = estimatedDistance;
        this.estimatedFare = estimatedFare;
        this.bookingStatus = bookingStatus;
    }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getDriverId() { return driverId; }
    public void setDriverId(int driverId) { this.driverId = driverId; }

    public int getCabId() { return cabId; }
    public void setCabId(int cabId) { this.cabId = cabId; }

    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }

    public String getDropLocation() { return dropLocation; }
    public void setDropLocation(String dropLocation) { this.dropLocation = dropLocation; }

    public Timestamp getBookingDate() { return bookingDate; }
    public void setBookingDate(Timestamp bookingDate) { this.bookingDate = bookingDate; }

    public int getPassengerCount() { return passengerCount; }
    public void setPassengerCount(int passengerCount) { this.passengerCount = passengerCount; }

    public int getLuggageCount() { return luggageCount; }
    public void setLuggageCount(int luggageCount) { this.luggageCount = luggageCount; }

    public double getEstimatedDistance() { return estimatedDistance; }
    public void setEstimatedDistance(double estimatedDistance) { this.estimatedDistance = estimatedDistance; }

    public double getEstimatedFare() { return estimatedFare; }
    public void setEstimatedFare(double estimatedFare) { this.estimatedFare = estimatedFare; }



    public String getBookingCode() {
        return bookingCode;
    }

    public void setBookingCode(String bookingCode) {
        this.bookingCode = bookingCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getCabNumber() {
        return cabNumber;
    }

    public void setCabNumber(String cabNumber) {
        this.cabNumber = cabNumber;
    }

    public String getCabType() {
        return cabType;
    }

    public void setCabType(String cabType) {
        this.cabType = cabType;
    }
    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }


    private String customerMobile;

    public String getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }
}