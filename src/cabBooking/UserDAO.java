package cabBooking;


import java.sql.*;

public class UserDAO {
	private static boolean isValidPhone(String phone) {
	    return phone.matches("[6-9][0-9]{9}");
	}


	public static int registerUser(String name, String phone, String password) throws Exception {

	    if (!isValidPhone(phone)) {
	        throw new Exception("Invalid Phone Number! Must be 10 digits and start with 6-9.");
	    }

	    Connection con = DBConnection.getConnection();

	    String check = "SELECT id FROM users WHERE phone=?";
	    PreparedStatement ps1 = con.prepareStatement(check);
	    ps1.setString(1, phone);
	    ResultSet rs = ps1.executeQuery();

	    if (rs.next()) {
	        throw new Exception("Phone already registered!");
	    }

	    String sql = "INSERT INTO users(name,phone,password) VALUES(?,?,?)";
	    PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
	    ps.setString(1, name);
	    ps.setString(2, phone);
	    ps.setString(3, password);

	    ps.executeUpdate();

	    ResultSet keys = ps.getGeneratedKeys();
	    if (keys.next())
	        return keys.getInt(1);

	    return -1;
	}

    public static void viewAllUsers() throws Exception {

        String sql = "SELECT id, name, phone FROM users";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("\nUser ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Phone: " + rs.getString("phone"));
            }
        }
    }
}


