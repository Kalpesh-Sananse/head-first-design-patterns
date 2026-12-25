import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WeatherStation {
    public static void main(String[] args) {
        WeatherData weather = new WeatherData();
        WeatherObserver display = new CurrentConditionsDisplay();
        WeatherObserver alert = new HeatAlert();

        weather.subscribe(display);
        weather.subscribe(alert);
        weather.setMeasurements(28, 65);

        weather.unsubscribe(alert);
        weather.setMeasurements(30, 70);
    }

    interface WeatherObserver {
        void update(int temperatureC, int humidityPercent);
    }

    static final class WeatherData {
        private final List<WeatherObserver> observers = new ArrayList<>();

        void subscribe(WeatherObserver observer) {
            observers.add(Objects.requireNonNull(observer, "observer"));
        }

        void unsubscribe(WeatherObserver observer) {
            observers.remove(observer);
        }

        void setMeasurements(int temperatureC, int humidityPercent) {
            for (WeatherObserver observer : List.copyOf(observers)) {
                observer.update(temperatureC, humidityPercent);
            }
        }
    }

    static final class CurrentConditionsDisplay implements WeatherObserver {
        public void update(int temperatureC, int humidityPercent) {
            System.out.printf("Current weather: %d C, %d%% humidity%n", temperatureC, humidityPercent);
        }
    }

    static final class HeatAlert implements WeatherObserver {
        public void update(int temperatureC, int humidityPercent) {
            if (temperatureC >= 28) {
                System.out.printf("Heat alert: %d C%n", temperatureC);
            }
        }
    }
}
