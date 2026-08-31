# Java OOP Worksheet

A collection of Java programs and solved exercises covering core Object-Oriented Programming concepts.

## 📚 Topics Covered

- Classes and Objects
- Instance Variables and Default Values
- Constructors
- `this` Keyword
- Object References and Reference Assignment
- `==` Reference Comparison
- Static Variables and Static Methods
- `static final` Constants
- Static vs Instance Members
- Encapsulation
- Access Modifiers
- Validation with `IllegalArgumentException`
- Methods and Parameters
- Pass-by-Value of Object References
- Arrays of Objects
- Money Handling with `long`
- Automatic Object IDs and Headcount Tracking

---

## 📁 Project Structure

```text
Java-OOP-Worksheet/
│
├── Q1.java
├── Q2.java
├── Q3.java
├── Q4.java
├── Q5.java
├── Q6.java
├── Q7.java
├── Q8.java
├── Q9.java
├── Q10.java
└── README.md
```

> Keep the Java filenames consistent with their public class names when uploading them to GitHub.

---

# 🧠 Questions and Answers

## Q1 — Default Values

### Question

Predict the output.

### Answer

```text
null
0
false
```

### Explanation

The `Player` object is created using `new Player()`.

Java automatically assigns default values to instance variables:

| Data Type | Default Value |
|---|---|
| `String` | `null` |
| `int` | `0` |
| `boolean` | `false` |

### Memory Question

Before `main()` creates a `Player` object, **zero `Player` objects** exist in memory.

Compiling the class creates class/type information, not an instance of the class.

---

## Q2 — Movie Class

### Question

Create a `Movie` class with:

- `title`
- `year`
- `rating`
- A constructor accepting all three values
- An `isClassic()` method
- An array containing three `Movie` objects

### Answer

The provided implementation correctly uses:

```java
class Movie {
    String title;
    int year;
    double rating;

    Movie(String title, int year, double rating) {
        this.title = title;
        this.year = year;
        this.rating = rating;
    }

    boolean isClassic() {
        return year < 2000 && rating >= 8.0;
    }
}
```

The classic condition is:

```text
year < 2000 AND rating >= 8.0
```

The program creates an array of three `Movie` references and then creates three `Movie` objects.

### Important Point

```java
Movie[] m = new Movie[3];
```

creates an array with three references. It does **not** automatically create three `Movie` objects.

The objects are created separately with:

```java
m[i] = new Movie(title, year, rating);
```

Because the program accepts input from the user, the exact final output depends on the movie details entered at runtime.

---

## Q3 — Object References

### Question

Predict the output.

### Answer

```text
90
true
false
```

### Explanation

Initially:

```java
Player p1 = new Player();
p1.name = "Riya";
p1.score = 50;
```

Then:

```java
Player p2 = p1;
```

Both `p1` and `p2` refer to the **same object**.

Therefore:

```java
p2.score = 90;
```

also changes the score seen through `p1`.

So:

```text
p1.score
```

prints:

```text
90
```

### Why is `p1 == p2` true?

Because both variables refer to the exact same object.

### Why is `p1 == p3` false?

`p3` is created using:

```java
Player p3 = new Player();
```

This creates a different object.

Even though `p1` and `p3` contain identical data, they are different objects.

For objects, `==` compares **references**, not field values.

---

## Q4 — Constructor Bug

### Question

Find the bug.

The code contains:

```java
void Account(long opening) {
    balance = opening;
}
```

### Answer

The problem is the word:

```text
void
```

A constructor must:

1. Have exactly the same name as the class.
2. Have no return type.

Therefore this:

```java
void Account(long opening)
```

is a method, not a constructor.

It should be:

```java
Account(long opening) {
    balance = opening;
}
```

### Why does removing `void` fix it?

Once `void` is removed, Java recognizes `Account(long opening)` as a constructor.

Then this becomes valid:

```java
Account acc = new Account(5000);
```

### Where did the no-argument constructor come from?

Because no constructor was actually declared.

When a class has no constructor written by the programmer, Java provides a default no-argument constructor automatically.

Therefore the compiler reports:

```text
required: no arguments
found: int
```

The class has the automatically supplied zero-argument constructor, but no constructor accepting an `int`.

---

## Q5 — `this` Keyword

### Question

Find the bug.

The constructor contains:

```java
Student(String name, int marks) {
    name = name;
    marks = marks;
}
```

### Answer

### a) Actual Output

```text
null 0
```

### b) What is `name = name;` doing?

Both `name` identifiers refer to the constructor parameter.

The parameter shadows the instance field.

Therefore:

```java
name = name;
```

effectively assigns the parameter to itself.

The instance variable remains unchanged, so it keeps its default value:

```text
null
```

The same problem occurs with:

```java
marks = marks;
```

### c) Corrected Code

```java
Student(String name, int marks) {
    this.name = name;
    this.marks = marks;
}
```

`this` refers to the current object.

Therefore:

```java
this.name = name;
```

means:

```text
current object's name = constructor parameter name
```

And:

```java
this.marks = marks;
```

means:

```text
current object's marks = constructor parameter marks
```

---

## Q6 — Static Variables

### Question

Predict the output.

### Answer

```text
1 2 3
3
3
```

### Explanation

The declaration:

```java
static int issued = 0;
```

means there is only **one shared copy** of `issued`.

Each time a `Ticket` is created:

```java
issued++;
id = issued;
```

The values become:

```text
First Ticket  → issued = 1 → id = 1
Second Ticket → issued = 2 → id = 2
Third Ticket  → issued = 3 → id = 3
```

Therefore:

```text
1 2 3
3
3
```

### Memory Question

There is:

- **1 copy of `issued`**
- **3 copies of `id`**

Each object gets its own instance field `id`.

The static field `issued` belongs to the class and is shared.

### Why is `Ticket.issued` preferred?

This:

```java
Ticket.issued
```

clearly shows that `issued` belongs to the `Ticket` class.

Although this also compiles:

```java
t1.issued
```

it is misleading because it makes a class-level variable look like an instance variable.

---

## Q7 — Static Context

### Question

Why does this fail?

```java
public class Q7 {
    int counter = 0;

    public static void main(String[] args) {
        counter++;
        System.out.println(counter);
    }
}
```

### Answer

`counter` is an **instance variable**.

It belongs to a particular `Q7` object.

However, `main()` is static and can execute without creating a `Q7` object.

Therefore Java does not know which object's `counter` should be accessed.

This causes:

```text
non-static variable counter cannot be referenced from a static context
```

### Fix 1 — Make `counter` Static

```java
public class Q7 {
    static int counter = 0;

    public static void main(String[] args) {
        counter++;
        System.out.println(counter);
    }
}
```

Use this when one counter should be shared by the class.

### Fix 2 — Create an Object

```java
public class Q7 {
    int counter = 0;

    public static void main(String[] args) {
        Q7 obj = new Q7();

        obj.counter++;

        System.out.println(obj.counter);
    }
}
```

Use this when each `Q7` object should have its own counter.

### Why is `main()` static?

The JVM needs to start the program without first creating an object of the class.

Making `main()` static allows the JVM to call it directly as the program entry point.

---

## Q8 — Encapsulation and Validation

### Question

Build a `BankAccount` class that cannot be placed into an invalid state.

### Answer

The provided implementation correctly uses:

```java
private String holder;
private long balancePaise;
```

The balance is private, which prevents outside code from directly modifying it.

### Constructor Validation

Negative opening balances are rejected:

```java
if (openingBalance < 0) {
    throw new IllegalArgumentException(
        "Opening balance cannot be negative"
    );
}
```

### Deposit Validation

Zero and negative deposits are rejected:

```java
if (paise <= 0) {
    throw new IllegalArgumentException(
        "Deposit must be greater than zero"
    );
}
```

### Withdrawal Validation

A withdrawal larger than the current balance is rejected:

```java
if (paise > balancePaise) {
    throw new IllegalArgumentException(
        "Insufficient balance"
    );
}
```

### Summary

The summary method returns the holder and formatted balance:

```java
String summary() {
    return String.format(
        "%s | Rs %.2f",
        holder,
        balancePaise / 100.0
    );
}
```

### Output

The supplied program produces:

```text
Riya | Rs 1500.00
Riya | Rs 2000.00
Riya | Rs 1800.00
```

### Why `private` matters

Because `balancePaise` is private, code outside `BankAccount` cannot directly do something like:

```java
account.balancePaise = -500;
```

The balance can only be changed through the controlled methods.

---

## Q9 — Pass-by-Value and Object References

### Question

Predict the output.

### Answer

```text
60
60
```

### Explanation

The original object starts with:

```text
score = 50
```

Then:

```java
giveBonus(hero);
```

Inside the method:

```java
p.score += 10;
```

The parameter `p` contains a copy of the reference to the same `Player` object.

Therefore the object's score changes from:

```text
50 → 60
```

### Why does `reset()` not change `hero`?

Inside `reset()`:

```java
p = new Player();
```

A new object is created, and the local parameter `p` is changed to refer to it.

The original `hero` variable still refers to the original object.

Therefore:

```java
System.out.println(hero.score);
```

still prints:

```text
60
```

### Important Java Rule

Java always uses **pass-by-value**.

For an object parameter, the value being copied is the object reference.

### Correct Reset of the Existing Object

If the goal is to reset the object that `hero` already refers to:

```java
static void reset(Player p) {
    p.name = null;
    p.score = 0;
}
```

This changes the existing object.

### If a New Object Is Required

If the intention is to make the caller refer to a completely new object, the method can return the new reference:

```java
static Player reset(Player p) {
    Player newPlayer = new Player();
    newPlayer.score = 0;
    return newPlayer;
}
```

Then the caller must assign it:

```java
hero = reset(hero);
```

---

# Q10 — Complete OOP Integration

## Required Concepts

The `Employee` class combines the major concepts from the worksheet:

- `static final` company name
- Static headcount
- Instance fields
- Constructor
- `this`
- Automatic employee IDs
- Instance method
- Static method
- Salary increase
- Object-specific data

### Output

The required output is:

```text
E1 | Riya | Rs 55000 | Code-Verse Labs
E2 | Karan | Rs 40000 | Code-Verse Labs
Headcount: 2
```

### How the IDs Work

The first employee is created:

```java
Employee riya = new Employee("Riya", 5000000);
```

The headcount becomes:

```text
1
```

Therefore Riya receives:

```text
E1
```

The second employee receives:

```text
E2
```

because the shared count becomes `2`.

### Riya's Raise

Riya starts with:

```text
Rs 50000
```

A 10% raise gives:

```text
Rs 55000
```

Karan remains at:

```text
Rs 40000
```

### Memory Question

With two employees:

**Company name:**

There is **one shared copy** because:

```java
static final String COMPANY_NAME
```

is a static class-level field.

**Salary:**

There are **two copies of `salaryPaise`**, one inside each employee object.

Conceptually:

```text
Employee 1
├── empId
├── name
└── salaryPaise

Employee 2
├── empId
├── name
└── salaryPaise

Shared by Employee class
└── COMPANY_NAME
```

---

# 🔑 Quick OOP Revision

| Concept | Meaning |
|---|---|
| Class | Blueprint/type used to create objects |
| Object | Instance of a class |
| Instance Variable | Separate copy for each object |
| Static Variable | One shared class-level copy |
| `static final` | Shared constant |
| Constructor | Initializes a newly created object |
| `this` | Refers to the current object |
| `==` | Compares object references |
| Encapsulation | Protects internal object state |
| `private` | Restricts direct access from outside the class |
| Method | Defines behavior performed by an object/class |
| Pass-by-Value | Java passes a copy of every argument value |
| Object Reference | Value that identifies/references an object |
| Exception | Mechanism for reporting invalid/error conditions |

---

# ▶️ How to Run

Make sure Java is installed:

```bash
java -version
javac -version
```

Compile a program:

```bash
javac Q1.java
```

Run it:

```bash
java Q1
```

Repeat the process for the other programs.

For programs that use user input, enter the requested values in the terminal.

---

# 🛠️ Requirements

- Java JDK 8 or later
- VS Code, IntelliJ IDEA, Eclipse, or another Java IDE
- Command Prompt or Terminal

---

# 🎯 Learning Goals

After completing this worksheet, you should be able to:

1. Create classes and objects.
2. Understand instance variables and static variables.
3. Write and use constructors correctly.
4. Use the `this` keyword.
5. Understand object references.
6. Explain why `==` behaves differently for objects.
7. Understand Java's pass-by-value behavior.
8. Apply encapsulation.
9. Validate object state using exceptions.
10. Create and work with arrays of objects.
11. Understand static context.
12. Combine multiple OOP concepts in a single Java program.

---

# 📌 Repository Notes

This repository contains practical Java exercises focused on understanding OOP through:

- Output prediction
- Debugging
- Code writing
- Object memory concepts
- Static and instance behavior
- Encapsulation
- Constructor behavior
- Reference handling

The questions are designed to build a strong foundation before moving into advanced OOP topics such as:

- Inheritance
- Polymorphism
- Abstraction
- Interfaces
- Method Overriding
- Method Overloading
- Collections
- Exception Handling
- Packages

---

# 👨‍💻 Author

**Rishi Kumavat**

B.Sc. Cyber Security Student

- GitHub: `rishikumavatcoder`
- LinkedIn: `rishi-kumavat`
- Email: `rishikumavat12@gmail.com`

---

# ⭐ Future Improvements

Possible improvements for this repository:

- Add separate folders for each OOP topic
- Add JUnit test cases
- Add JavaDoc documentation
- Add sample output screenshots
- Add automated compilation using GitHub Actions
- Add advanced OOP exercises
- Add exception-handling exercises
- Add inheritance and polymorphism examples
- Add interfaces and abstraction examples

---

# 📄 License

This repository is created for educational and learning purposes.
