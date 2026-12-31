package datastructure;

import model.Driver;

public class DriverPriorityQueue {

    private DriverNode front;

    public DriverPriorityQueue() {

        front = null;

    }

    // Insert Driver according to highest score

    public void insert(Driver driver,
                       boolean capacityMatched,
                       boolean luggageMatched) {

        double score = SuitabilityCalculator.calculateScore(
                driver,
                capacityMatched,
                luggageMatched);

        DriverNode newNode =
                new DriverNode(driver, score);

        // First Node

        if (front == null) {

            front = newNode;

            return;

        }

        // Insert at beginning

        if (score > front.getScore()) {

            newNode.setNext(front);

            front = newNode;

            return;

        }

        DriverNode temp = front;

        while (temp.getNext() != null &&
                temp.getNext().getScore() >= score) {

            temp = temp.getNext();

        }

        newNode.setNext(temp.getNext());

        temp.setNext(newNode);

    }

    // Remove Best Driver

    public Driver removeBestDriver() {

        if (front == null)

            return null;

        Driver driver = front.getDriver();

        front = front.getNext();

        return driver;

    }

    // View Best Driver

    public Driver peek() {

        if (front == null)

            return null;

        return front.getDriver();

    }

    public boolean isEmpty() {

        return front == null;

    }

    // Display Queue

    public void displayQueue() {

        DriverNode temp = front;

        System.out.println();

        System.out.println("===== DRIVER PRIORITY QUEUE =====");

        while (temp != null) {

            Driver d = temp.getDriver();

            System.out.println(
                    d.getDriverId()
                            + "  "
                            + d.getFirstName()
                            + "  Rating="
                            + d.getRating()
                            + "  Score="
                            + temp.getScore());

            temp = temp.getNext();

        }

    }

}