# **SELF-LEARNING GUIDE: OOP ADVANCED (INSTRUCTION)**

**Target Audience:** Intern Developer/Data Engineer

**Format:** Self-learning (Independent Research) & Workshop & Evaluation

**Duration:** 9 days (self-learning + assignment + workshop) and 5 days evaluation (theory + practice)

---

## **ASSIGNMENT 01 – SOLUTION REASONING**

### Problem Analysis

The original `OrderService` was a classic "God Class" — it violated every SOLID principle:

| Violation | Detail                                                                                                   |
| --------- | -------------------------------------------------------------------------------------------------------- |
| **SRP**   | One class handled validation, pricing, discounts, payment, stock, notifications, logging, and analytics. |
| **OCP**   | Adding a new discount category or payment method required modifying `createOrder()` directly.            |
| **LSP**   | Not directly applicable here, but the use of `Object[]` arrays prevented proper type hierarchies.        |
| **ISP**   | Not directly violated, but the single massive class was the root cause.                                  |
| **DIP**   | `OrderService` instantiated and hard-coded every concrete behavior; nothing was injected or abstracted.  |

---

### Solution Decisions

#### 1. Domain Models – Replace `Object[]` with Typed Classes (SRP, Type Safety)

**Problem:** Products, orders, and items were stored as untyped `Object[]` arrays.  
**Solution:** Created `Product`, `Order`, and `OrderItem` value objects in the `model` package.  
This gives compile-time type safety, intellisense support, and makes the intent of the code self-documenting.

#### 2. Discount Logic – Strategy Pattern (OCP, SRP)

**Problem:** Discount rules were `if-else` chains inside `createOrder()`. Adding "Black Friday 20% off" required editing a method that also handles payment and notifications.  
**Solution:** Extracted a `DiscountStrategy` interface with `apply(price, product)`. Each rule (`ElectronicsDiscountStrategy`, `ClothingDiscountStrategy`) is its own class. A `DiscountEngine` applies a list of strategies — adding a new rule means only adding a new class and registering it, with zero modification to existing code.

#### 3. Payment Processing – Strategy + DIP (OCP, DIP)

**Problem:** Payment type, fee calculation, and processing logic were all inside `createOrder()` as `if-else` blocks.  
**Solution:** Extracted `PaymentProcessor` interface with `process(amount)` and `getFeeMultiplier()`. Implementations: `CreditCardPaymentProcessor`, `PayPalPaymentProcessor`, `BankTransferPaymentProcessor`. Adding Crypto payment = add one new class, wire it in `Main`.

#### 4. Notifications – Composite Pattern (SRP, OCP)

**Problem:** Email, SMS, logging, and analytics were scattered as `System.out.println` calls across `createOrder()`, `cancelOrder()`, and `shipOrder()`.  
**Solution:** Created `NotificationService` interface with `notifyOrderConfirmed`, `notifyOrderCancelled`, `notifyOrderShipped`. Each channel is its own class. A `CompositeNotificationService` holds a list and fans out to all — changing the email provider means editing only `EmailNotificationService`.

#### 5. Repositories – SRP

**Problem:** Product and order data were stored as raw lists inside `OrderService`.  
**Solution:** Moved to `ProductRepository` and `OrderRepository` classes, each responsible only for persistence of their respective type.

#### 6. Stock Management – SRP

**Problem:** Stock decrease/increase logic was embedded inline inside order creation, cancellation, and payment failure paths.  
**Solution:** Extracted a `StockManager` class that owns `reserveStock()` and `releaseStock()` — the single place responsible for stock mutations.

#### 7. OrderService – Orchestrator Only (SRP, DIP)

**After refactoring:**  
`OrderService` receives all collaborators through constructor injection (DIP). Its only job is to _orchestrate_ the workflow: validate → discount → pay → reserve stock → persist → notify. It contains no business logic of its own and has no knowledge of which payment processor, which discount rules, or which notification channels are active.

---

## **I. LEARNING ROADMAP & KNOWLEDGE SCOPE**

### **DAY 1+2: ADVANCED OOP CONCEPTS**

**Goal:** Understand advanced object-oriented concepts and principles to design robust systems.

#### **1. Scope (Key Knowledge Areas)**

- **Association & Aggregation & Composition:** Understanding the "has-a" relationships and ownership levels.
- **Coupling & Cohesion:** Aiming for loose coupling and high cohesion.
- **Composition over Inheritance:** Why favors object composition over class inheritance.
- **Interface over Abstract Class:** Preferring interfaces to define types.
- **SOLID Principles:**
  - **S**ingle Responsibility Principle (SRP)
  - **O**pen/Closed Principle (OCP)
  - **L**iskov Substitution Principle (LSP)
  - **I**nterface Segregation Principle (ISP)
  - **D**ependency Inversion Principle (DIP)

#### **2. Instruction: How to leverage AI/Web**

Sample prompts:

- **SOLID:** "Explain SOLID principles using a 'Coffee Shop' analogy. Why is a 'RobotBarista' handling payments a violation of SRP?"
- **Composition vs Inheritance:** "Why is 'Composition over Inheritance' preferred? Give a Java example where Inheritance causes specific problems (fragile base class)."
- **Interface vs Abstract Class:** "In Java 17+, interfaces can have private and default methods. When should I ever use an Abstract Class now?"
- **Coupling:** "What is Tight Coupling? Rewrite this tightly coupled Java code [paste code] to use Dependency Injection."
- **LSP:** "Explain Liskov Substitution Principle. Why does 'Square extends Rectangle' break this principle?"

_Action:_ Complete **Assignment 01** in [ASSIGNMENTS.md](./ASSIGNMENTS.md).

### **DAY 3: WORKSHOP**

**Activity:** Present and review Assignment 01 solutions. Discuss refactoring decisions and SOLID violations.

### **DAY 4+5: CREATIONAL DESIGN PATTERNS**

**Goal:** Learn patterns for object creation mechanisms.

#### **1. Scope (Key Knowledge Areas)**

- **Factory Method:** Define an interface for creating an object, but let subclasses decide which class to instantiate.
- **Abstract Factory:** Provide an interface for creating families of related or dependent objects without specifying their concrete classes.
- **Singleton:** Ensure a class has only one instance and provide a global point of access to it.
- **Builder:** Separate the construction of a complex object from its representation.
- **Prototype:** Specify the kinds of objects to create using a prototypical instance, and create new objects by copying this prototype.

#### **2. Instruction: How to leverage AI/Web**

Sample prompts:

- **Factory:** "What is the key difference between Factory Method and Abstract Factory? When to use which?"
- **Singleton:** "Show me 3 ways to implement Singleton in Java. Which one is thread-safe and why is `enum` the best?"
- **Builder:** "Refactor this class with a constructor having 10 parameters to use the Builder Pattern."
- **Prototype:** "When is the Prototype pattern useful? How does `Cloneable` interface in Java relate to this?"
- **Real-world:** "Give examples of Builder pattern usage in standard Java libraries (e.g., `StringBuilder`, `Stream.Builder`)."

_Action:_ Complete **Assignment 02** in [ASSIGNMENTS.md](./ASSIGNMENTS.md).

### **DAY 6: WORKSHOP**

**Activity:** Present and review Assignment 02 solutions. Compare different pattern implementations.

### **DAY 7+8: STRUCTURAL & BEHAVIORAL DESIGN PATTERNS**

**Goal:** Learn patterns for object composition and communication between objects.

#### **1. Scope (Key Knowledge Areas)**

- **Adapter:** Convert the interface of a class into another interface clients expect.
- **Decorator:** Attach additional responsibilities to an object dynamically.
- **Proxy:** Provide a surrogate or placeholder for another object to control access to it.
- **Strategy:** Define a family of algorithms, encapsulate each one, and make them interchangeable.
- **Observer:** Define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.
- **Command:** Encapsulate a request as an object, thereby letting you parameterize clients with different requests, queue or log requests, and support undoable operations.

#### **2. Instruction: How to leverage AI/Web**

Sample prompts:

- **Adapter vs Decorator:** "Both Adapter and Decorator wrap an object. What is the difference in INTENT? Give a code example comparing them."
- **Strategy:** "How does the Strategy Pattern replace 'if-else' or 'switch-case' statements? Show a refactoring example for a Payment System."
- **Observer:** "Explain the Observer pattern. What is the 'Memory Leak' risk (Lapsed Listener Problem) and how to avoid it?"
- **Command:** "How does the Command Pattern support 'Undo/Redo' operations in a text editor?"
- **Proxy:** "What is the difference between specific Proxy types: Remote Proxy vs Virtual Proxy vs Protection Proxy?"

_Action:_ Complete **Assignment 03** in [ASSIGNMENTS.md](./ASSIGNMENTS.md).

### **DAY 9: WORKSHOP**

**Activity:** Present and review Assignment 03 solutions. Discuss pattern trade-offs and real-world applications.

### **DAY 10-14: EVALUATION**

**Format:**

- **Theory:** Quiz covering all topics.
- **Practice:** Coding statement to assess the application of learned concepts and patterns.
