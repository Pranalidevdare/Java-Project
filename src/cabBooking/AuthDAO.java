package cabBooking;


import java.sql.*;

public class AuthDAO {

    public static int userLogin(String phone, String password) throws Exception {

        String sql = "SELECT id FROM users WHERE phone=? AND password=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, phone);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return rs.getInt("id");
        }
        return -1;
    }

    public static int driverLogin(String phone, String password) throws Exception {

        String sql = "SELECT id FROM drivers WHERE phone=? AND password=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, phone);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return rs.getInt("id");
        }
        return -1;
    }

    public static boolean adminLogin(String username, String password) throws Exception {

        String sql = "SELECT * FROM admin WHERE username=? AND password=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }
}
