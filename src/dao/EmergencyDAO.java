package dao;

import database.DBConnection;
import model.EmergencyContact;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class EmergencyDAO {

    private Connection connection;

    public EmergencyDAO() {

        connection = DBConnection.getConnection();

    }

    public boolean addEmergencyContact(EmergencyContact contact) {

        String query =
                "INSERT INTO EmergencyContact(customer_id,contact_name,relation_name,mobile) VALUES(?,?,?,?)";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1, contact.getCustomerId());
            ps.setString(2, contact.getContactName());
            ps.setString(3, contact.getRelation());
            ps.setString(4, contact.getMobileNumber());

            return ps.executeUpdate() > 0;

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

}