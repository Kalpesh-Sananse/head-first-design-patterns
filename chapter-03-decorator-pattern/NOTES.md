# Chapter 3: Decorator Pattern

> **One-line definition:** Decorator wraps an object in layers that share its interface or base type to add behavior at runtime.

## 1. Simple Explanation and Core Problem

Order a Dark Roast with double mocha and whip. Each layer asks what the drink inside costs, then adds its own price on the way back out:

```text
cost() goes in:    Whip -> Mocha -> Mocha -> DarkRoast
price comes out: $2.55 <- $2.30 <- $1.90 <- $1.50
```

- **Too many subclasses:** `DarkRoastWithMochaAndWhip` covers one order. A class for every combination quickly gets out of hand.
- **Too many flags:** `hasMilk` works for yes or no, but `hasMocha` can't mean double mocha. A count handles quantity, but adding new toppings still means editing the drink.

### OO Design Principle: Open-Closed Principle

**Open for extension, closed for modification.** Add a new topping by writing a decorator. You don't need to edit `DarkRoast` or the existing toppings.

### The Trick: IS-A + HAS-A

- **IS-A (type):** A condiment **is a** `Beverage`, so anything that accepts a `Beverage` accepts a wrapped one. Inheritance gives it the matching type; it doesn't supply the inner drink's behavior.
- **HAS-A (behavior):** The decorator **has a** `Beverage` inside. It calls that object's `cost()` and adds its own price. The inner drink can be another decorator.

## 2. Folder Structure

```text
chapter-03-decorator-pattern/
├── README.md
├── NOTES.md
├── book-example/
│   ├── StarbuzzCoffee.java
│   └── LowerCaseInputStream.java
└── practice-example/
    └── Main.java
```

## 3. Runnable Examples

1. [Starbuzz Coffee](./book-example/StarbuzzCoffee.java): Compare a plain espresso to a Dark Roast with two mocha layers and whip. Read `main()` first, then see how `CondimentDecorator.cost()` adds the prices.
2. [Notification sender](./practice-example/Main.java): Start with email, then wrap it with SMS and Slack. One `send()` reaches all three channels. The demo prints deliveries; it doesn't send real messages.
3. [Lowercase input stream](./book-example/LowerCaseInputStream.java): Start with `main()`. It reads and prints one byte at a time until `read()` returns `-1` (end of input). The wrapper turns uppercase ASCII letters into lowercase, so `HELLO, JAVA!` becomes `hello, java!`. It also applies the same rule when Java reads several bytes at once.

Use the [JDK 17 run commands](../README.md#run-chapter-3) from the repository root.

## 4. Revision Notes

### Where You'll See It

- **Java I/O:** `new BufferedInputStream(new FileInputStream(path))` adds buffering while still acting like an input stream.
- **HTTP middleware:** Wrap a handler to check authentication before calling it or log after it returns.
- **Python `@decorators`:** `@log_calls` can wrap a function to log calls without editing the function body.

### Pros, Cons, and Gotchas

- **Pro:** Mix, reorder, and repeat optional behavior without making a subclass for every combination.
- **Con:** Each new behavior can still mean another small class. `new A(new B(new C()))` can get hard to read; build the layers one at a time.
- **Gotcha:** `drink instanceof DarkRoast` is false when `drink` is a `Whip` wrapped around a Dark Roast. The check sees the outer object. Use the shared `Beverage` methods instead.

### Two-Line Interview Cheat Sheet

**What:** A decorator shares the wrapped object's interface or base type, so you can stack decorators.\
**Why:** It delegates to the inner object and adds behavior without changing the original class.
