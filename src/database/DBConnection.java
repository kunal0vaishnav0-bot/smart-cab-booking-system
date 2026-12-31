package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/smart_cab_booking";

    private static final String USER = "root";

    private static final String PASSWORD = "";

    private static Connection connection;

    public static Connection getConnection() {

        try {

            if(connection==null || connection.isClosed()) {

                connection = DriverManager.getConnection(
                        URL,
                        USER,
                        PASSWORD);

                System.out.println("Database Connected Successfully.");

            }

        }
        catch(Exception e){

            e.printStackTrace();

        }

        return connection;

    }

}