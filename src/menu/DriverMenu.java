package menu;

import dao.DriverDAO;
import model.Driver;

import java.util.Scanner;

public class DriverMenu {

    Scanner sc = new Scanner(System.in);

    public void driverMenu() {

        while (true) {

            System.out.println("\n========== DRIVER ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Back");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:

                    DriverRegistrationMenu registrationMenu =
                            new DriverRegistrationMenu();

                    registrationMenu.registerDriver();

                    break;

                case 2:

                    loginDriver();

                    break;

                case 3:

                    return;

                default:

                    System.out.println("Invalid Choice");

            }

        }

    }

    private void loginDriver() {

        DriverDAO dao = new DriverDAO();

        System.out.println("\n========== DRIVER LOGIN ==========");

        System.out.print("Mobile : ");
        String mobile = sc.nextLine();

        System.out.print("License Number : ");
        String license = sc.nextLine();

        Driver driver = dao.login(mobile, license);

        if (driver == null) {

            System.out.println("Invalid Login");
            return;

        }

        System.out.println("\nWelcome " + driver.getFirstName());

        DriverDashboard dashboard =
                new DriverDashboard(driver);

        dashboard.showDashboard();

    }

}