package dao;

import database.DBConnection;
import model.Cab;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CabDAO {

    private Connection connection;

    public CabDAO() {

        connection = DBConnection.getConnection();

    }

    public ArrayList<Cab> getAvailableCabs() {

        ArrayList<Cab> list = new ArrayList<>();

        String query =
                "SELECT * FROM Cab WHERE cab_status='AVAILABLE'";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Cab cab = new Cab();

                cab.setCabId(rs.getInt("cab_id"));
                cab.setVehicleNumber(rs.getString("vehicle_number"));
                cab.setCabTypeId(rs.getInt("cab_type_id"));
                cab.setDriverId(rs.getInt("driver_id"));
                cab.setCabStatus(rs.getString("cab_status"));

                list.add(cab);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;
    }


    public Cab getCabByDriverId(int driverId){

        String query =
                "SELECT * FROM Cab WHERE driver_id=?";

        try{

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1,driverId);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                Cab cab=new Cab();

                cab.setCabId(rs.getInt("cab_id"));
                cab.setVehicleNumber(rs.getString("vehicle_number"));
                cab.setCabTypeId(rs.getInt("cab_type_id"));
                cab.setDriverId(rs.getInt("driver_id"));
                cab.setCabStatus(rs.getString("cab_status"));

                return cab;

            }

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return null;

    }
}