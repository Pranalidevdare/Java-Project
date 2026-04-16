package cabBooking;

import java.sql.*;

public class DBConnection {
    static String url = "jdbc:mysql://localhost:3306/cbms";
    static String user = "root";
    static String pass = "ppd16";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, user, pass);
    }
}
