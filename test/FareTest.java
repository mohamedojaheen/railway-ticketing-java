import java.io.ByteArrayInputStream;

/** Plain-Java checks for the fare rules: java -cp out FareTest */
public class FareTest {
    private static int failures = 0;

    private static void check(String what, double expected, double actual) {
        boolean ok = Math.abs(expected - actual) < 0.001;
        if (!ok) failures++;
        System.out.println((ok ? "PASS " : "FAIL ") + what + " expected " + expected + " got " + actual);
    }

    private static ticket booking(String travelClass, double age, boolean pensioner) {
        clients passenger = new clients(1, "Passenger", age, "cairo", pensioner);
        return new ticket(passenger, "18/05", 0, travelClass, 918, "paris", "london", 300);
    }

    private static double fare(String travelClass, double age, boolean pensioner) {
        ticket booked = booking(travelClass, age, pensioner);
        booked.getFinalPrice();
        return booked.getFinal_price();
    }

    private static double goldenFare(String travelClass, double age, String birthday, String station) {
        ticket booked = booking(travelClass, age, false);
        golden_clients member = new golden_clients(booked);
        member.setTotal_Number_of_travels(60);
        member.setBirthday(birthday);
        member.setPreferd_Station(station);
        member.updateGoldenStatus();
        booked.getFinalPrice();
        member.calculate_discount();
        return booked.getFinal_price();
    }

    public static void main(String[] args) {
        check("first class", 300, fare("First", 30, false));
        check("second class", 200, fare("Second", 30, false));
        check("third class", 100, fare("Third", 30, false));
        check("pensioner", 240, fare("First", 60, true));
        check("over 70", 150, fare("First", 75, false));
        check("pensioner over 70", 90, fare("First", 75, true));
        check("golden", 240, goldenFare("First", 30, "01/01", "berlin"));
        check("golden at preferred station", 100, goldenFare("Second", 30, "01/01", "london"));
        check("golden on their birthday", 0, goldenFare("First", 30, "18/05", "berlin"));
        String[] stations = {"london", "moscow", "berlin"};
        double[] distances = {120, 20, 90};
        for (int i = 0; i < stations.length; i++) {
            System.setIn(new ByteArrayInputStream((stations[i] + "\n").getBytes()));
            check("distance to " + stations[i], distances[i], new ticket().get_travell_distace());
        }
        if (failures > 0) {
            System.out.println(failures + " check(s) failed");
            System.exit(1);
        }
        System.out.println("All fare checks passed");
    }
}
