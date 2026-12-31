package service;

import dao.EmergencyDAO;
import model.EmergencyContact;

public class EmergencyContactService {

    public boolean saveContact(EmergencyContact contact) {

        EmergencyDAO dao =
                new EmergencyDAO();

        return dao.addEmergencyContact(contact);

    }

}