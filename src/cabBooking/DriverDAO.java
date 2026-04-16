package cabBooking;

import javax.swing.*;



import java.sql.*;
import java.util.*;

public class DriverDAO {
	private static boolean isValidPhone(String phone) {
	    return phone.matches("[6-9][0-9]{9}");
	}


    public static List<Driver> getAvailableDrivers() throws Exception {

        String sql = "SELECT * FROM drivers WHERE status='AVAILABLE'";
        List<Driver> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Driver d = new Driver(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("status"),
                        rs.getString("password")
                );
                list.add(d);
            }
        }
        return list;
    }

    public static void updateDriverStatus(int driverId, String status) throws Exception {

        String sql = "UPDATE drivers SET status=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, driverId);
            ps.executeUpdate();
        }
    }
    public static void viewAllDrivers() throws Exception {

        String sql = "SELECT * FROM drivers";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("\nDriver ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Status: " + rs.getString("status"));
            }
        }
    }
    public static void deleteDriver(int driverId) throws Exception {

        String sql = "DELETE FROM drivers WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, driverId);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Driver Deleted!");
            else
                System.out.println("Driver Not Found!");
        }
    }
    public static void addDriver(String name, String phone, String password) throws Exception {

        if (!isValidPhone(phone)) {
            throw new Exception("Invalid Phone Number! Must be 10 digits and start with 6-9.");
        }

        Connection con = DBConnection.getConnection();

        // 🔹 Check if phone already exists
        String checkSql = "SELECT id FROM drivers WHERE phone=?";
        PreparedStatement checkPs = con.prepareStatement(checkSql);
        checkPs.setString(1, phone);
        ResultSet rs = checkPs.executeQuery();

        if (rs.next()) {
            throw new Exception("Driver with this phone number already exists!");
        }

        // 🔹 Insert Driver
        String sql = "INSERT INTO drivers(name, phone, password) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, phone);
        ps.setString(3, password);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Driver Added Successfully!");
        } else {
            throw new Exception("Failed to add driver!");
        }

        // Close resources
        rs.close();
        checkPs.close();
        ps.close();
        con.close();
    }

	
}


