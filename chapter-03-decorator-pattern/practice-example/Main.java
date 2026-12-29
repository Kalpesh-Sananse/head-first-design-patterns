public class Main {
    public static void main(String[] args) {
        Notifier notifier = new EmailNotifier();
        notifier.send("Order placed.");

        notifier = new SMSDecorator(notifier);
        notifier = new SlackDecorator(notifier);
        notifier.send("Order shipped.");
    }

    interface Notifier {
        void send(String message);
    }

    // Print the deliveries so this demo needs no accounts or credentials.
    static final class EmailNotifier implements Notifier {
        public void send(String message) {
            System.out.println("Email: " + message);
        }
    }

    static final class SMSDecorator implements Notifier {
        private final Notifier wrapped;

        SMSDecorator(Notifier wrapped) {
            this.wrapped = wrapped;
        }

        public void send(String message) {
            wrapped.send(message);
            System.out.println("SMS: " + message);
        }
    }

    static final class SlackDecorator implements Notifier {
        private final Notifier wrapped;

        SlackDecorator(Notifier wrapped) {
            this.wrapped = wrapped;
        }

        public void send(String message) {
            wrapped.send(message);
            System.out.println("Slack: " + message);
        }
    }
}
