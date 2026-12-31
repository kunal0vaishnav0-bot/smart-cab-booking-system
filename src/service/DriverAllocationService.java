package service;

import dao.CabDAO;
import dao.DriverDAO;
import datastructure.DriverPriorityQueue;
import model.Cab;
import model.Driver;

import java.util.ArrayList;

public class DriverAllocationService {

    public Driver allocateDriver(int passengers,
                                 int luggage) {

        CabDAO cabDAO = new CabDAO();

        DriverDAO driverDAO = new DriverDAO();

        ArrayList<Cab> cabs =
                cabDAO.getAvailableCabs();

        DriverPriorityQueue queue =
                new DriverPriorityQueue();

        for (Cab cab : cabs) {

            boolean capacityMatched = false;

            boolean luggageMatched = false;

            switch (cab.getCabTypeId()) {

                case 1:

                    if (passengers <= 4)
                        capacityMatched = true;

                    if (luggage <= 2)
                        luggageMatched = true;

                    break;

                case 2:

                    if (passengers <= 4)
                        capacityMatched = true;

                    if (luggage <= 3)
                        luggageMatched = true;

                    break;

                case 3:

                    if (passengers <= 7)
                        capacityMatched = true;

                    if (luggage <= 6)
                        luggageMatched = true;

                    break;

                case 4:

                    if (passengers <= 4)
                        capacityMatched = true;

                    if (luggage <= 4)
                        luggageMatched = true;

                    break;

            }

            if (capacityMatched) {

                Driver driver =
                        driverDAO.getDriverById(
                                cab.getDriverId());

                if (driver != null &&
                        driver.getDriverStatus()
                                .equalsIgnoreCase("AVAILABLE")) {

                    queue.insert(driver,
                            capacityMatched,
                            luggageMatched);

                }

            }

        }

        return queue.removeBestDriver();

    }

}