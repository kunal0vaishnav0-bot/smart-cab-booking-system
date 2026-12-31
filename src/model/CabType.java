package model;

public class CabType {

    private int cabTypeId;
    private String cabTypeName;
    private int passengerCapacity;
    private int luggageCapacity;
    private double baseFare;
    private double farePerKm;

    public CabType() {
    }

    public CabType(int cabTypeId, String cabTypeName,
                   int passengerCapacity,
                   int luggageCapacity,
                   double baseFare,
                   double farePerKm) {

        this.cabTypeId = cabTypeId;
        this.cabTypeName = cabTypeName;
        this.passengerCapacity = passengerCapacity;
        this.luggageCapacity = luggageCapacity;
        this.baseFare = baseFare;
        this.farePerKm = farePerKm;
    }

    public int getCabTypeId() {
        return cabTypeId;
    }

    public void setCabTypeId(int cabTypeId) {
        this.cabTypeId = cabTypeId;
    }

    public String getCabTypeName() {
        return cabTypeName;
    }

    public void setCabTypeName(String cabTypeName) {
        this.cabTypeName = cabTypeName;
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public void setPassengerCapacity(int passengerCapacity) {
        this.passengerCapacity = passengerCapacity;
    }

    public int getLuggageCapacity() {
        return luggageCapacity;
    }

    public void setLuggageCapacity(int luggageCapacity) {
        this.luggageCapacity = luggageCapacity;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        this.baseFare = baseFare;
    }

    public double getFarePerKm() {
        return farePerKm;
    }

    public void setFarePerKm(double farePerKm) {
        this.farePerKm = farePerKm;
    }
}