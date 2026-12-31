
package menu;

import java.util.Scanner;

public class MainMenu {

    Scanner sc = new Scanner(System.in);

    public void showMainMenu() {

        while (true) {

            System.out.println("\n========================================");
            System.out.println(" SMART ADAPTIVE CAB BOOKING SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Customer");
            System.out.println("2. Driver");
            System.out.println("3. Admin");
            System.out.println("4. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    CustomerMenu customerMenu = new CustomerMenu();
                    customerMenu.customerMenu();
                    break;

                case 2:
                    DriverMenu driverMenu = new DriverMenu();
                    driverMenu.driverMenu();
                    break;

                case 3:
                    AdminMenu adminMenu = new AdminMenu();
                    adminMenu.adminMenu();
                    break;

                case 4:
                    System.out.println("Thank You...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");

            }

        }

    }

}