# ⚡ POLYMORPHIX

### Where Interfaces Meet Abstraction.

\<div align="center">

\<img src="[https://readme-typing-svg.demolab.com?font=Orbitron&weight=700&size=25&duration=2500&pause=900&color=A78BFA&center=true&vCenter=true&width=800&lines=DESIGN.+ABSTRACT.+IMPLEMENT.;Java+Interfaces+%26+Abstract+Classes;One+Contract.+Multiple+Implementations.;Turning+OOP+Concepts+Into+Real+Systems](https://readme-typing-svg.demolab.com?font=Orbitron\&weight=700\&size=25\&duration=2500\&pause=900\&color=A78BFA\&center=true\&vCenter=true\&width=800\&lines=DESIGN.+ABSTRACT.+IMPLEMENT.;Java+Interfaces+%26+Abstract+Classes;One+Contract.+Multiple+Implementations.;Turning+OOP+Concepts+Into+Real+Systems)." />

\<br/>

\<img src="[https://img.shields.io/badge/LANGUAGE-JAVA-orange?style=for-the-badge&logo=openjdk&logoColor=white](https://img.shields.io/badge/LANGUAGE-JAVA-orange?style=for-the-badge\&logo=openjdk\&logoColor=white)"/> \<img src="[https://img.shields.io/badge/CONCEPT-INTERFACES-8B5CF6?style=for-the-badge](https://img.shields.io/badge/CONCEPT-INTERFACES-8B5CF6?style=for-the-badge)"/> \<img src="[https://img.shields.io/badge/CONCEPT-ABSTRACTION-06B6D4?style=for-the-badge](https://img.shields.io/badge/CONCEPT-ABSTRACTION-06B6D4?style=for-the-badge)"/> \<img src="[https://img.shields.io/badge/LEVEL-BEGINNER%20%2F%20INTERMEDIATE-22C55E?style=for-the-badge](https://img.shields.io/badge/LEVEL-BEGINNER%20%2F%20INTERMEDIATE-22C55E?style=for-the-badge)"/>

\</div>

---

## ◈ 01 — THE CONCEPT

**POLYMORPHIX** is a Java programming collection that explores two essential object-oriented programming concepts: **Interfaces and Abstract Classes**.

Instead of learning these concepts only through definitions, this repository demonstrates them through practical applications involving geometric calculations, banking transactions, and library operations.

> One common contract. Different implementations. Structured object-oriented design.

## ◈ 02 — SYSTEM MODULES

| Module                   | OOP Concept    | Implementation              |
| ------------------------ | -------------- | --------------------------- |
| Shape Area Calculator    | Interface      | Square, Circle, Rectangle   |
| Bank Account System      | Interface      | Savings, Current            |
| Shape Calculation System | Abstract Class | Circle, Rectangle, Triangle |
| Library Management       | Abstract Class | Book, Magazine, DVD         |

---

## ◈ 03 — INTERFACE: SHAPE AREA CALCULATOR

An interface defines a common contract. Every implementing class provides its own area calculation.

```mermaid
classDiagram
    class Shape {
        <<interface>>
        +calculateArea() double
    }

    class Square {
        -side double
        +calculateArea() double
    }

    class Circle {
        -radius double
        +calculateArea() double
    }

    class Rectangle {
        -length double
        -breadth double
        +calculateArea() double
    }

    Shape <|.. Square
    Shape <|.. Circle
    Shape <|.. Rectangle
```

### Area calculation flow

```mermaid
flowchart TD
    A([START]) --> B[Create Shape Interface]
    B --> C[Choose Shape]
    C --> D{Shape Type}
    D -->|Square| E[Area = Side × Side]
    D -->|Circle| F[Area = π × Radius × Radius]
    D -->|Rectangle| G[Area = Length × Breadth]
    E --> H[Display Area]
    F --> H
    G --> H
    H --> I([END])

    classDef start fill:#7C3AED,color:#fff,stroke:#A78BFA
    classDef process fill:#172554,color:#fff,stroke:#38BDF8
    classDef decision fill:#4C1D95,color:#fff,stroke:#C4B5FD
    class A,I start
    class B,C,E,F,G,H process
    class D decision
```

---

## ◈ 04 — INTERFACE: BANK ACCOUNT SYSTEM

The `BankAccount` interface defines three common operations:

- `deposit()`
- `withdraw()`
- `displayBalance()`

Savings and Current accounts implement these operations with their own balance rules.

```mermaid
classDiagram
    class BankAccount {
        <<interface>>
        +deposit(amount)
        +withdraw(amount)
        +displayBalance()
    }

    class SavingsAccount {
        -balance double
        +deposit(amount)
        +withdraw(amount)
        +displayBalance()
    }

    class CurrentAccount {
        -balance double
        -overdraftLimit double
        +deposit(amount)
        +withdraw(amount)
        +displayBalance()
    }

    BankAccount <|.. SavingsAccount
    BankAccount <|.. CurrentAccount
```

### Banking transaction flow

```mermaid
flowchart TD
    A([START]) --> B[Select Account]
    B --> C[Choose Transaction]
    C --> D{Transaction}
    D -->|Deposit| E[Enter Deposit Amount]
    D -->|Withdraw| F[Enter Withdrawal Amount]
    E --> G[Update Balance]
    F --> H{Withdrawal Allowed?}
    H -->|Yes| I[Deduct Amount]
    H -->|No| J[Display Insufficient Balance]
    G --> K[Display Balance]
    I --> K
    J --> K
    K --> L([END])

    classDef start fill:#7C3AED,color:#fff,stroke:#A78BFA
    classDef process fill:#172554,color:#fff,stroke:#38BDF8
    classDef decision fill:#4C1D95,color:#fff,stroke:#C4B5FD
    class A,L start
    class B,C,E,F,G,I,J,K process
    class D,H decision
```

---

## ◈ 05 — ABSTRACT CLASS: SHAPE CALCULATOR

An abstract class provides a common structure while forcing subclasses to implement their own methods.

Two abstract methods are used:

- `calculateArea()`
- `displayShape()`

```mermaid
classDiagram
    class Shape {
        <<abstract>>
        +calculateArea()*
        +displayShape()*
    }

    class Circle {
        -radius double
        +calculateArea()
        +displayShape()
    }

    class Rectangle {
        -length double
        -breadth double
        +calculateArea()
        +displayShape()
    }

    class Triangle {
        -base double
        -height double
        +calculateArea()
        +displayShape()
    }

    Shape <|-- Circle
    Shape <|-- Rectangle
    Shape <|-- Triangle
```

### Shape calculation flow

```mermaid
flowchart TD
    A([START]) --> B[Abstract Shape Class]
    B --> C[Select Subclass]
    C --> D{Shape}
    D -->|Circle| E[Calculate π × r × r]
    D -->|Rectangle| F[Calculate Length × Breadth]
    D -->|Triangle| G[Calculate ½ × Base × Height]
    E --> H[Display Shape and Area]
    F --> H
    G --> H
    H --> I([END])

    classDef start fill:#7C3AED,color:#fff,stroke:#A78BFA
    classDef process fill:#172554,color:#fff,stroke:#38BDF8
    classDef decision fill:#4C1D95,color:#fff,stroke:#C4B5FD
    class A,I start
    class B,C,E,F,G,H process
    class D decision
```

---

## ◈ 06 — ABSTRACT CLASS: LIBRARY MANAGEMENT

A library can manage different types of items using one abstract parent class.

The `LibraryItem` class defines:

- `calculateFine(int daysLate)`
- `displayItem()`

Each subclass provides its own fine calculation and item information.

```mermaid
classDiagram
    class LibraryItem {
        <<abstract>>
        +calculateFine(daysLate)*
        +displayItem()*
    }

    class Book {
        -title String
        -finePerDay double
        +calculateFine(daysLate)
        +displayItem()
    }

    class Magazine {
        -title String
        -finePerDay double
        +calculateFine(daysLate)
        +displayItem()
    }

    class DVD {
        -title String
        -finePerDay double
        +calculateFine(daysLate)
        +displayItem()
    }

    LibraryItem <|-- Book
    LibraryItem <|-- Magazine
    LibraryItem <|-- DVD
```

### Library fine calculation flow

```mermaid
flowchart TD
    A([START]) --> B[Create Library Item]
    B --> C[Choose Item Type]
    C --> D{Item Type}
    D -->|Book| E[Fine = Days Late × 2]
    D -->|Magazine| F[Fine = Days Late × 1]
    D -->|DVD| G[Fine = Days Late × 5]
    E --> H[Display Item Details]
    F --> H
    G --> H
    H --> I[Display Fine]
    I --> J([END])

    classDef start fill:#7C3AED,color:#fff,stroke:#A78BFA
    classDef process fill:#172554,color:#fff,stroke:#38BDF8
    classDef decision fill:#4C1D95,color:#fff,stroke:#C4B5FD
    class A,J start
    class B,C,E,F,G,H,I process
    class D decision
```

*The fine rates shown are illustrative values used in this practice program.*

---

## ◈ 07 — PROJECT STRUCTURE

```text
POLYMORPHIX/
│
├── 01_Interface_Shape/
│   └── ShapeAreaDemo.java
│
├── 02_Interface_Bank_Account/
│   └── BankAccountDemo.java
│
├── 03_Abstract_Shape/
│   └── AbstractShapeDemo.java
│
├── 04_Abstract_Library_Management/
│   └── LibraryManagementDemo.java
│
└── README.md
```

## ◈ 08 — WHAT THIS PROJECT EXPLORES

| Concept              | Practical Learning                        |
| -------------------- | ----------------------------------------- |
| Interface            | Defining common method contracts          |
| Implementation       | Using `implements`                        |
| Abstract Class       | Defining shared structure                 |
| Inheritance          | Extending parent classes                  |
| Method Overriding    | Providing subclass-specific behaviour     |
| Runtime Polymorphism | Using parent references for child objects |
| Encapsulation        | Protecting data with private fields       |

## ◈ 09 — RUN THE PROGRAMS

Make sure Java JDK is installed.

```bash
javac ShapeAreaDemo.java
java ShapeAreaDemo
```

Run each program from its respective folder using its public class name.

## ◈ 10 — TECHNOLOGY

\<div align="center">

\<img src="[https://skillicons.dev/icons?i=java,vscode,git,github](https://skillicons.dev/icons?i=java,vscode,git,github)" />

\</div>

- **Language:** Java
- **IDE:** Visual Studio Code
- **Core Concepts:** Interfaces, Abstract Classes, Inheritance, Polymorphism
- **Tools:** JDK, Git, GitHub

---

## ◈ ABOUT THE DEVELOPER

\<div align="center">

### HANSIKA B. M

Computer Science and Engineering Student

Building practical programming foundations through structured problem-solving and object-oriented design.

\<a href="[https://github.com/Hansikamanikandan](https://github.com/Hansikamanikandan)">
\<img src="[https://img.shields.io/badge/GitHub-Hansikamanikandan-181717?style=for-the-badge&logo=github](https://img.shields.io/badge/GitHub-Hansikamanikandan-181717?style=for-the-badge\&logo=github)"/>
\</a>

\</div>

---

\<div align="center">

\<img src="[https://readme-typing-svg.demolab.com?font=Orbitron&weight=600&size=18&duration=3000&pause=1000&color=06B6D4&center=true&vCenter=true&width=650&lines=ABSTRACTION+REDUCES+COMPLEXITY.;INTERFACES+DEFINE+POSSIBILITIES.;POLYMORPHISM+MULTIPLIES+FLEXIBILITY](https://readme-typing-svg.demolab.com?font=Orbitron\&weight=600\&size=18\&duration=3000\&pause=1000\&color=06B6D4\&center=true\&vCenter=true\&width=650\&lines=ABSTRACTION+REDUCES+COMPLEXITY.;INTERFACES+DEFINE+POSSIBILITIES.;POLYMORPHISM+MULTIPLIES+FLEXIBILITY)." />

**POLYMORPHIX — Structure the logic. Simplify the complexity.**

\</div>
