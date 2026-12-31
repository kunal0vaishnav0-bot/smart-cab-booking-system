package model;

public class Driver {

    private int driverId;
    private String firstName;
    private String lastName;
    private String mobile;
    private String licenseNumber;
    private int experience;
    private double rating;
    private int completedRides;
    private int complaints;
    private String driverStatus;
    private String driverCode;



    public Driver() {
    }

    public Driver(int driverId, String firstName, String lastName,
                  String mobile, String licenseNumber,
                  int experience, double rating,
                  int completedRides, int complaints,
                  String driverStatus) {

        this.driverId = driverId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.mobile = mobile;
        this.licenseNumber = licenseNumber;
        this.experience = experience;
        this.rating = rating;
        this.completedRides = completedRides;
        this.complaints = complaints;
        this.driverStatus = driverStatus;
    }

    public int getDriverId() {
        return driverId;
    }

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getCompletedRides() {
        return completedRides;
    }

    public void setCompletedRides(int completedRides) {
        this.completedRides = completedRides;
    }

    public int getComplaints() {
        return complaints;
    }

    public void setComplaints(int complaints) {
        this.complaints = complaints;
    }

    public String getDriverStatus() {
        return driverStatus;
    }

    public void setDriverStatus(String driverStatus) {
        this.driverStatus = driverStatus;
    }

    public String getDriverCode() {

        return driverCode;

    }

    public void setDriverCode(String driverCode) {

        this.driverCode = driverCode;

    }

    @Override
    public String toString() {
        return "Driver ID : " + driverId +
                "\nName : " + firstName + " " + lastName +
                "\nRating : " + rating +
                "\nExperience : " + experience +
                "\nStatus : " + driverStatus;
    }
}