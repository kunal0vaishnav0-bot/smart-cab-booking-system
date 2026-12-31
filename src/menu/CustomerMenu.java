package menu;

import dao.CustomerDAO;
import exception.ValidationException;
import model.Customer;

import java.util.Scanner;

import utility.IdGenerator;
import utility.MessageBox;
import validation.InputValidator;

public class CustomerMenu {

    Scanner sc = new Scanner(System.in);

    CustomerDAO dao = new CustomerDAO();

    public void customerMenu() {

        while (true) {

            System.out.println("\n========== CUSTOMER ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Back");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerCustomer();
                    break;

                case 2:
                    loginCustomer();
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }

        }

    }

    private void registerCustomer() {

        Customer customer = new Customer();

        customer.setCustomerCode(
                IdGenerator.customerId()
        );
sc.nextLine();
        try {

            System.out.print("First Name : ");

            String first = sc.nextLine();

            InputValidator.validateName(first);

            customer.setFirstName(first);

        } catch (ValidationException e) {

            MessageBox.error(e.getMessage());

            return;

        }

        try {

            System.out.print("Last Name : ");

            String last = sc.nextLine();

            InputValidator.validateName(last);

            customer.setLastName(last);

        } catch (ValidationException e) {

            MessageBox.error(e.getMessage());

            return;

        }

        try {

            System.out.print("Gender (Male/Female/Other) : ");

            String gender = sc.nextLine();

            InputValidator.validateGender(gender);

            customer.setGender(gender);

        } catch (ValidationException e) {

            MessageBox.error(e.getMessage());

            return;

        }



        try {

            System.out.print("Mobile : ");

            String mobile = sc.nextLine();

            InputValidator.validateMobile(mobile);

            customer.setMobile(mobile);

        } catch (ValidationException e) {

            MessageBox.error(e.getMessage());

            return;

        }
        try {

            System.out.print("Email : ");

            String email = sc.nextLine();

            InputValidator.validateEmail(email);

            customer.setEmail(email);

        } catch (ValidationException e) {

            MessageBox.error(e.getMessage());

            return;

        }

        try {

            System.out.print("Password : ");

            String password = sc.nextLine();

            InputValidator.validatePassword(password);

            customer.setPassword(password);

        } catch (ValidationException e) {

            MessageBox.error(e.getMessage());

            return;

        }
        System.out.print("Address : ");
        customer.setAddress(sc.nextLine());


        if (dao.registerCustomer(customer))
            System.out.println("Registration Successful");
        else
            System.out.println("Registration Failed");

    }

    private void loginCustomer() {

        sc.nextLine();

        System.out.print("Email : ");
        String email = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine();

        Customer customer = dao.login(email, password);

        if (customer == null) {

            System.out.println("Invalid Login");
            return;

        }

        System.out.println("\nWelcome " + customer.getFirstName());
        menu.CustomerDashboard dashboard =
                new menu.CustomerDashboard(customer);

        dashboard.showDashboard();


    }

}