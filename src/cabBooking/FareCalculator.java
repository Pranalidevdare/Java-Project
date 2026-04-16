package cabBooking;



import java.util.HashMap;

public class FareCalculator {

    static HashMap<String, Double> fareMap = new HashMap<>();

    static {
        fareMap.put("mini", 10.0);
        fareMap.put("sedan", 15.0);
        fareMap.put("suv", 20.0);
    }

    public static double calculateFare(String cabType, double distance) {

        if (distance <= 0)
            throw new IllegalArgumentException("Distance must be positive!");

        Double rate = fareMap.get(cabType.toLowerCase());

        if (rate == null)
            throw new IllegalArgumentException("Invalid Cab Type!");

        return rate * distance;
    }
}

