import java.util.*;

// -----------------------------
// Flight class
// -----------------------------
class Flight {
    int id;
    String origin, destination;
    int totalSeats, availableSeats;
    List<Integer> passengers = new ArrayList<>();

    public Flight(int id, String origin, String destination, int seats) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.totalSeats = seats;
        this.availableSeats = seats;
    }

    boolean bookSeat(int passengerId) {
        if (availableSeats <= 0) return false;
        passengers.add(passengerId);
        availableSeats--;
        return true;
    }

    boolean cancelSeat(int passengerId) {
        if (passengers.remove((Integer) passengerId)) {
            availableSeats++;
            return true;
        }
        return false;
    }
}

// -----------------------------
// Passenger class
// -----------------------------
class Passenger {
    int id;
    String name;
    List<Integer> bookedFlights = new ArrayList<>();
    public Passenger(int id, String name) { this.id = id; this.name = name; }
}

// -----------------------------
// Airline System
// -----------------------------
class AirlineSystem {
    Map<Integer, Flight> flights = new HashMap<>();
    Map<Integer, Passenger> passengers = new HashMap<>();

    void addFlight(int id, String origin, String destination, int seats) {
        flights.put(id, new Flight(id, origin, destination, seats));
    }

    void addPassenger(int id, String name) {
        passengers.put(id, new Passenger(id, name));
    }

    void bookFlight(int passengerId, int flightId) {
        Passenger p = passengers.get(passengerId);
        Flight f = flights.get(flightId);
        if (p == null || f == null) { System.out.println("Passenger or flight not found"); return; }
        if (f.bookSeat(passengerId)) {
            p.bookedFlights.add(flightId);
            System.out.println(p.name + " booked on Flight " + flightId);
        } else System.out.println("No seats available on Flight " + flightId);
    }

    void cancelBooking(int passengerId, int flightId) {
        Passenger p = passengers.get(passengerId);
        Flight f = flights.get(flightId);
        if (p == null || f == null) { System.out.println("Passenger or flight not found"); return; }
        if (f.cancelSeat(passengerId)) {
            p.bookedFlights.remove((Integer) flightId);
            System.out.println("Booking canceled for " + p.name + " on Flight " + flightId);
        }
    }

    void displayFlight(int flightId) {
        Flight f = flights.get(flightId);
        if (f != null) System.out.println("Flight " + flightId + ": " + f.origin + " -> " + f.destination + ", Seats: " + f.availableSeats);
    }

    void displayPassenger(int passengerId) {
        Passenger p = passengers.get(passengerId);
        if (p != null) System.out.println(p.name + " booked flights: " + p.bookedFlights);
    }
}

// -----------------------------
// Main
// -----------------------------
public class Main {
    public static void main(String[] args) {
        AirlineSystem system = new AirlineSystem();

        system.addFlight(101, "NY", "London", 2);
        system.addPassenger(1, "Alice");
        system.addPassenger(2, "Bob");

        system.bookFlight(1, 101);
        system.bookFlight(2, 101);
        system.bookFlight(1, 101); // No seats available

        system.displayFlight(101);
        system.displayPassenger(1);

        system.cancelBooking(1, 101);
        system.displayFlight(101);
    }
}
