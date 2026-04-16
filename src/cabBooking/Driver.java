package cabBooking;

import java.sql.*;
import java.util.*;


public class Driver {

    private int id;
    private String name;
    private String phone;
    private String status;
    private String password;

    public Driver() {}

    public Driver(int id, String name, String phone,
                  String status, String password) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.status = status;
        this.password = password;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getStatus() { return status; }
}


