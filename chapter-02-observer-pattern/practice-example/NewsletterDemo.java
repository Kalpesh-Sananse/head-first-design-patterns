import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NewsletterDemo {
    public static void main(String[] args) {
        Newsletter newsletter = new Newsletter();
        Subscriber maya = new Reader("Maya");
        Subscriber ravi = new Reader("Ravi");

        newsletter.subscribe(maya);
        newsletter.subscribe(ravi);
        newsletter.publish("Welcome to the library!");

        newsletter.unsubscribe(ravi);
        newsletter.publish("New books are here.");
    }

    interface Subscriber {
        void onIssue(String title);
    }

    static final class Newsletter {
        private final List<Subscriber> subscribers = new ArrayList<>();

        void subscribe(Subscriber subscriber) {
            subscribers.add(Objects.requireNonNull(subscriber, "subscriber"));
        }

        void unsubscribe(Subscriber subscriber) {
            subscribers.remove(subscriber);
        }

        void publish(String title) {
            for (Subscriber subscriber : List.copyOf(subscribers)) {
                subscriber.onIssue(title);
            }
        }
    }

    static final class Reader implements Subscriber {
        private final String name;

        Reader(String name) {
            this.name = name;
        }

        public void onIssue(String title) {
            System.out.println(name + " received: " + title);
        }
    }
}
