package menu;

import dao.BookingDAO;
import model.Customer;
import service.ComplaintService;

import java.util.Scanner;

public class ComplaintMenu {

    private Customer customer;

    Scanner sc = new Scanner(System.in);

    public ComplaintMenu(Customer customer){

        this.customer=customer;

    }

    public void complaintMenu(){

        BookingDAO bookingDAO=new BookingDAO();

        int bookingId=bookingDAO.getLastBookingId();

        if(bookingId==-1){

            System.out.println("No Ride Found.");

            return;

        }

        sc.nextLine();

        System.out.println("\nEnter Complaint:");

        String complaint=sc.nextLine();

        ComplaintService service=
                new ComplaintService();

        if(service.registerComplaint(
                bookingId,
                customer.getCustomerId(),
                complaint)){

            System.out.println("Complaint Submitted.");

        }

        else{

            System.out.println("Failed.");

        }

    }

}