import java.util.ArrayList;
import java.util.List;

/**
 * Campus Ride Matching - a small Java OOP practice program.
 *
 * Concepts demonstrated:
 *  - Encapsulation   : private fields with getters
 *  - Abstraction     : abstract class User, interface Matchable
 *  - Inheritance     : Driver and Rider extend User
 *  - Polymorphism    : each user type describes itself differently
 *  - Exceptions      : custom NoSeatAvailableException
 *  - Collections     : ArrayList of rides, search with a loop
 */

// ---------- Main ----------
public class RideMatchDemo {
    public static void main(String[] args) {
        RideService service = new RideService();

        Driver d1 = new Driver("Anil", "anil@college.edu", "KL-07-AB-1234");
        service.offerRide(new Ride(d1, "Kakkanad", "Campus", 2));

        Rider r1 = new Rider("Steeve", "steeve@college.edu");
        Rider r2 = new Rider("Maya", "maya@college.edu");
        Rider r3 = new Rider("Joel", "joel@college.edu");
        Rider r4 = new Rider("Nisha", "nisha@college.edu");

        // Polymorphism: same call, different behaviour per subclass
        User[] users = { d1, r1 };
        for (User u : users) {
            System.out.println(u);
        }
        System.out.println();

        service.book(r1, "Kakkanad", "Campus");  // success
        service.book(r2, "Kakkanad", "Campus");  // success (last seat)
        service.book(r3, "Kakkanad", "Campus");  // no seats -> no match
        service.book(r4, "Aluva", "Campus");     // no such route
    }
}

// ---------- Custom exception ----------
class NoSeatAvailableException extends Exception {
    public NoSeatAvailableException(String message) {
        super(message);
    }
}

// ---------- Abstract base class ----------
abstract class User {
    private final String name;
    private final String email;

    protected User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName()  { return name; }
    public String getEmail() { return email; }

    // Each subclass must describe its own role (polymorphism)
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + ": " + name + " (" + email + ")";
    }
}

class Driver extends User {
    private final String vehicleNumber;

    public Driver(String name, String email, String vehicleNumber) {
        super(name, email);
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleNumber() { return vehicleNumber; }

    @Override
    public String getRole() { return "Driver"; }
}

class Rider extends User {
    public Rider(String name, String email) {
        super(name, email);
    }

    @Override
    public String getRole() { return "Rider"; }
}

// ---------- Interface ----------
interface Matchable {
    boolean matches(String source, String destination);
}

// ---------- Ride ----------
class Ride implements Matchable {
    private final Driver driver;
    private final String source;
    private final String destination;
    private final int totalSeats;
    private final List<Rider> riders = new ArrayList<>();

    public Ride(Driver driver, String source, String destination, int totalSeats) {
        this.driver = driver;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
    }

    public Driver getDriver() { return driver; }
    public int seatsLeft()    { return totalSeats - riders.size(); }

    @Override
    public boolean matches(String src, String dest) {
        return source.equalsIgnoreCase(src)
                && destination.equalsIgnoreCase(dest)
                && seatsLeft() > 0;
    }

    public void addRider(Rider rider) throws NoSeatAvailableException {
        if (seatsLeft() <= 0) {
            throw new NoSeatAvailableException(
                    "Ride " + source + " -> " + destination + " is full.");
        }
        riders.add(rider);
    }

    @Override
    public String toString() {
        return source + " -> " + destination + " | driver: " + driver.getName()
                + " (" + driver.getVehicleNumber() + ") | seats left: " + seatsLeft();
    }
}

// ---------- Service class: holds the matching logic ----------
class RideService {
    private final List<Ride> rides = new ArrayList<>();

    public void offerRide(Ride ride) {
        rides.add(ride);
    }

    public Ride findMatch(String source, String destination) {
        for (Ride ride : rides) {
            if (ride.matches(source, destination)) {
                return ride;
            }
        }
        return null; // no match found
    }

    public void book(Rider rider, String source, String destination) {
        Ride ride = findMatch(source, destination);
        if (ride == null) {
            System.out.println(rider.getName() + ": no ride available for "
                    + source + " -> " + destination);
            return;
        }
        try {
            ride.addRider(rider);
            System.out.println(rider.getName() + " booked: " + ride);
        } catch (NoSeatAvailableException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }
}
