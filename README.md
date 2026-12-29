# Head First Design Patterns — Practice Repo

My Java examples, practice projects, and revision notes for *Head First Design Patterns*. This repository currently covers Chapters 1 through 3.

## Chapter 1: Strategy Pattern

**Same job, different way.** The Strategy pattern lets an object change how it does something without changing the code that uses it.

Start with the [chapter notes](./chapter-01-strategy-pattern/NOTES.md), which explain [the three design principles](./chapter-01-strategy-pattern/NOTES.md#oo-design-principles) with short Java examples:

1. **Separate what varies:** Put the behavior that changes in its own class.
2. **Program to an interface:** Use a shared interface instead of depending on one specific class.
3. **Favor composition over inheritance:** Give the object a behavior it can use or swap, rather than inheriting that behavior.

| Study order | Example | What it shows |
| --- | --- | --- |
| 1 | [Duck simulator](./chapter-01-strategy-pattern/book-example/DuckSimulator.java) | The same toy duck goes from staying grounded to flying with a rocket. |
| 2 | [Shipping calculator](./chapter-01-strategy-pattern/practice-example/ShippingCalculator.java) | The same checkout switches between flat-rate and per-item shipping. |
| 3 | [Trip planner](./chapter-01-strategy-pattern/practice-example/TripPlanner.java) | All three principles together: one trip, three travel modes. |

### Run Chapter 1

With JDK 17 installed, run these from the repository root. No build tool or external dependencies are needed.

```sh
java chapter-01-strategy-pattern/book-example/DuckSimulator.java
java chapter-01-strategy-pattern/practice-example/ShippingCalculator.java
java chapter-01-strategy-pattern/practice-example/TripPlanner.java
```

### Folder Structure

```text
chapter-01-strategy-pattern/
├── NOTES.md
├── book-example/
│   └── DuckSimulator.java
└── practice-example/
    ├── ShippingCalculator.java
    └── TripPlanner.java
```

## Chapter 2: Observer Pattern

**One change, many updates.** A publisher notifies its subscribers when something changes.

Start with the [chapter notes](./chapter-02-observer-pattern/NOTES.md) for loose coupling, or read the [Strategy vs. Observer comparison](./chapter-01-strategy-pattern/NOTES.md#strategy-vs-observer).

| Study order | Example | What it shows |
| --- | --- | --- |
| 1 | [Weather station](./chapter-02-observer-pattern/book-example/WeatherStation.java) | One reading goes to a display and a heat alert. |
| 2 | [Library newsletter](./chapter-02-observer-pattern/practice-example/NewsletterDemo.java) | Readers receive new issues until they unsubscribe. |

### Run Chapter 2

From the repository root with JDK 17:

```sh
java chapter-02-observer-pattern/book-example/WeatherStation.java
java chapter-02-observer-pattern/practice-example/NewsletterDemo.java
```

## Chapter 3: Decorator Pattern

**Same type, extra behavior.** Wrap an object to add features without changing its class.

Start with the [chapter notes](./chapter-03-decorator-pattern/NOTES.md) for the Open-Closed Principle and a visual walkthrough of the coffee layers.

| Study order | Example | What it shows |
| --- | --- | --- |
| 1 | [Starbuzz Coffee](./chapter-03-decorator-pattern/book-example/StarbuzzCoffee.java) | Coffee toppings add their prices one layer at a time. |
| 2 | [Notification sender](./chapter-03-decorator-pattern/practice-example/Main.java) | SMS and Slack wrap email to add delivery channels. |
| 3 | [Lowercase input stream](./chapter-03-decorator-pattern/book-example/LowerCaseInputStream.java) | A Java I/O wrapper turns uppercase ASCII into lowercase. |

### Run Chapter 3

From the repository root with JDK 17:

```sh
java chapter-03-decorator-pattern/book-example/StarbuzzCoffee.java
java chapter-03-decorator-pattern/practice-example/Main.java
java chapter-03-decorator-pattern/book-example/LowerCaseInputStream.java
```

---

## Master Prompt (For Starting New Chapters)

Copy and fill this in whenever starting a new chapter:

```text
I am studying *Head First Design Patterns* and maintaining a GitHub practice repository where each chapter gets its own folder.

Current Topic: Chapter [NUMBER] - [PATTERN NAME] (e.g., Chapter 1 - Strategy Pattern)
Programming Language: [LANGUAGE, e.g., Java]

Please guide me through this chapter in the following exact step-by-step structure:

1. Simple Explanation & Core Problem
   - Explain what problem this pattern solves in easy, everyday language with a real-world analogy.
   - Explain each OO design principle introduced in this chapter with a short code example.

2. Folder Structure
   - Show the exact folder and file structure to create inside `chapter-[NUMBER]-[pattern-name]/`.

3. Step-by-Step Code Implementation
   - Part A (Book Example): Write a simple, runnable example based on the chapter's main scenario.
   - Part B (My Practice Example): Give a different real-world problem and a complete runnable solution that shows how the chapter's principles work together.

4. Revision Documentation (`NOTES.md`)
   - Provide a ready-to-paste `NOTES.md` file for my repo that includes:
     - Formal definition of the pattern
     - Design principles learned, with a Java snippet or a reference to runnable code for each
     - "When to use" vs. "When NOT to use"
     - Quick 3-bullet interview/revision summary

Keep the explanations beginner-friendly, clear, and practical.
```
