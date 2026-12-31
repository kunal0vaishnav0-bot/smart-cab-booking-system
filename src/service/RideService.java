package service;

import dao.BookingDAO;
import dao.DriverDAO;

public class RideService {

    public boolean completeRide(int bookingId){

        BookingDAO bookingDAO =
                new BookingDAO();

        DriverDAO driverDAO =
                new DriverDAO();

        if(!bookingDAO.completeRide(bookingId)){

            return false;

        }

        int driverId =
                bookingDAO.getDriverId(bookingId);

        if(driverId==-1){

            return false;

        }

        driverDAO.updateDriverStatus(driverId,
                "AVAILABLE");

        driverDAO.increaseCompletedRide(driverId);

        return true;

    }

}