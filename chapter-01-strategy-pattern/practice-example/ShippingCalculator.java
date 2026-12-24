public class ShippingCalculator {
    public static void main(String[] args) {
        int items = 3;

        Checkout checkout = new Checkout(new FlatRate());
        System.out.println("Flat rate: ₹" + checkout.getShippingCost(items)); // ₹50

        // Swap strategy at runtime
        checkout.setShippingRate(new PerItemRate());
        System.out.println("Per item: ₹" + checkout.getShippingCost(items));  // ₹60

        // Easy to add new strategies without touching Checkout!
        checkout.setShippingRate(new FreeShipping());
        System.out.println("Prime member: ₹" + checkout.getShippingCost(items)); // ₹0
    }
}

// Principle 2: Program to an interface
interface ShippingRate {
    int calculate(int itemCount);
}

// Principle 1: Encapsulate what varies
class FlatRate implements ShippingRate {
    public int calculate(int itemCount) {
        return 50; // Fixed ₹50 regardless of items
    }
}

class PerItemRate implements ShippingRate {
    public int calculate(int itemCount) {
        return 20 * itemCount; // ₹20 per item
    }
}

class FreeShipping implements ShippingRate {
    public int calculate(int itemCount) {
        return 0;
    }
}

// Principle 3: Favor composition (Checkout HAS-A ShippingRate)
class Checkout {
    ShippingRate rate;

    Checkout(ShippingRate rate) {
        this.rate = rate;
    }

    void setShippingRate(ShippingRate rate) {
        this.rate = rate;
    }

    int getShippingCost(int itemCount) {
        return rate.calculate(itemCount);
    }
}
