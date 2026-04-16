package cabBooking;



import java.sql.*;
import java.util.Scanner;

public class BookingDAO {

	public static void addBooking(int userId, String source, String dest, String cabType) throws Exception {

	    Connection con = DBConnection.getConnection();

	    String sql = "INSERT INTO bookings(user_id, source, destination, cab_type, status) VALUES(?,?,?,?, 'PENDING')";

	    PreparedStatement ps = con.prepareStatement(sql);
	    ps.setInt(1, userId);
	    ps.setString(2, source);
	    ps.setString(3, dest);
	    ps.setString(4, cabType);

	    ps.executeUpdate();

	    System.out.println("Booking Created!");
	}


    public static void showTotalRevenue() throws Exception {

        String sql = "SELECT SUM(total_fare) FROM bookings WHERE status='COMPLETED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next())
                System.out.println("Total Revenue: ₹" + rs.getDouble(1));
        }
    }
    public static void viewUserBookings(int userId) throws Exception {

        String sql = "SELECT * FROM bookings WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("\nBooking ID: " + rs.getInt("id"));
                System.out.println("Route: " + rs.getString("source") +
                                   " → " + rs.getString("destination"));
                System.out.println("Cab: " + rs.getString("cab_type"));
                System.out.println("Fare: ₹" + rs.getDouble("total_fare"));
                System.out.println("Status: " + rs.getString("status"));
            }
        }
    }
    public static void cancelBooking(int bookingId, int userId) throws Exception {

        Connection con = DBConnection.getConnection();

        String check = "SELECT status FROM bookings WHERE id=? AND user_id=?";
        PreparedStatement ps1 = con.prepareStatement(check);
        ps1.setInt(1, bookingId);
        ps1.setInt(2, userId);

        ResultSet rs = ps1.executeQuery();

        if (rs.next()) {
            if (!rs.getString("status").equals("PENDING")) {
                throw new Exception("Only Pending bookings can be cancelled!");
            }
        } else {
            throw new Exception("Booking not found!");
        }

        String sql = "UPDATE bookings SET status='CANCELLED' WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, bookingId);
        ps.executeUpdate();

        System.out.println("Booking Cancelled Successfully!");
    }

    public static void viewUserCompletedRides(int userId) throws Exception {

        String sql = "SELECT * FROM bookings WHERE user_id=? AND status='COMPLETED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("\nBooking ID: " + rs.getInt("id"));
                System.out.println("Route: " + rs.getString("source") +
                                   " → " + rs.getString("destination"));
                System.out.println("Fare: ₹" + rs.getDouble("total_fare"));
            }
        }
    }
    
    public static void showPendingBookings() throws Exception {

        String sql = "SELECT * FROM bookings WHERE status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("\nBooking ID: " + rs.getInt("id"));
                System.out.println("Route: " + rs.getString("source") +
                                   " → " + rs.getString("destination"));
                System.out.println("Fare: ₹" + rs.getDouble("total_fare"));
            }
        }
    }
    public static void acceptBooking(int bookingId, int driverId) throws Exception {

        Connection con = DBConnection.getConnection();
        String activeCheck = "SELECT id FROM bookings WHERE driver_id=? AND status='ACCEPTED'";
        PreparedStatement ps2 = con.prepareStatement(activeCheck);
        ps2.setInt(1, driverId);
        ResultSet rs2 = ps2.executeQuery();

        if (rs2.next()) {
            throw new Exception("You already have an active ride!");
        }


        String check = "SELECT status FROM bookings WHERE id=?";
        PreparedStatement ps1 = con.prepareStatement(check);
        ps1.setInt(1, bookingId);
        ResultSet rs = ps1.executeQuery();

        if (rs.next()) {
            if (!rs.getString("status").equals("PENDING")) {
                throw new Exception("Booking already taken!");
            }
        } else {
            throw new Exception("Booking not found!");
        }

        String sql = "UPDATE bookings SET status='ACCEPTED', driver_id=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, driverId);
        ps.setInt(2, bookingId);
        ps.executeUpdate();

        System.out.println("Booking Accepted!");
    }

    public static void viewDriverActiveRide(int driverId) throws Exception {

        String sql = "SELECT * FROM bookings WHERE driver_id=? AND status='ACCEPTED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, driverId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nActive Ride:");
                System.out.println("Booking ID: " + rs.getInt("id"));
                System.out.println("Route: " + rs.getString("source") +
                                   " → " + rs.getString("destination"));
                System.out.println("Fare: ₹" + rs.getDouble("total_fare"));
            } else {
                System.out.println("No Active Ride!");
            }
        }
    }
    public static void completeRide(int bookingId, int driverId) throws Exception {

        Connection con = DBConnection.getConnection();

        // Check if ride is accepted
        String check = "SELECT cab_type FROM bookings WHERE id=? AND driver_id=? AND status='ACCEPTED'";
        PreparedStatement ps1 = con.prepareStatement(check);
        ps1.setInt(1, bookingId);
        ps1.setInt(2, driverId);

        ResultSet rs = ps1.executeQuery();

        if (!rs.next()) {
            throw new Exception("Ride not found or not active!");
        }

        String cabType = rs.getString("cab_type");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Actual Distance Travelled (KM):");
        double distance = sc.nextDouble();

        double fare = FareCalculator.calculateFare(cabType, distance);

        // Update booking
        String update = "UPDATE bookings SET distance=?, total_fare=?, status='COMPLETED' WHERE id=?";
        PreparedStatement ps2 = con.prepareStatement(update);

        ps2.setDouble(1, distance);
        ps2.setDouble(2, fare);
        ps2.setInt(3, bookingId);

        ps2.executeUpdate();

        System.out.println("Ride Completed!");
        System.out.println("Total Fare: ₹" + fare);
    }

    public static void viewDriverHistory(int driverId) throws Exception {

        String sql = "SELECT * FROM bookings WHERE driver_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, driverId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("\nBooking ID: " + rs.getInt("id"));
                System.out.println("Route: " + rs.getString("source") +
                                   " → " + rs.getString("destination"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Fare: ₹" + rs.getDouble("total_fare"));
            }
        }
    }
    public static void viewAllBookings() throws Exception {

        String sql = "SELECT * FROM bookings";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("\nBooking ID: " + rs.getInt("id"));
                System.out.println("User ID: " + rs.getInt("user_id"));
                System.out.println("Driver ID: " + rs.getInt("driver_id"));
                System.out.println("Route: " + rs.getString("source") +
                                   " → " + rs.getString("destination"));
                System.out.println("Fare: ₹" + rs.getDouble("total_fare"));
                System.out.println("Status: " + rs.getString("status"));
            }
        }
    }
    public static void viewBookingsByStatus(String status) throws Exception {

        String sql = "SELECT * FROM bookings WHERE status=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status.toUpperCase());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("\nBooking ID: " + rs.getInt("id"));
                System.out.println("User ID: " + rs.getInt("user_id"));
                System.out.println("Driver ID: " + rs.getInt("driver_id"));
                System.out.println("Fare: ₹" + rs.getDouble("total_fare"));
            }
        }
    }
    
    
    



}

