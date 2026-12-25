# Chapter 1: Strategy Pattern

> **Remember: Same job, different way.** Keep the job; swap how one step is done.

## 1. Simple Explanation and Core Problem

You need to get to work. You can **walk** or **bike**. Getting to work is the job; walking and biking are the strategies.

In code, a parent `Duck` that always flies would make toy ducks fly too. Instead, give each duck its own flight behavior: a pond duck can fly, while a bath toy can stay on the ground.

### OO Design Principles

#### 1. Separate what varies

The destination stays the same. **How you calculate travel time** changes. Put each calculation in its own class. In `Walking`, each kilometer takes 12 minutes:

```java
public long minutesFor(int distanceKm) {
    return 12L * distanceKm;
}
```

Changing the walking estimate doesn't change cycling or the trip itself.

#### 2. Program to an interface, not an implementation

Tell `Trip` it can use **any travel mode**. It needs a time estimate, not a specific class like `Walking`.

```java
private TravelMode mode;
```

`Trip` can call `mode.minutesFor(distanceKm)` whether the mode is walking, cycling, or a bus.

#### 3. Favor composition over inheritance

A trip **has a** travel mode. It doesn't need separate `WalkingTrip` and `CyclingTrip` subclasses.

```java
Trip trip = new Trip("Library", 5, new Walking());
trip.setMode(new Cycling());
```

It's still the same trip to the library. Only the travel mode changed.

## 2. Folder Structure

```text
chapter-01-strategy-pattern/
├── NOTES.md
├── book-example/
│   └── DuckSimulator.java
└── practice-example/
    ├── ShippingCalculator.java
    └── TripPlanner.java
```

## 3. Step-by-Step Code Implementation

### Start Here: A Tiny Java Example

Save this as `TripDemo.java` and run `java TripDemo.java` with JDK 17.

```java
class TripDemo {
    interface Travel {
        String move();
    }

    static class Walk implements Travel {
        public String move() { return "Walk to work"; }
    }

    static class Bike implements Travel {
        public String move() { return "Bike to work"; }
    }

    static void goToWork(Travel travel) {
        System.out.println(travel.move());
    }

    public static void main(String[] args) {
        goToWork(new Walk());
        goToWork(new Bike());
    }
}
```

`goToWork` doesn't know how to walk or bike. It asks the chosen `Travel` strategy to `move()`. The method stays the same; the output changes.

### Part A: Duck Simulator

Read `main()` in the [duck simulator](./book-example/DuckSimulator.java) first:

1. The pond duck gets `WingFlight`. The bath toy gets `Grounded`.
2. Both call `performFly()`. Each duck asks its own `Flight` strategy what to do.
3. Give the bath toy `RocketFlight` with `setFlight()`, then call `performFly()` again. **Same duck, same method, different flight.**

```text
Pond duck: flaps its wings
Bath toy: stays on the ground
Bath toy: takes off with a rocket
```

### Part B: Shipping Calculator

In the [shipping calculator](./practice-example/ShippingCalculator.java), the same checkout can use two `ShippingRate` strategies:

- **Flat rate:** 500 cents per order.
- **Per item:** 150 cents per item. For three items, that's 450 cents.

**Try it:** Add a `FreeShipping` strategy that returns `0` and select it in `main()` without changing `Checkout`.

### Part C: Put All Three Together in a Trip Planner

**Problem:** Plan a 5 km trip to the library. Compare walking, cycling, and taking the bus. The example uses made-up travel times so you can check the math by hand.

Read [TripPlanner.java](./practice-example/TripPlanner.java) in this order:

1. **Separate:** Find the three different time formulas in `Walking`, `Cycling`, and `Bus`. Only the bus adds a 10-minute wait.
2. **Share:** Find `TravelMode`. Each mode promises to provide a label and a time estimate. `Trip.printPlan()` asks for both through that interface.
3. **Swap:** Read `main()`. It creates **one** `Trip`, then changes the mode and prints the plan again.

```text
Library (5 km) by Walking: 60 minutes
Library (5 km) by Cycling: 20 minutes
Library (5 km) by Bus: 20 minutes
```

**Try it:** Add a `Train` mode that takes 1 minute per kilometer plus a 5-minute wait. The same trip should take 10 minutes without changing `Trip`.

Run the examples with JDK 17 using the [README commands](../README.md#run-chapter-1).

## 4. Revision Notes

**Definition:** Strategy gives you several ways to do the same job. They share an interface, so you can swap one for another without rewriting the code that uses it.

| When to use | When not to use |
| --- | --- |
| Several algorithms do the same job, and you want to choose among them. | There is only one behavior and no need to swap it. |
| Behavior changes independently of the object that uses it. | A short, stable conditional is clearer than several strategy classes. |

### Three Things to Remember

1. **Separate** what changes: walking and biking are different behaviors.
2. **Share** an interface: both implement `Travel`.
3. **Swap** the strategy: `goToWork` can use either one.

**Quick recall:** If you add a `Bus` strategy, does `goToWork` need to change? No. `Bus` just needs to implement `Travel`.

### Strategy vs. Observer

| Pattern | Question to ask | Example |
| --- | --- | --- |
| Strategy | **How should I do this job?** | Choose walking, cycling, or a bus to estimate one trip. |
| Observer | **Who needs to know this changed?** | Send a new weather reading to every subscribed display or alert. |

**Memory trick:** Strategy **chooses a behavior**. Observer **notifies subscribers**. See [Chapter 2: Observer Pattern](../chapter-02-observer-pattern/NOTES.md) for the weather station example.
