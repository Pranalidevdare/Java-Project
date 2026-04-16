package cabBooking;

import java.sql.*;
import java.time.LocalDateTime;



public class Booking {

    private int id;
    private int userId;
    private int driverId;
    private String source;
    private String destination;
    private String cabType;
    private double distance;
    private double totalFare;
    private String status;

    public Booking() {}

    public int getId() { return id; }
    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }
    public void setStatus(String status) { this.status = status; }
}
