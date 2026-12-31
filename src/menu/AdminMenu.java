package menu;

import java.util.Scanner;

public class AdminMenu {

    Scanner sc = new Scanner(System.in);

    public void adminMenu() {

        while (true) {

            System.out.println("\n========================================");
            System.out.println("         ADMIN DASHBOARD");
            System.out.println("========================================");
            System.out.println("1. View Customers");
            System.out.println("2. View Drivers");
            System.out.println("3. View Bookings");
            System.out.println("4. Dashboard Statistics");
            System.out.println("5. Logout");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            AdminDashboard dashboard = new AdminDashboard();

            switch (choice) {

                case 1:
                    dashboard.viewCustomers();
                    break;

                case 2:
                    dashboard.viewDrivers();
                    break;

                case 3:
                    dashboard.viewBookings();
                    break;

                case 4:
                    dashboard.showStatistics();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid Choice.");

            }

        }

    }

}