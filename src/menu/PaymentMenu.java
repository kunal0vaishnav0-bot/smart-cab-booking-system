package menu;

import java.util.Scanner;

public class PaymentMenu {

    private double amount;

    Scanner sc = new Scanner(System.in);

    public PaymentMenu(double amount) {

        this.amount = amount;

    }

    public void paymentMenu() {

        System.out.println();
        System.out.println("======================================");
        System.out.println("             PAYMENT");
        System.out.println("======================================");

        System.out.println("Amount to Pay : ₹" + amount);

        System.out.println();
        System.out.println("Select Payment Method");

        System.out.println("1. UPI");
        System.out.println("2. Credit / Debit Card");
        System.out.println("3. Cash");

        System.out.print("Enter Choice : ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:

                System.out.println();
                System.out.println("Processing UPI Payment...");
                break;

            case 2:

                System.out.println();
                System.out.println("Processing Card Payment...");
                break;

            case 3:

                System.out.println();
                System.out.println("Cash Payment Selected.");
                break;

            default:

                System.out.println("Invalid Payment Method.");
                return;

        }

        System.out.println();
        System.out.println("======================================");
        System.out.println("      PAYMENT SUCCESSFUL");
        System.out.println("======================================");
        System.out.println("Amount Paid : ₹" + amount);
        System.out.println("Payment Status : SUCCESS");
        System.out.println("Thank You For Choosing");
        System.out.println("SMART ADAPTIVE CAB BOOKING SYSTEM");
        System.out.println("======================================");

    }

}