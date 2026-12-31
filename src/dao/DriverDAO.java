package dao;

import database.DBConnection;
import model.Driver;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DriverDAO {

    private Connection connection;

    public DriverDAO() {

        connection = DBConnection.getConnection();

    }

    // Return all available drivers

    public ArrayList<Driver> getAvailableDrivers() {

        ArrayList<Driver> list = new ArrayList<>();

        String query = "SELECT * FROM Driver WHERE driver_status='AVAILABLE'";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Driver driver = new Driver();

                driver.setDriverId(rs.getInt("driver_id"));

                driver.setFirstName(rs.getString("first_name"));

                driver.setLastName(rs.getString("last_name"));

                driver.setMobile(rs.getString("mobile"));

                driver.setLicenseNumber(rs.getString("license_number"));

                driver.setExperience(rs.getInt("experience"));

                driver.setRating(rs.getDouble("rating"));

                driver.setCompletedRides(rs.getInt("completed_rides"));

                driver.setComplaints(rs.getInt("complaints"));

                driver.setDriverStatus(rs.getString("driver_status"));

                driver.setDriverCode(
                        rs.getString("driver_code")
                );
                list.add(driver);

            }

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return list;

    }

    // Update Driver Status

    public boolean updateDriverStatus(int driverId,
                                      String status) {

        String query =
                "UPDATE Driver SET driver_status=? WHERE driver_id=?";

        try {

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setString(1, status);

            ps.setInt(2, driverId);

            return ps.executeUpdate() > 0;

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }


    // Get Driver by ID

    public Driver getDriverById(int driverId) {

        String query = "SELECT * FROM Driver WHERE driver_id=?";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, driverId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Driver driver = new Driver();

                driver.setDriverId(rs.getInt("driver_id"));
                driver.setDriverCode(
                        rs.getString("driver_code"));
                driver.setFirstName(rs.getString("first_name"));
                driver.setLastName(rs.getString("last_name"));
                driver.setMobile(rs.getString("mobile"));
                driver.setLicenseNumber(rs.getString("license_number"));
                driver.setExperience(rs.getInt("experience"));
                driver.setRating(rs.getDouble("rating"));
                driver.setCompletedRides(rs.getInt("completed_rides"));
                driver.setComplaints(rs.getInt("complaints"));
                driver.setDriverStatus(rs.getString("driver_status"));
                driver.setDriverCode(
                        rs.getString("driver_code")
                );
                return driver;

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }

    public Driver login(String mobile,String licenseNumber){

        String query="SELECT * FROM Driver WHERE mobile=? AND license_number=?";

        try{

            PreparedStatement ps=connection.prepareStatement(query);

            ps.setString(1,mobile);
            ps.setString(2,licenseNumber);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                Driver driver=new Driver();

                driver.setDriverId(rs.getInt("driver_id"));
                driver.setDriverCode(
                        rs.getString("driver_code")
                );
                driver.setFirstName(rs.getString("first_name"));
                driver.setLastName(rs.getString("last_name"));
                driver.setMobile(rs.getString("mobile"));
                driver.setLicenseNumber(rs.getString("license_number"));
                driver.setExperience(rs.getInt("experience"));
                driver.setRating(rs.getDouble("rating"));
                driver.setCompletedRides(rs.getInt("completed_rides"));
                driver.setComplaints(rs.getInt("complaints"));
                driver.setDriverStatus(rs.getString("driver_status"));
                driver.setDriverCode(
                        rs.getString("driver_code")
                );
                return driver;

            }

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return null;

    }


    // Increase Completed Ride Count

    public boolean increaseCompletedRide(int driverId){

        String query =
                "UPDATE Driver SET completed_rides=completed_rides+1 WHERE driver_id=?";

        try{

            PreparedStatement ps =
                    connection.prepareStatement(query);

            ps.setInt(1,driverId);

            return ps.executeUpdate()>0;

        }

        catch(Exception e){

            e.printStackTrace();

        }

        return false;

    }


    public boolean registerDriver(Driver driver) {

        String query =
                "INSERT INTO Driver(driver_code,first_name,last_name,mobile,license_number,experience,rating,completed_rides,complaints,driver_status) VALUES(?,?,?,?,?,?,?,?,?,?)";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, driver.getDriverCode());
            ps.setString(2, driver.getFirstName());
            ps.setString(3, driver.getLastName());
            ps.setString(4, driver.getMobile());
            ps.setString(5, driver.getLicenseNumber());
            ps.setInt(6, driver.getExperience());
            ps.setDouble(7, 5.0);
            ps.setInt(8, 0);
            ps.setInt(9, 0);
            ps.setString(10, "AVAILABLE");

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}