package dao;

import database.DBConnection;
import model.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerDAO {

    private Connection connection;

    public CustomerDAO() {

        connection = DBConnection.getConnection();

    }

    // Register Customer

    public boolean registerCustomer(Customer customer) {

        String query = "INSERT INTO Customer(customer_code,first_name,last_name,gender,mobile,email,password,address) VALUES(?,?,?,?,?,?,?,?)";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, customer.getCustomerCode());
            ps.setString(2, customer.getFirstName());
            ps.setString(3, customer.getLastName());
            ps.setString(4, customer.getGender());
            ps.setString(5, customer.getMobile());
            ps.setString(6, customer.getEmail());
            ps.setString(7, customer.getPassword());
            ps.setString(8, customer.getAddress());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    // Customer Login

    public Customer login(String email, String password) {

        String query = "SELECT * FROM Customer WHERE email=? AND password=?";

        try {

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, email);

            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Customer customer = new Customer();

                customer.setCustomerId(rs.getInt("customer_id"));
                customer.setCustomerCode(rs.getString("customer_code"));
                customer.setFirstName(rs.getString("first_name"));
                customer.setLastName(rs.getString("last_name"));
                customer.setGender(rs.getString("gender"));
                customer.setMobile(rs.getString("mobile"));
                customer.setEmail(rs.getString("email"));
                customer.setPassword(rs.getString("password"));
                customer.setAddress(rs.getString("address"));

                return customer;

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }

}