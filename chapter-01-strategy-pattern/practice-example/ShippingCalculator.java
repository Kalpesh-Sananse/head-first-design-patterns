import java.util.Objects;

public class ShippingCalculator {
    public static void main(String[] args) {
        int itemCount = 3;
        Checkout checkout = new Checkout(new FlatRate());
        System.out.println("Flat-rate shipping: " + checkout.shippingCents(itemCount) + " cents");

        checkout.setShippingRate(new PerItemRate());
        System.out.println("Per-item shipping: " + checkout.shippingCents(itemCount) + " cents");
    }

    interface ShippingRate {
        long costInCents(int itemCount);
    }

    static final class FlatRate implements ShippingRate {
        public long costInCents(int itemCount) {
            return 500;
        }
    }

    static final class PerItemRate implements ShippingRate {
        public long costInCents(int itemCount) {
            return 150L * itemCount;
        }
    }

    static final class Checkout {
        private ShippingRate rate;

        Checkout(ShippingRate rate) {
            setShippingRate(rate);
        }

        void setShippingRate(ShippingRate rate) {
            this.rate = Objects.requireNonNull(rate, "rate");
        }

        long shippingCents(int itemCount) {
            if (itemCount <= 0) {
                throw new IllegalArgumentException("Shipping requires at least one item");
            }
            return rate.costInCents(itemCount);
        }
    }
}
