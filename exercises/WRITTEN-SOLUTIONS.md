# Written exercise solutions

## Chapter 3, Question 1 — From UML to Java

```java
abstract class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        // Method body omitted.
    }

    public abstract boolean withdraw(double amount);
}

interface InterestBearing {
    void addInterest();
}

class ChequingAccount extends Account {
    private double overdraftLimit;

    public ChequingAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        throw new UnsupportedOperationException();
    }
}

class SavingsAccount extends Account implements InterestBearing {
    private double rate;

    public SavingsAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        throw new UnsupportedOperationException();
    }

    public void addInterest() {
        // Method body omitted.
    }
}
```

Question 2 is answered in the [Vehicle diagram](../plantuml/exercises/vehicles-uml-starter.puml).

## Chapter 8, Question 1 — Library design

| Noun phrase | Decision |
| --- | --- |
| library | System boundary. Catalogue and Circulation own the specified responsibilities. |
| member, librarian | Separate roles with distinct responsibilities. |
| item, book, DVD, reference-only item | Abstract Item and three concrete item types. |
| title, catalogue number, member number, late fee | Attributes or values belonging to Item or Member. |
| three weeks, one week | Loan-period values returned by Book and DVD. A data field could replace these subclasses if the catalogue needs to add media types without code changes. |
| loan, hold | Separate records connecting a member with a borrowable item. |
| catalogue | Object that registers items and looks them up by unique catalogue number. |

Member identification uses the member number. Catalogue validates catalogue-number uniqueness when Librarian adds an item. Circulation creates loans, checks active loans, and records holds. Librarian initiates a fee waiver and Member updates its fee balance. Book and DVD implement Borrowable and provide loan periods of 21 and 7 days. The specification gives Member and Librarian distinct roles and establishes no common state or operation that requires a shared superclass.

[Library class diagram](../plantuml/exercises/library-uml-starter.puml)

## Chapter 8, Question 2 — Place a hold

1. An identified Member supplies a catalogue number. Catalogue finds the Item.
2. Circulation verifies that the item implements Borrowable. A missing item or reference-only item ends the request without a hold.
3. Circulation looks up the item's active Loan. Loan reports whether it is still active from its return state. If no active loan exists, Circulation rejects the hold.
4. Circulation creates and retains a Hold linking the Member and the item. The retained hold remains available when the loan is returned.

Circulation owns the collection of loans and answers whether an item is on loan. This centralizes the lookup and leaves Loan as the source for each loan's return state. A Borrowable item could instead keep a direct current-loan reference for constant-time lookup. With both an item reference and a circulation collection, checkout and return would have to keep both views synchronized.

## Chapter 8, Question 3 — Reserve a study room

**Primary actor** — Student.

**Preconditions** — The student is signed in and has selected a room, date, and time.

**Trigger** — The student submits the reservation request.

**Success outcome** — One reservation exists for the chosen room and time, and the student sees confirmation with the booking details.

1. The student submits the selected room and time.
2. The system checks current availability and reserves the slot as one operation so a concurrent request cannot reserve the same slot.
3. The system displays confirmation for the selected room, date, and time.

**Extension 2a** — The slot has become unavailable. The system tells the student to choose another slot. No reservation is created for this request.

**Extension 2b** — The student's session expired after selecting the slot. The system asks the student to sign in again. No reservation is created for this request.

## Chapter 9 — SOLID in Java

- Constructor chaining supports the Liskov Substitution Principle by establishing the superclass state before a subclass instance can be used. Preserving superclass behavior still depends on the subclass implementation.
- Generics let an implementation be reused with new types without adding a branch for every type, which supports the Open/Closed Principle.
- Private members let a class protect invariants and change its implementation behind a stable public contract. Keeping that contract focused supports the Single Responsibility Principle.
- An interface reference lets high-level code depend on an abstraction, supporting the Dependency Inversion Principle. A narrow interface also supports the Interface Segregation Principle.
- The Report example violates the Single Responsibility Principle. Separate report generation, file output, and email delivery. If callers need interchangeable output channels, give those channels a shared output interface.

## Chapter 12 — Deriving patterns from principles

- **Strategy** uses a narrow interface for interchangeable behavior. Dependency inversion lets the context use a strategy without depending on its implementation, and new strategies extend the system without changing the context.
- **Observer** separates publishing events from responding to them. The publisher depends on an observer interface and can accommodate new observers without edits.
- **Facade** offers clients a focused interface for a common workflow and gives one class the responsibility of coordinating the underlying subsystem.
- **Adapter** translates an existing interface into the contract a caller already expects, letting the caller rely on its abstraction and keeping the translation separate.
- **Abstract Factory** moves the creation of related products behind a factory interface so clients can work with different product families through the same abstractions.
- **Builder** gives stepwise construction its own responsibility, keeping the finished object's behavior separate from the process of assembling it.
