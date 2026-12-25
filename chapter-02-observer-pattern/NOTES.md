# Chapter 2: Observer Pattern

> **Remember: One change, many updates.** Subscribe → Notify → React.

## 1. Simple Explanation and Core Problem

Think of a newsletter. You subscribe once, then new issues come to you. You don't have to ask the editor every day if an issue is ready.

The **subject** (publisher) sends the update. The **observers** (subscribers) receive it. A weather station, for example, can send one reading to a display and a heat alert without having to know what either one does.

### OO Design Principle: Strive for Loose Coupling

The weather station should know **how to reach** an observer, not **how that observer works**. It calls a shared interface method:

```java
for (WeatherObserver observer : List.copyOf(observers)) {
    observer.update(temperatureC, humidityPercent);
}
```

To add another display, implement `WeatherObserver` and subscribe it. No change to the weather station's notification code is needed.

## 2. Folder Structure

```text
chapter-02-observer-pattern/
├── NOTES.md
├── promt.md
├── book-example/
│   └── WeatherStation.java
└── practice-example/
    └── NewsletterDemo.java
```

## 3. Step-by-Step Examples

### Part A: Weather Station

Start with `main()` in [WeatherStation.java](./book-example/WeatherStation.java):

1. Subscribe a current conditions display and a heat alert to `WeatherData`.
2. Send the first reading. Both observers get it, but each reacts differently.
3. Unsubscribe the heat alert. The next reading is still hot, but only the display receives it.

```text
Current weather: 28 C, 65% humidity
Heat alert: 28 C
Current weather: 30 C, 70% humidity
```

This example **pushes** the temperature and humidity to observers as arguments. A **pull** version would notify observers that something changed and let them ask for the readings they need.

### Part B: Library Newsletter

**Problem:** A library wants to notify readers about new issues. Readers who unsubscribe should stop getting updates.

In [NewsletterDemo.java](./practice-example/NewsletterDemo.java), Maya and Ravi both receive the first issue. Ravi then unsubscribes, so only Maya receives the second.

**Try it:** Add one more reader just before the second issue. That reader should receive only the second issue, without any change to `Newsletter`.

Run both programs with JDK 17 using the [README commands](../README.md#run-chapter-2).

## 4. Revision Notes

**Definition:** Observer sets up a one-to-many relationship: when one subject changes or publishes an event, it notifies its registered observers.

| When to use | When not to use |
| --- | --- |
| Several independent parts need to hear about the same change. | There is only one fixed receiver and a direct method call is clearer. |
| Receivers need to come and go without changing the publisher. | You only need to choose one way to do a job; use [Strategy](../chapter-01-strategy-pattern/NOTES.md#strategy-vs-observer) instead. |

### Three Things to Remember

1. **Subscribe:** Add an observer to the subject.
2. **Notify:** The subject sends each registered observer an update.
3. **React:** Each observer decides what to do. Unsubscribe to stop receiving later updates.
