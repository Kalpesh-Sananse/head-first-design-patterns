import java.util.Objects;

public class TripPlanner {
    public static void main(String[] args) {
        Trip trip = new Trip("Library", 5, new Walking());
        trip.printPlan();

        trip.setMode(new Cycling());
        trip.printPlan();

        trip.setMode(new Bus());
        trip.printPlan();
    }

    interface TravelMode {
        String label();

        long minutesFor(int distanceKm);
    }

    static final class Walking implements TravelMode {
        public String label() {
            return "Walking";
        }

        public long minutesFor(int distanceKm) {
            return 12L * distanceKm;
        }
    }

    static final class Cycling implements TravelMode {
        public String label() {
            return "Cycling";
        }

        public long minutesFor(int distanceKm) {
            return 4L * distanceKm;
        }
    }

    static final class Bus implements TravelMode {
        public String label() {
            return "Bus";
        }

        public long minutesFor(int distanceKm) {
            int waitMinutes = 10;
            return waitMinutes + 2L * distanceKm;
        }
    }

    static final class Trip {
        private final String destination;
        private final int distanceKm;
        private TravelMode mode;

        Trip(String destination, int distanceKm, TravelMode mode) {
            if (distanceKm <= 0) {
                throw new IllegalArgumentException("Distance must be positive");
            }
            this.destination = destination;
            this.distanceKm = distanceKm;
            setMode(mode);
        }

        void setMode(TravelMode mode) {
            this.mode = Objects.requireNonNull(mode, "mode");
        }

        void printPlan() {
            System.out.printf("%s (%d km) by %s: %d minutes%n",
                    destination, distanceKm, mode.label(), mode.minutesFor(distanceKm));
        }
    }
}
