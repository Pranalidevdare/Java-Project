package cabBooking;

public class ValidationUtil {

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("^[6-9]\\d{9}$");
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 4;
    }
}

