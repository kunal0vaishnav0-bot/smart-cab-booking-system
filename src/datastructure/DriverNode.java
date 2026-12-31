package datastructure;

import model.Driver;

public class DriverNode {

    private Driver driver;
    private double score;
    private DriverNode next;

    public DriverNode(Driver driver, double score) {
        this.driver = driver;
        this.score = score;
        this.next = null;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public DriverNode getNext() {
        return next;
    }

    public void setNext(DriverNode next) {
        this.next = next;
    }
}