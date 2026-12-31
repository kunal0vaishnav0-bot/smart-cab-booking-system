package menu;

import dao.AdminDAO;

public class AdminDashboard {

    AdminDAO dao = new AdminDAO();

    public void viewCustomers() {

        dao.viewCustomers();

    }

    public void viewDrivers() {

        dao.viewDrivers();

    }

    public void viewBookings() {

        dao.viewBookings();

    }

    public void showStatistics() {

        dao.showStatistics();

    }

}