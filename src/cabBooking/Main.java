package cabBooking;

import java.util.*;



import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n==== CAB BOOKING SYSTEM ====");
            System.out.println("1. User Register");
            System.out.println("2. User Login");
            System.out.println("3. Driver Login");
            System.out.println("4. Admin Login");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1: userRegister(); break;
                    case 2: userLogin(); break;
                    case 3: driverLogin(); break;
                    case 4: adminLogin(); break;
                    case 5: 
                    	System.out.println("Exiting!!!!");
                    	System.exit(0);
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void userRegister() throws Exception {

        System.out.println("Name:");
        String name = sc.nextLine();

        System.out.println("Phone:");
        String phone = sc.nextLine();

        System.out.println("Password:");
        String password = sc.nextLine();

        int id = UserDAO.registerUser(name, phone, password);

        if (id != -1)
            System.out.println("Registration Successful!");
    }

    static void userLogin() throws Exception {

        System.out.println("Phone:");
        String phone = sc.nextLine();

        System.out.println("Password:");
        String pass = sc.nextLine();

        int userId = AuthDAO.userLogin(phone, pass);

        if (userId != -1) {
            System.out.println("Login Success!");
            userDashboard(userId);   // 🔥 OPEN DASHBOARD
        } else {
            System.out.println("Invalid Credentials!");
        }
    }


    static void driverLogin() throws Exception {

        System.out.println("Phone:");
        String phone = sc.nextLine();

        System.out.println("Password:");
        String pass = sc.nextLine();

        int driverId = AuthDAO.driverLogin(phone, pass);

        if (driverId != -1) {
            System.out.println("Driver Login Success!");
            driverDashboard(driverId);   // 🔥 OPEN DASHBOARD
        } else {
            System.out.println("Invalid Credentials!");
        }
    }


    static void adminLogin() throws Exception {

        System.out.println("Username:");
        String user = sc.nextLine();

        System.out.println("Password:");
        String pass = sc.nextLine();

        if (AuthDAO.adminLogin(user, pass)) {
            System.out.println("Admin Login Success!");
            adminDashboard();   // 🔥 OPEN DASHBOARD
        } else {
            System.out.println("Invalid Admin Credentials!");
        }
    }

    
    static void userDashboard(int userId) {

        while (true) {

            System.out.println("\n===== USER DASHBOARD =====");
            System.out.println("1. Book Ride");
            System.out.println("2. View My Bookings");
            System.out.println("3. Cancel Pending Booking");
            System.out.println("4. View Completed Rides");
            System.out.println("5. Logout");
            System.out.println("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        bookRide(userId);
                        break;

                    case 2:
                        BookingDAO.viewUserBookings(userId);
                        break;

                    case 3:
                        System.out.println("Enter Booking ID to Cancel:");
                        int id = sc.nextInt();
                        sc.nextLine();
                        BookingDAO.cancelBooking(id, userId);
                        break;

                    case 4:
                        BookingDAO.viewUserCompletedRides(userId);
                        break;

                    case 5:
                    	System.out.println("thank you!!");
                        return;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
    static void bookRide(int userId) throws Exception {

        System.out.println("Source:");
        String source = sc.nextLine();

        System.out.println("Destination:");
        String dest = sc.nextLine();

        System.out.println("Cab Type (Mini / Sedan / SUV):");
        String cab = sc.nextLine();

        // Distance & fare will be added by driver later
        BookingDAO.addBooking(userId, source, dest, cab);

        System.out.println("Ride Booked Successfully! Waiting for Driver...");
    }

    static void driverDashboard(int driverId) {

        while (true) {

            System.out.println("\n===== DRIVER DASHBOARD =====");
            System.out.println("1. View Available Bookings");
            System.out.println("2. Accept Booking");
            System.out.println("3. View My Active Ride");
            System.out.println("4. Complete Ride");
            System.out.println("5. View My Ride History");
            System.out.println("6. Logout");
            System.out.println("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        BookingDAO.showPendingBookings();
                        break;

                    case 2:
                        System.out.println("Enter Booking ID to Accept:");
                        int bookingId = sc.nextInt();
                        sc.nextLine();
                        BookingDAO.acceptBooking(bookingId, driverId);
                        break;

                    case 3:
                        BookingDAO.viewDriverActiveRide(driverId);
                        break;

                    case 4:
                        System.out.println("Enter Booking ID to Complete:");
                        int completeId = sc.nextInt();
                        sc.nextLine();
                        BookingDAO.completeRide(completeId, driverId);
                        break;

                    case 5:
                        BookingDAO.viewDriverHistory(driverId);
                        break;

                    

                    case 6:
                    	System.out.println("thank you!!");

                        return;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
    static void adminDashboard() {

        while (true) {

            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1. View All Bookings");
            System.out.println("2. View Bookings By Status");
            System.out.println("3. View All Drivers");
            System.out.println("4. Add New Driver");
            System.out.println("5. Delete Driver");
            System.out.println("6. View Total Revenue");
            System.out.println("7. View All Users");
            System.out.println("8. Logout");
            System.out.println("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:
                        BookingDAO.viewAllBookings();
                        break;

                    case 2:
                        System.out.println("Enter Status (PENDING / ACCEPTED / COMPLETED / CANCELLED):");
                        String status = sc.nextLine();
                        BookingDAO.viewBookingsByStatus(status);
                        break;

                    case 3:
                        DriverDAO.viewAllDrivers();
                        break;

                    case 4:
                        addDriverByAdmin();
                        break;

                    case 5:
                        System.out.println("Enter Driver ID to Delete:");
                        int delId = sc.nextInt();
                        sc.nextLine();
                        DriverDAO.deleteDriver(delId);
                        break;

                    case 6:
                        BookingDAO.showTotalRevenue();
                        break;

                    case 7:
                        UserDAO.viewAllUsers();
                        break;

                    case 8:
                    	System.out.println("thank you!!");

                        return;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
    static void addDriverByAdmin() throws Exception {

        System.out.println("Driver Name:");
        String name = sc.nextLine();

        System.out.println("Phone:");
        String phone = sc.nextLine();

        System.out.println("Password:");
        String password = sc.nextLine();

        DriverDAO.addDriver(name, phone, password);
    }



}
