# Chapter 1: Strategy Design Pattern

> **Formal Definition:** Defines a **family of algorithms**, **encapsulates** each one, and makes them **interchangeable**. Strategy lets the algorithm vary independently from clients that use it.

---

## 1. The Core Problem (Why Naive Designs Break)

Software spends far more time in **maintenance and change** than initial development. Three common approaches break down as requirements grow:

* **Overusing Inheritance (`SimUDuck` trap):** Putting `fly()` directly in the `Duck` superclass passes it to *every* subclass—causing bugs like flying `RubberDuck` and `DecoyDuck` objects. Every new subclass that shouldn't inherit the behavior has to manually override it.
* **Plain Interfaces (`Flyable` / `Quackable`):** Fixes the rubber-duck bug, **but destroys code reuse**. If 30 duck classes fly the same way, the logic gets duplicated 30 times—and one change forces you to edit all 30 files.
* **Giant `if-else` Chains (`MapsApp` anti-pattern):** Packing `if (car) ... else if (bike) ... else if (walk)` into one class tightly couples everything and violates the **Open-Closed Principle (OCP)**—adding `Metro` forces you to open and edit working code.

---

## 2. The 3 Core OO Design Principles

1. **Encapsulate what varies**
   * Separate the parts that change frequently from the parts that stay the same.
   * *Example:* In `Duck`, swimming stays stable while flying/quacking vary; in `MapsApp`, the app shell stays stable while routing algorithms vary. Pulling changing behavior into separate classes isolates future edits.
2. **Program to an interface, not an implementation**
   * Means **"program to a supertype"** (`interface` or `abstract class`), not a specific concrete class.
   * *Wall Socket Analogy:* Your wall wiring expects a standard plug shape (`Notification` or `Flight`), not a permanently cemented TV wire. Declaring `CompressionStrategy compression` instead of `ZipCompression zip` avoids locking your code to one class.
3. **Favor composition over inheritance**
   * Prefer **HAS-A** over **IS-A**. Instead of inheriting behavior permanently at compile time, a class *holds* a behavior object and **delegates** work to it.
   * With a setter like `setCompression()` or `setStrategy()`, you can swap behaviors **dynamically at runtime**, and unrelated classes can reuse the same behavior class without inheriting from a shared parent.

---

## 3. Examples Summary (Quick Mental Map)

| Context / File | Context Class (`HAS-A`) | Strategy Interface | Concrete Strategies | Runtime Swap Method |
| :--- | :--- | :--- | :--- | :--- |
| **`DuckSimulator.java`** | `Duck` | `Flight` (`fly()`) | `WingFlight`, `NoFlight`, `RocketFlight` | `setFlight(Flight)` |
| **`ShippingCalculator.java`** | `Checkout` | `ShippingRate` (`calculate(int)`) | `FlatRate`, `PerItemRate`, `FreeShipping` | `setShippingRate(ShippingRate)` |
| **Google Maps Case Study** | `MapsApp` | `RouteStrategy` (`getRoute()`) | `CarRoute`, `BikeRoute`, `WalkRoute` *(+ future `MetroRoute`)* | `setStrategy(RouteStrategy)` |
| **`BackupApp.java`** | `BackupTool` | `CompressionStrategy` (`compress(String)`) | `ZipCompression`, `GzipCompression`, `NoCompression` | `setCompression(CompressionStrategy)` |

---

## 4. Clean Java Example: `BackupApp.java`

What stays the same is backing up a file. What varies is *how* the file gets compressed (ZIP, GZIP, or no compression for already-compressed videos).

Run directly with:

```bash
java BackupApp.java
```

```java
public class BackupApp {
    public static void main(String[] args) {
        BackupTool tool = new BackupTool(new ZipCompression());
        tool.backup("photos-2026");

        // Swap the algorithm at runtime — zero if-else
        tool.setCompression(new GzipCompression());
        tool.backup("server-logs.txt");

        // Videos are already compressed, so skip compression
        tool.setCompression(new NoCompression());
        tool.backup("reel-final.mp4");
    }
}

// Principle 2: Program to an interface, not an implementation
interface CompressionStrategy {
    void compress(String fileName);
}

// Principle 1: Encapsulate what varies (each algorithm in its own class)
class ZipCompression implements CompressionStrategy {
    public void compress(String fileName) {
        System.out.println("Compressing " + fileName + " -> " + fileName + ".zip");
    }
}

class GzipCompression implements CompressionStrategy {
    public void compress(String fileName) {
        System.out.println("Compressing " + fileName + " -> " + fileName + ".tar.gz");
    }
}

class NoCompression implements CompressionStrategy {
    public void compress(String fileName) {
        System.out.println("Skipping compression for " + fileName);
    }
}

// Principle 3: Favor composition (BackupTool HAS-A CompressionStrategy)
class BackupTool {
    CompressionStrategy compression;

    BackupTool(CompressionStrategy compression) {
        this.compression = compression;
    }

    void setCompression(CompressionStrategy compression) {
        this.compression = compression;
    }

    void backup(String fileName) {
        System.out.println("Starting backup...");
        compression.compress(fileName); // Delegation!
        System.out.println("Saved to cloud.\n");
    }
}
```

### Expected Output

```text
Starting backup...
Compressing photos-2026 -> photos-2026.zip
Saved to cloud.

Starting backup...
Compressing server-logs.txt -> server-logs.txt.tar.gz
Saved to cloud.

Starting backup...
Skipping compression for reel-final.mp4
Saved to cloud.
```

> **Extensibility Check:** Need **Zstandard (`.zst`)** later? Just add `class ZstdCompression implements CompressionStrategy`—you never have to touch `BackupTool`.

---

## 5. Key Trade-Offs & Gotchas

* **Use when:** You have multiple interchangeable algorithms/behaviors for the same task, long `if-else` / `switch` chains, or a need for runtime behavior swaps.
* **Skip when:** You only have one fixed behavior that isn't likely to change (adds extra small classes and indirection with no real payoff).
* **Subtle limitation:** Instantiating a concrete default inside a constructor (like `new FlyWithWings()` in `MallardDuck`) still couples initialization to a concrete class—later patterns (like Factory) solve that.

---

## 6. Quick Active Recall Check

1. Why did adding a `Flyable` interface fail to solve Joe's problem in `SimUDuck`?
2. Which lines in `BackupTool` demonstrate **Principle #2** and **Principle #3**?
3. If your manager asks to add `ZstdCompression` to `BackupApp` (or `MetroRoute` to `MapsApp`), which existing classes need to be edited?