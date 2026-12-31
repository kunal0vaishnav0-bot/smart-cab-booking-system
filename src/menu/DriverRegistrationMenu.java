package menu;

import dao.DriverDAO;
import exception.ValidationException;
import model.Driver;
import utility.IdGenerator;
import utility.MessageBox;
import validation.InputValidator;

import java.util.Scanner;

public class DriverRegistrationMenu {

    Scanner sc = new Scanner(System.in);

    DriverDAO dao = new DriverDAO();

    public void registerDriver() {

        try {

            Driver driver = new Driver();

            System.out.println("\n========== DRIVER REGISTRATION ==========");

            // First Name
            System.out.print("First Name : ");
            String first = sc.nextLine();
            InputValidator.validateName(first);
            driver.setFirstName(first);

            // Last Name
            System.out.print("Last Name : ");
            String last = sc.nextLine();
            InputValidator.validateName(last);
            driver.setLastName(last);



            // Mobile
            System.out.print("Mobile Number : ");
            String mobile = sc.nextLine();
            InputValidator.validateMobile(mobile);
            driver.setMobile(mobile);

            // License
            System.out.print("License Number : ");
            String license = sc.nextLine();
            InputValidator.validateLicense(license);
            driver.setLicenseNumber(license);

            // Experience
            System.out.print("Experience (Years) : ");
            int exp = sc.nextInt();
            sc.nextLine();

            if (exp < 0) {

                MessageBox.error("Experience cannot be negative.");
                return;

            }

            driver.setExperience(exp);

            // Driver Code
            driver.setDriverCode(IdGenerator.driverId());

            // Register
            if (dao.registerDriver(driver)) {

                MessageBox.success("Driver Registered Successfully.");

                System.out.println("Driver Code : " + driver.getDriverCode());

            } else {

                MessageBox.error("Driver Registration Failed.");

            }

        }

        catch (ValidationException e) {

            MessageBox.error(e.getMessage());

        }

        catch (Exception e) {

            MessageBox.error("Unexpected Error : " + e.getMessage());

        }

    }

}