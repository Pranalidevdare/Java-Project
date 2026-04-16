package cabBooking;

import java.sql.*;



public class User {

    private int id;
    private String name;
    private String phone;
    private String password;

    public User() {}

    public User(int id, String name, String phone, String password) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.password = password;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
}

