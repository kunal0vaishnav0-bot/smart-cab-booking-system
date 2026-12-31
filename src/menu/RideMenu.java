package menu;

import dao.BookingDAO;
import service.RideService;

import java.util.Scanner;

public class RideMenu {

    Scanner sc = new Scanner(System.in);

    public void completeRide(){

        BookingDAO bookingDAO =
                new BookingDAO();

        int bookingId =
                bookingDAO.getLastBookingId();

        if(bookingId==-1){

            System.out.println("No Booking Found.");

            return;

        }

        System.out.println();

        System.out.println("Booking ID : "+bookingId);

        System.out.print("Complete Ride? (Y/N) : ");

        String choice=sc.next();

        if(choice.equalsIgnoreCase("Y")){

            RideService service=
                    new RideService();

            if(service.completeRide(bookingId)){

                System.out.println();

                System.out.println("Ride Completed Successfully.");

            }

            else{

                System.out.println("Operation Failed.");

            }

        }

    }

}