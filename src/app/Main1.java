package app;

import database.DBConnection;
import menu.MainMenu;
import thread.BookingStimulation;

public class Main1 {

    public static void main(String[] args) {

        DBConnection.getConnection();

        //11
        // BookingStimulation.simulate();

        MainMenu menu = new MainMenu();

        menu.showMainMenu();

    }

}