public class DuckSimulator {
    public static void main(String[] args) {
        Duck pondDuck = new Duck("Pond Duck", new WingFlight());
        Duck bathToy = new Duck("Bath Toy", new NoFlight());

        pondDuck.performFly(); // Pond Duck: flaps its wings
        bathToy.performFly();  // Bath Toy: stays on the ground

        // Swap behavior at runtime (Power of Composition!)
        bathToy.setFlight(new RocketFlight());
        bathToy.performFly();  // Bath Toy: takes off with a rocket!
    }
}

// Principle 2: Program to an interface, not an implementation
interface Flight {
    String fly();
}

// Principle 1: Encapsulate what varies (each flying style in its own class)
class WingFlight implements Flight {
    public String fly() {
        return "flaps its wings";
    }
}

class NoFlight implements Flight {
    public String fly() {
        return "stays on the ground";
    }
}

class RocketFlight implements Flight {
    public String fly() {
        return "takes off with a rocket!";
    }
}

// Principle 3: Favor composition (HAS-A Flight) over inheritance
class Duck {
    String name;
    Flight flight; // Duck HAS-A Flight strategy

    Duck(String name, Flight flight) {
        this.name = name;
        this.flight = flight;
    }

    void setFlight(Flight flight) {
        this.flight = flight;
    }

    void performFly() {
        System.out.println(name + ": " + flight.fly());
    }
}
