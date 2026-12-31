package model;

public class Cab {

    private int cabId;
    private String vehicleNumber;
    private int cabTypeId;
    private int driverId;
    private String cabStatus;

    public Cab() {
    }

    public Cab(int cabId, String vehicleNumber,
               int cabTypeId, int driverId,
               String cabStatus) {

        this.cabId = cabId;
        this.vehicleNumber = vehicleNumber;
        this.cabTypeId = cabTypeId;
        this.driverId = driverId;
        this.cabStatus = cabStatus;
    }

    public int getCabId() {
        return cabId;
    }

    public void setCabId(int cabId) {
        this.cabId = cabId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public int getCabTypeId() {
        return cabTypeId;
    }

    public void setCabTypeId(int cabTypeId) {
        this.cabTypeId = cabTypeId;
    }

    public int getDriverId() {
        return driverId;
    }

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }

    public String getCabStatus() {
        return cabStatus;
    }

    public void setCabStatus(String cabStatus) {
        this.cabStatus = cabStatus;
    }
}