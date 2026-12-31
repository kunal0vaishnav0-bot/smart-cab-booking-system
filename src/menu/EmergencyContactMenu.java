package menu;

import model.Customer;
import model.EmergencyContact;
import service.EmergencyContactService;

import java.util.Scanner;

public class EmergencyContactMenu {

    private Customer customer;

    Scanner sc = new Scanner(System.in);

    public EmergencyContactMenu(Customer customer) {

        this.customer = customer;

    }

    public void addEmergencyContact() {

        EmergencyContact contact =
                new EmergencyContact();

        contact.setCustomerId(customer.getCustomerId());

        sc.nextLine();

        System.out.print("Contact Name : ");
        contact.setContactName(sc.nextLine());

        System.out.print("Relation : ");
        contact.setRelation(sc.nextLine());

        System.out.print("Mobile Number : ");
        contact.setMobileNumber(sc.nextLine());

        EmergencyContactService service =
                new EmergencyContactService();

        if (service.saveContact(contact)) {

            System.out.println("Emergency Contact Saved Successfully.");

        }

        else {

            System.out.println("Failed.");

        }

    }

}