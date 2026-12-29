import java.math.BigDecimal;

public class StarbuzzCoffee {
    public static void main(String[] args) {
        printOrder(new Espresso());

        Beverage drink = new DarkRoast();
        drink = new Mocha(drink);
        drink = new Mocha(drink);
        drink = new Whip(drink);
        printOrder(drink);

        printOrder(new Soy(new HouseBlend()));
    }

    static void printOrder(Beverage drink) {
        System.out.println(drink.description() + ": $" + BigDecimal.valueOf(drink.cost(), 2));
    }

    abstract static class Beverage {
        abstract String description();

        // Prices are in whole cents.
        abstract int cost();
    }

    abstract static class CondimentDecorator extends Beverage {
        private final Beverage drink;
        private final String topping;
        private final int price;

        CondimentDecorator(Beverage drink, String topping, int price) {
            this.drink = drink;
            this.topping = topping;
            this.price = price;
        }

        @Override
        String description() {
            return drink.description() + ", " + topping;
        }

        @Override
        int cost() {
            return drink.cost() + price;
        }
    }

    static final class Espresso extends Beverage {
        String description() { return "Espresso"; }
        int cost() { return 200; }
    }

    static final class DarkRoast extends Beverage {
        String description() { return "Dark Roast"; }
        int cost() { return 150; }
    }

    static final class HouseBlend extends Beverage {
        String description() { return "House Blend"; }
        int cost() { return 120; }
    }

    static final class Mocha extends CondimentDecorator {
        Mocha(Beverage drink) {
            super(drink, "Mocha", 40);
        }
    }

    static final class Soy extends CondimentDecorator {
        Soy(Beverage drink) {
            super(drink, "Soy", 30);
        }
    }

    static final class Whip extends CondimentDecorator {
        Whip(Beverage drink) {
            super(drink, "Whip", 25);
        }
    }
}
