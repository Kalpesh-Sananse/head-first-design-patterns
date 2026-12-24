import java.util.Objects;

public class DuckSimulator {
    public static void main(String[] args) {
        Duck pondDuck = new Duck("Pond duck", new WingFlight());
        Duck bathToy = new Duck("Bath toy", new Grounded());

        pondDuck.performFly();
        bathToy.performFly();

        bathToy.setFlight(new RocketFlight());
        bathToy.performFly();
    }
}

final class Duck {
    private final String name;
    private Flight flight;

    Duck(String name, Flight flight) {
        this.name = name;
        setFlight(flight);
    }

    void setFlight(Flight flight) {
        this.flight = Objects.requireNonNull(flight, "flight");
    }

    void performFly() {
        // The duck asks its current flight strategy to do the work.
        System.out.println(name + ": " + flight.fly());
    }
}

interface Flight {
    String fly();
}

final class WingFlight implements Flight {
    public String fly() {
        return "flaps its wings";
    }
}

final class Grounded implements Flight {
    public String fly() {
        return "stays on the ground";
    }
}

final class RocketFlight implements Flight {
    public String fly() {
        return "takes off with a rocket";
    }
}
